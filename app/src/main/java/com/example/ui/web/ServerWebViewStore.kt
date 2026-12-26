package com.example.ui.web

import android.annotation.SuppressLint
import android.content.ComponentCallbacks2
import android.content.Context
import android.graphics.Bitmap
import android.net.http.SslError
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.SslErrorHandler
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.data.db.ServerEntity

object ServerWebViewStore {
    private const val MAX_LIVE_WEBVIEWS = 4


    // Access-order map: the least recently used tab is evicted first.
    private val webViewMap = LinkedHashMap<Long, WebView>(16, 0.75f, true)
    private val desktopModeMap = mutableMapOf<Long, Boolean>()

    @Volatile
    private var activeServerId: Long? = null

    fun setActiveServer(serverId: Long?) {
        activeServerId = serverId
        // Touch the active entry so it becomes the most recently used.
        serverId?.let { webViewMap[it] }
    }

    @Volatile
    private var autoCloseSponsorAdsEnabled: Boolean = true

    fun setAutoCloseSponsorAds(enabled: Boolean) {
        autoCloseSponsorAdsEnabled = enabled
    }

    private val SPONSOR_BLOCK_SCRIPT = """
        (function() {
            function injectSuppressionStyle() {
                if (document.getElementById('__instant_sponsor_block_style')) return;
                var style = document.createElement('style');
                style.id = '__instant_sponsor_block_style';
                style.textContent = `
                    .ant-modal-root:has(a[href*="sanaei"]),
                    .ant-modal-root:has(a[href*="nexora"]),
                    .ant-modal-wrap:has(a[href*="sanaei"]),
                    .ant-modal-wrap:has(a[href*="nexora"]),
                    .ant-modal:has(a[href*="sanaei"]),
                    .ant-modal:has(a[href*="nexora"]),
                    .ant-alert:has(a[href*="sanaei"]),
                    .ant-alert:has(a[href*="nexora"]),
                    .ant-card:has(a[href*="sanaei"]),
                    .ant-card:has(a[href*="nexora"]),
                    [class*="sponsor"],
                    [id*="sponsor"],
                    [class*="ad-banner"],
                    [class*="advertisement"],
                    .sponsor-card,
                    .sponsor-banner,
                    .sponsor-modal,
                    .__sponsor_hidden {
                        display: none !important;
                        visibility: hidden !important;
                        opacity: 0 !important;
                        pointer-events: none !important;
                        height: 0 !important;
                        max-height: 0 !important;
                        overflow: hidden !important;
                    }
                `;
                (document.head || document.documentElement).appendChild(style);
            }

            function dismissElement(el) {
                if (!el || el.dataset.sponsorProcessed === 'true') return;
                el.dataset.sponsorProcessed = 'true';

                // Safely click close button ONCE if present so React updates its internal state
                var closeBtn = el.querySelector('.ant-modal-close, .ant-alert-close-icon, .anticon-close, button[aria-label="Close"], button[aria-label="close"], button.close');
                if (closeBtn && typeof closeBtn.click === 'function' && !el.dataset.sponsorClicked) {
                    el.dataset.sponsorClicked = 'true';
                    try { closeBtn.click(); } catch(e) {}
                }

                // Hide element using CSS classes & inline styles with !important (DO NOT remove node from DOM to prevent React removeChild crash)
                el.classList.add('__sponsor_hidden');
                el.style.setProperty('display', 'none', 'important');
                el.style.setProperty('visibility', 'hidden', 'important');
                el.style.setProperty('opacity', '0', 'important');
                el.style.setProperty('pointer-events', 'none', 'important');
                el.style.setProperty('height', '0', 'important');
                el.style.setProperty('max-height', '0', 'important');
                el.style.setProperty('overflow', 'hidden', 'important');
                el.style.setProperty('position', 'absolute', 'important');
                el.style.setProperty('top', '-9999px', 'important');

                // If element is a modal or wrapped in modal, hide root, wrap, and backdrop mask safely without DOM removal
                var modalWrap = el.closest('.ant-modal-wrap') || el.closest('.ant-modal-root');
                if (modalWrap) {
                    modalWrap.classList.add('__sponsor_hidden');
                    modalWrap.style.setProperty('display', 'none', 'important');
                    modalWrap.style.setProperty('visibility', 'hidden', 'important');
                    modalWrap.style.setProperty('pointer-events', 'none', 'important');

                    var mask = (modalWrap.parentElement || document).querySelector('.ant-modal-mask');
                    if (mask) {
                        mask.classList.add('__sponsor_hidden');
                        mask.style.setProperty('display', 'none', 'important');
                        mask.style.setProperty('visibility', 'hidden', 'important');
                        mask.style.setProperty('pointer-events', 'none', 'important');
                    }

                    document.body.classList.remove('ant-scrolling-effect');
                    document.body.style.removeProperty('overflow');
                    document.body.style.removeProperty('width');
                }
            }

            function scanAndPurge() {
                injectSuppressionStyle();

                // 1. Direct sponsor links (Nexora, Sanaei, Telegram sponsor channels)
                var sponsorLinks = document.querySelectorAll('a[href*="sanaei"], a[href*="nexora"], a[href*="sponsor"], a[href*="t.me/nexora"], a[href*="t.me/sanaei"]');
                sponsorLinks.forEach(function(link) {
                    var container = link.closest('.ant-modal-root, .ant-modal-wrap, .ant-modal, .ant-alert, .ant-card, [class*="sponsor"], [class*="ad-banner"], [class*="advertisement"]');
                    if (container && container !== document.body && container !== document.documentElement) {
                        dismissElement(container);
                    }
                });

                // 2. Alert banners or modal dialogs containing sponsor text
                var targets = document.querySelectorAll('.ant-alert, .ant-modal, .ant-card, [class*="sponsor"], [class*="ad-banner"], [class*="advertisement"]');
                targets.forEach(function(el) {
                    var txt = (el.innerText || '').toLowerCase();
                    if (txt.includes('спонсор') || txt.includes('sponsor') || txt.includes('nexora') || txt.includes('sanaei')) {
                        dismissElement(el);
                    }
                });
            }

            // Run immediately
            scanAndPurge();

            // MutationObserver for sub-millisecond execution on dynamic DOM changes
            if (window.MutationObserver && !window.__sponsorObserver) {
                window.__sponsorObserver = new MutationObserver(function() {
                    scanAndPurge();
                });
                var root = document.body || document.documentElement;
                if (root) {
                    window.__sponsorObserver.observe(root, { childList: true, subtree: true });
                }
            }

            // 30ms high-speed interval loop during first 3 seconds of load
            if (!window.__sponsorFastInterval) {
                var fastCycles = 0;
                window.__sponsorFastInterval = setInterval(function() {
                    fastCycles++;
                    scanAndPurge();
                    if (fastCycles > 100) {
                        clearInterval(window.__sponsorFastInterval);
                        setInterval(scanAndPurge, 300);
                    }
                }, 30);
            }
        })();
    """.trimIndent()

    fun loadServerUrl(webView: WebView?, server: ServerEntity, url: String) {
        if (webView == null || url.isBlank()) return
        val key = server.apiKey.trim()
        if (key.isNotBlank()) {
            val headers = mapOf(
                "x-api-key" to key,
                "Authorization" to "Bearer $key"
            )
            webView.loadUrl(url, headers)
        } else {
            webView.loadUrl(url)
        }
    }

    private fun getHeadersForServer(server: ServerEntity): Map<String, String> {
        val key = server.apiKey.trim()
        if (key.isNotBlank()) {
            return mapOf(
                "x-api-key" to key,
                "X-Api-Key" to key,
                "Authorization" to "Bearer $key",
                "token" to key
            )
        }
        return emptyMap()
    }

    fun getOrCreateWebView(
        context: Context,
        server: ServerEntity,
        initialUrl: String,
        onProgressChanged: (Int) -> Unit,
        onPageStarted: (String) -> Unit,
        onPageFinished: (String) -> Unit,
        onPanelVersionDetected: (String) -> Unit
    ): WebView {
        val serverId = server.id
        val existing = webViewMap[serverId]

        if (existing != null) {
            // Remove from previous parent container if attached
            (existing.parent as? ViewGroup)?.removeView(existing)

            // Re-bind clients so callbacks target current UI state listeners
            bindClients(
                webView = existing,
                server = server,
                onProgressChanged = onProgressChanged,
                onPageStarted = onPageStarted,
                onPageFinished = onPageFinished,
                onPanelVersionDetected = onPanelVersionDetected
            )

            // Load URL ONLY if webView was never loaded or is blank
            val currentUrl = existing.url
            if ((currentUrl.isNullOrBlank() || currentUrl == "about:blank") && initialUrl.isNotBlank()) {
                val headers = getHeadersForServer(server)
                if (headers.isNotEmpty()) {
                    existing.loadUrl(initialUrl, headers)
                } else {
                    existing.loadUrl(initialUrl)
                }
            }
            return existing
        }

        // Create new WebView attached to Application Context to avoid activity leaks
        val appContext = context.applicationContext
        val newWebView = WebView(appContext).apply {
            setBackgroundColor(android.graphics.Color.parseColor("#0E141E"))
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )

            val cookieManager = CookieManager.getInstance()
            cookieManager.setAcceptCookie(true)
            cookieManager.setAcceptThirdPartyCookies(this, true)

            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                databaseEnabled = true
                saveFormData = true
                useWideViewPort = true
                loadWithOverviewMode = true
                setSupportZoom(true)
                builtInZoomControls = true
                displayZoomControls = false
                mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW

                val isDesktop = desktopModeMap[serverId] ?: false
                userAgentString = if (isDesktop) {
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36"
                } else {
                    "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36"
                }
            }
        }

        bindClients(
            webView = newWebView,
            server = server,
            onProgressChanged = onProgressChanged,
            onPageStarted = onPageStarted,
            onPageFinished = onPageFinished,
            onPanelVersionDetected = onPanelVersionDetected
        )

        if (initialUrl.isNotBlank()) {
            val headers = getHeadersForServer(server)
            if (headers.isNotEmpty()) {
                newWebView.loadUrl(initialUrl, headers)
            } else {
                newWebView.loadUrl(initialUrl)
            }
        }

        webViewMap[serverId] = newWebView
        evictIfNeeded()
        return newWebView
    }

    private fun evictIfNeeded() {
        while (webViewMap.size > MAX_LIVE_WEBVIEWS) {
            val victim = webViewMap.keys.firstOrNull { it != activeServerId } ?: break
            destroyWebView(victim)
        }
    }

    /** Called from Activity.onTrimMemory; keeps the visible tab and drops the rest. */
    fun onTrimMemory(level: Int) {
        if (level >= ComponentCallbacks2.TRIM_MEMORY_COMPLETE) {
            destroyAll()
            return
        }
        if (level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW) {
            val active = activeServerId
            while (webViewMap.size > 2) {
                val victim = webViewMap.keys.firstOrNull { it != active } ?: break
                destroyWebView(victim)
            }
        }
    }

    private fun bindClients(
        webView: WebView,
        server: ServerEntity,
        onProgressChanged: (Int) -> Unit,
        onPageStarted: (String) -> Unit,
        onPageFinished: (String) -> Unit,
        onPanelVersionDetected: (String) -> Unit
    ) {
        val serverId = server.id

        webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                onProgressChanged(newProgress)
                if (autoCloseSponsorAdsEnabled && newProgress in 15..95) {
                    view?.evaluateJavascript(SPONSOR_BLOCK_SCRIPT, null)
                }
            }
        }

        webView.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                url?.let { onPageStarted(it) }
                val apiKey = server.apiKey.trim()
                if (apiKey.isNotBlank()) {
                    val tokenScript = """
                        (function() {
                            var key = '$apiKey';
                            if (!key) return;
                            try {
                                localStorage.setItem('x-api-key', key);
                                localStorage.setItem('X-Api-Key', key);
                                localStorage.setItem('token', key);
                                localStorage.setItem('apiKey', key);
                                localStorage.setItem('secret', key);
                                sessionStorage.setItem('x-api-key', key);
                                sessionStorage.setItem('X-Api-Key', key);
                                sessionStorage.setItem('token', key);
                                sessionStorage.setItem('apiKey', key);
                                sessionStorage.setItem('secret', key);
                                document.cookie = 'x-api-key=' + encodeURIComponent(key) + '; path=/; max-age=31536000';
                                document.cookie = 'X-Api-Key=' + encodeURIComponent(key) + '; path=/; max-age=31536000';
                                document.cookie = 'token=' + encodeURIComponent(key) + '; path=/; max-age=31536000';
                                document.cookie = 'session=' + encodeURIComponent(key) + '; path=/; max-age=31536000';
                                document.cookie = '3x-ui=' + encodeURIComponent(key) + '; path=/; max-age=31536000';
                            } catch(e) {}

                            if (window.fetch && !window.__apiKeyFetchIntercepted) {
                                window.__apiKeyFetchIntercepted = true;
                                var originalFetch = window.fetch;
                                window.fetch = function(resource, init) {
                                    init = init || {};
                                    init.headers = init.headers || {};
                                    if (init.headers instanceof Headers) {
                                        init.headers.set('X-Api-Key', key);
                                        init.headers.set('x-api-key', key);
                                        init.headers.set('Authorization', 'Bearer ' + key);
                                        init.headers.set('token', key);
                                    } else if (Array.isArray(init.headers)) {
                                        init.headers.push(['X-Api-Key', key]);
                                        init.headers.push(['x-api-key', key]);
                                        init.headers.push(['Authorization', 'Bearer ' + key]);
                                        init.headers.push(['token', key]);
                                    } else {
                                        init.headers['X-Api-Key'] = key;
                                        init.headers['x-api-key'] = key;
                                        init.headers['Authorization'] = 'Bearer ' + key;
                                        init.headers['token'] = key;
                                    }
                                    return originalFetch.call(this, resource, init);
                                };
                            }

                            if (window.XMLHttpRequest && !window.__apiKeyXhrIntercepted) {
                                window.__apiKeyXhrIntercepted = true;
                                var originalOpen = XMLHttpRequest.prototype.open;
                                var originalSend = XMLHttpRequest.prototype.send;
                                XMLHttpRequest.prototype.open = function() {
                                    this.__isApiCall = true;
                                    return originalOpen.apply(this, arguments);
                                };
                                XMLHttpRequest.prototype.send = function() {
                                    if (this.__isApiCall) {
                                        try {
                                            this.setRequestHeader('X-Api-Key', key);
                                            this.setRequestHeader('x-api-key', key);
                                            this.setRequestHeader('Authorization', 'Bearer ' + key);
                                            this.setRequestHeader('token', key);
                                        } catch(e) {}
                                    }
                                    return originalSend.apply(this, arguments);
                                };
                            }
                        })();
                    """.trimIndent()
                    view?.evaluateJavascript(tokenScript, null)
                }
                if (autoCloseSponsorAdsEnabled) {
                    view?.evaluateJavascript(SPONSOR_BLOCK_SCRIPT, null)
                }
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                url?.let { onPageFinished(it) }

                CookieManager.getInstance().flush()

                val isDesktop = desktopModeMap[serverId] ?: false
                if (isDesktop) {
                    val desktopScript = """
                        (function() {
                            var meta = document.querySelector('meta[name="viewport"]');
                            if (!meta) {
                                meta = document.createElement('meta');
                                meta.name = 'viewport';
                                document.head.appendChild(meta);
                            }
                            meta.setAttribute('content', 'width=1280, initial-scale=0.35, minimum-scale=0.25, maximum-scale=3.0, user-scalable=yes');
                            if (document.documentElement) document.documentElement.style.minWidth = '1280px';
                            if (document.body) document.body.style.minWidth = '1280px';
                            window.dispatchEvent(new Event('resize'));
                        })();
                    """.trimIndent()
                    view?.evaluateJavascript(desktopScript, null)
                }

                val apiKey = server.apiKey.trim()
                if (apiKey.isNotBlank()) {
                    // Priority 1: API Key authentication (for 3x-ui v3.3.0+)
                    val apiKeyLoginScript = """
                        (function() {
                            var targetKey = '$apiKey';
                            if (!targetKey) return;

                            try {
                                localStorage.setItem('x-api-key', targetKey);
                                localStorage.setItem('token', targetKey);
                                localStorage.setItem('apiKey', targetKey);
                                localStorage.setItem('secret', targetKey);
                                sessionStorage.setItem('x-api-key', targetKey);
                                sessionStorage.setItem('token', targetKey);
                                sessionStorage.setItem('apiKey', targetKey);
                                sessionStorage.setItem('secret', targetKey);
                                document.cookie = 'x-api-key=' + encodeURIComponent(targetKey) + '; path=/; max-age=31536000';
                                document.cookie = 'token=' + encodeURIComponent(targetKey) + '; path=/; max-age=31536000';
                            } catch(e) {}

                            function fillVueInput(el, val) {
                                if (!el) return;
                                var descriptor = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value');
                                if (descriptor && descriptor.set) {
                                    descriptor.set.call(el, val);
                                } else {
                                    el.value = val;
                                }
                                el.dispatchEvent(new Event('input', { bubbles: true }));
                                el.dispatchEvent(new Event('change', { bubbles: true }));
                            }

                            function findKeyForm() {
                                if (document.querySelector('.ant-layout-sider, .ant-layout-header')) return null;
                                var keyEl = document.querySelector('input[name="apiKey"]:not([type="hidden"]), input[name="token"]:not([type="hidden"]), input[id="apiKey"]:not([type="hidden"]), input[id="token"]:not([type="hidden"])');
                                if (!keyEl) return null;
                                var form = keyEl.form || keyEl.closest('form');
                                if (!form) return null;
                                var btn = form.querySelector('button[type="submit"], button.login-btn, button.ant-btn-primary-login');
                                if (!btn) return null;
                                return { keyEl: keyEl, btn: btn };
                            }

                            function tryApiKeyInject() {
                                var f = findKeyForm();
                                if (!f) return false;
                                fillVueInput(f.keyEl, targetKey);
                                setTimeout(function() {
                                    if (!f.btn.disabled) {
                                        f.btn.click();
                                    }
                                }, 250);
                                return true;
                            }

                            if (!tryApiKeyInject()) {
                                var tries = 0;
                                var interval = setInterval(function() {
                                    tries++;
                                    if (tryApiKeyInject() || tries > 8) {
                                        clearInterval(interval);
                                    }
                                }, 300);
                            }
                        })();
                    """.trimIndent()
                    view?.evaluateJavascript(apiKeyLoginScript, null)
                }

                if (server.username.isNotBlank()) {
                    // Fill the login form only; the panel's own forms must stay untouched.
                    val autoLoginScript = """
                        (function() {
                            var targetUser = '${server.username}';
                            var targetPass = '${server.password}';
                            if (!targetUser) return;

                            function fillVueInput(el, val) {
                                if (!el) return;
                                var descriptor = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value');
                                if (descriptor && descriptor.set) {
                                    descriptor.set.call(el, val);
                                } else {
                                    el.value = val;
                                }
                                el.dispatchEvent(new Event('input', { bubbles: true }));
                                el.dispatchEvent(new Event('change', { bubbles: true }));
                            }

                            function findLoginForm() {
                                if (document.querySelector('.ant-layout-sider, .ant-layout-header')) return null;
                                var userEl = document.querySelector('input#username, input[name="username"], input[autocomplete="username"]');
                                if (!userEl) return null;
                                var loginMarker = document.querySelector('.login-card, .login-app, .login-form, .login-btn');
                                if (!loginMarker && userEl.getAttribute('autocomplete') !== 'username') return null;
                                var form = userEl.form || userEl.closest('form');
                                if (!form) return null;
                                var passEl = form.querySelector('input[type="password"]');
                                if (!passEl) return null;
                                var btn = form.querySelector('button[type="submit"], button.login-btn, button.ant-btn-primary-login');
                                if (!btn) return null;
                                return { userEl: userEl, passEl: passEl, btn: btn };
                            }

                            function tryInject() {
                                var f = findLoginForm();
                                if (!f) return false;

                                fillVueInput(f.userEl, targetUser);
                                fillVueInput(f.passEl, targetPass);

                                setTimeout(function() {
                                    if (!f.btn.disabled) {
                                        f.btn.click();
                                    }
                                }, 250);
                                return true;
                            }

                            if (!tryInject()) {
                                var tries = 0;
                                var interval = setInterval(function() {
                                    tries++;
                                    if (tryInject() || tries > 12) {
                                        clearInterval(interval);
                                    }
                                }, 350);
                            }
                        })();
                    """.trimIndent()
                    view?.evaluateJavascript(autoLoginScript, null)
                }
                // Ultra-fast instant suppression & auto-close of sponsor banners (Nexora, SANAEI, Спонсор, etc.)
                if (autoCloseSponsorAdsEnabled) {
                    view?.evaluateJavascript(SPONSOR_BLOCK_SCRIPT, null)
                }

                // Auto-detect 3x-ui panel version
                val versionDetectScript = """
                    (function() {
                        return window.X_UI_CUR_VER || 
                               (document.querySelector('.ant-layout-header')?.innerText || '').match(/v\d+\.\d+\.\d+/)?.[0] ||
                               (document.body?.innerText || '').match(/3[Xx]-[Uu][Ii]\s+v?(\d+\.\d+\.\d+)/i)?.[1] ||
                               '';
                    })();
                """.trimIndent()
                view?.evaluateJavascript(versionDetectScript) { res ->
                    val clean = res?.trim('"', '\'', ' ') ?: ""
                    if (clean.isNotBlank() && clean != "null" && clean != "undefined") {
                        onPanelVersionDetected(clean)
                    }
                }
            }

            @SuppressLint("WebViewClientOnReceivedSslError")
            override fun onReceivedSslError(
                view: WebView?,
                handler: SslErrorHandler?,
                error: SslError?
            ) {
                handler?.proceed()
            }
        }
    }

    fun isDesktopMode(serverId: Long): Boolean {
        return desktopModeMap[serverId] ?: false
    }

    fun toggleDesktopMode(serverId: Long): Boolean {
        val current = desktopModeMap[serverId] ?: false
        val newMode = !current
        desktopModeMap[serverId] = newMode

        val webView = webViewMap[serverId]
        if (webView != null) {
            val desktopUA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36"
            val mobileUA = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36"
            webView.settings.apply {
                userAgentString = if (newMode) desktopUA else mobileUA
                useWideViewPort = true
                loadWithOverviewMode = true
            }
            val js = if (newMode) {
                """
                (function() {
                    var meta = document.querySelector('meta[name="viewport"]');
                    if (!meta) {
                        meta = document.createElement('meta');
                        meta.name = 'viewport';
                        document.head.appendChild(meta);
                    }
                    meta.setAttribute('content', 'width=1280, initial-scale=0.35, minimum-scale=0.25, maximum-scale=3.0, user-scalable=yes');
                    if (document.documentElement) document.documentElement.style.minWidth = '1280px';
                    if (document.body) document.body.style.minWidth = '1280px';
                    window.dispatchEvent(new Event('resize'));
                })();
                """.trimIndent()
            } else {
                """
                (function() {
                    var meta = document.querySelector('meta[name="viewport"]');
                    if (meta) {
                        meta.setAttribute('content', 'width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no');
                    }
                    if (document.documentElement) document.documentElement.style.minWidth = '';
                    if (document.body) document.body.style.minWidth = '';
                    window.dispatchEvent(new Event('resize'));
                })();
                """.trimIndent()
            }
            webView.evaluateJavascript(js, null)
            webView.reload()
        }
        return newMode
    }

    fun getWebView(serverId: Long): WebView? {
        return webViewMap[serverId]
    }

    fun destroyWebView(serverId: Long) {
        val webView = webViewMap.remove(serverId)
        desktopModeMap.remove(serverId)
        if (webView != null) {
            (webView.parent as? ViewGroup)?.removeView(webView)
            webView.stopLoading()
            webView.clearHistory()
            webView.removeAllViews()
            webView.destroy()
        }
    }

    fun destroyAll() {
        val keys = webViewMap.keys.toList()
        for (id in keys) {
            destroyWebView(id)
        }
    }
}
