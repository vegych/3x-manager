package com.example.data.backup

import android.content.Context
import android.util.Log
import com.example.data.db.ServerEntity
import com.example.data.db.TunnelConfigEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Credentials
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object BackupManager {
    private const val TAG = "BackupManager"

    private val httpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    /**
     * Creates a formatted JSON backup of all servers, tunnels, and settings.
     */
    fun createBackupJson(
        servers: List<ServerEntity>,
        tunnels: List<TunnelConfigEntity> = emptyList(),
        closePolicy: String = "ON_APP_CLOSE"
    ): String {
        val root = JSONObject()
        root.put("version", 2)
        root.put("exportedAt", System.currentTimeMillis())
        root.put("appName", "3x-ui manager")

        val serversArray = JSONArray()
        for (server in servers) {
            val sObj = JSONObject()
            sObj.put("name", server.name)
            sObj.put("host", server.host)
            sObj.put("port", server.port)
            sObj.put("useHttps", server.useHttps)
            sObj.put("basePath", server.basePath)
            sObj.put("username", server.username)
            sObj.put("password", server.password)
            sObj.put("apiKey", server.apiKey)
            sObj.put("useTunnel", server.useTunnel)
            sObj.put("autoConnectTunnel", server.autoConnectTunnel)
            sObj.put("sshHost", server.sshHost)
            sObj.put("sshPort", server.sshPort)
            sObj.put("sshUser", server.sshUser)
            sObj.put("sshAuthType", server.sshAuthType)
            sObj.put("sshPassword", server.sshPassword)
            sObj.put("sshKey", server.sshKey)
            sObj.put("sshKeyPassphrase", server.sshKeyPassphrase)
            sObj.put("localPort", server.localPort)
            sObj.put("remoteTargetHost", server.remoteTargetHost)
            sObj.put("remoteTargetPort", server.remoteTargetPort)
            sObj.put("bindToLan", server.bindToLan)
            sObj.put("usageCount", server.usageCount)
            sObj.put("lastConnectedAt", server.lastConnectedAt)
            sObj.put("createdAt", server.createdAt)
            sObj.put("tunnelId", server.tunnelId ?: 0L)
            sObj.put("isDefault", server.isDefault)
            sObj.put("billingType", server.billingType)
            sObj.put("billingDayOfMonth", server.billingDayOfMonth)
            sObj.put("billingIntervalDays", server.billingIntervalDays)
            sObj.put("billingLastPaidDate", server.billingLastPaidDate)
            sObj.put("billingCostMonthly", server.billingCostMonthly)
            sObj.put("billingApiKey", server.billingApiKey)
            sObj.put("cachedBalance", server.cachedBalance ?: JSONObject.NULL)
            sObj.put("cachedCurrency", server.cachedCurrency)
            sObj.put("cachedHoursLeft", server.cachedHoursLeft ?: JSONObject.NULL)
            sObj.put("cachedDaysLeft", server.cachedDaysLeft ?: JSONObject.NULL)
            sObj.put("billingLastCheckedAt", server.billingLastCheckedAt)
            sObj.put("apiAutoRefreshEnabled", server.apiAutoRefreshEnabled)
            sObj.put("apiAutoRefreshIntervalHours", server.apiAutoRefreshIntervalHours)
            serversArray.put(sObj)
        }
        root.put("servers", serversArray)

        val settingsObj = JSONObject()
        settingsObj.put("tunnel_close_policy", closePolicy)
        root.put("settings", settingsObj)

        return root.toString(2)
    }

    /**
     * Parses a JSON backup string into a list of ServerEntity objects and settings.
     */
    fun parseBackupJson(jsonString: String): Result<Pair<List<ServerEntity>, Map<String, String>>> {
        return try {
            val root = JSONObject(jsonString)
            val serversArray = root.optJSONArray("servers") ?: JSONArray()
            val serversList = mutableListOf<ServerEntity>()

            for (i in 0 until serversArray.length()) {
                val sObj = serversArray.getJSONObject(i)
                val server = ServerEntity(
                    name = sObj.optString("name", "3x-ui server"),
                    host = sObj.optString("host", "127.0.0.1"),
                    port = sObj.optInt("port", 2053),
                    useHttps = sObj.optBoolean("useHttps", true),
                    basePath = sObj.optString("basePath", ""),
                    username = sObj.optString("username", "admin"),
                    password = sObj.optString("password", ""),
                    apiKey = sObj.optString("apiKey", ""),
                    useTunnel = sObj.optBoolean("useTunnel", false),
                    autoConnectTunnel = sObj.optBoolean("autoConnectTunnel", true),
                    sshHost = sObj.optString("sshHost", ""),
                    sshPort = sObj.optInt("sshPort", 22),
                    sshUser = sObj.optString("sshUser", "root"),
                    sshAuthType = sObj.optString("sshAuthType", "KEY"),
                    sshPassword = sObj.optString("sshPassword", ""),
                    sshKey = sObj.optString("sshKey", ""),
                    sshKeyPassphrase = sObj.optString("sshKeyPassphrase", ""),
                    localPort = sObj.optInt("localPort", 2370),
                    remoteTargetHost = sObj.optString("remoteTargetHost", "127.0.0.1"),
                    remoteTargetPort = sObj.optInt("remoteTargetPort", 2370),
                    bindToLan = sObj.optBoolean("bindToLan", true),
                    usageCount = sObj.optInt("usageCount", 0),
                    lastConnectedAt = sObj.optLong("lastConnectedAt", 0L),
                    createdAt = sObj.optLong("createdAt", System.currentTimeMillis()),
                    tunnelId = sObj.optLong("tunnelId", 0L).takeIf { it > 0L },
                    isDefault = sObj.optBoolean("isDefault", false),
                    billingType = sObj.optString("billingType", "NONE"),
                    billingDayOfMonth = sObj.optInt("billingDayOfMonth", 1),
                    billingIntervalDays = sObj.optInt("billingIntervalDays", 30),
                    billingLastPaidDate = sObj.optLong("billingLastPaidDate", 0L),
                    billingCostMonthly = sObj.optDouble("billingCostMonthly", 0.0),
                    billingApiKey = sObj.optString("billingApiKey", ""),
                    cachedBalance = if (sObj.has("cachedBalance") && !sObj.isNull("cachedBalance")) {
                        sObj.optDouble("cachedBalance")
                    } else null,
                    cachedCurrency = sObj.optString("cachedCurrency", "RUB"),
                    cachedHoursLeft = if (sObj.has("cachedHoursLeft") && !sObj.isNull("cachedHoursLeft")) {
                        sObj.optInt("cachedHoursLeft")
                    } else null,
                    cachedDaysLeft = if (sObj.has("cachedDaysLeft") && !sObj.isNull("cachedDaysLeft")) {
                        sObj.optInt("cachedDaysLeft")
                    } else null,
                    billingLastCheckedAt = sObj.optLong("billingLastCheckedAt", 0L),
                    apiAutoRefreshEnabled = sObj.optBoolean("apiAutoRefreshEnabled", true),
                    apiAutoRefreshIntervalHours = sObj.optInt("apiAutoRefreshIntervalHours", 2)
                )
                serversList.add(server)
            }

            val settingsMap = mutableMapOf<String, String>()
            val settingsObj = root.optJSONObject("settings")
            if (settingsObj != null) {
                val keys = settingsObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    settingsMap[key] = settingsObj.optString(key, "")
                }
            }

            Result.success(Pair(serversList, settingsMap))
        } catch (e: Exception) {
            Log.e(TAG, "Error parsing backup JSON", e)
            Result.failure(Exception("Неверный формат файла резервной копии: ${e.message}"))
        }
    }

    /**
     * Uploads the backup JSON to a WebDAV server using HTTP PUT.
     */
    suspend fun uploadToWebdav(
        webdavUrl: String,
        username: String,
        password: String,
        jsonContent: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            var url = webdavUrl.trim()
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://$url"
            }
            if (url.endsWith("/")) {
                url += "3xui_backup.json"
            }

            val requestBuilder = Request.Builder()
                .url(url)
                .put(jsonContent.toRequestBody("application/json; charset=utf-8".toMediaType()))

            if (username.isNotBlank() || password.isNotBlank()) {
                requestBuilder.header("Authorization", Credentials.basic(username.trim(), password))
            }

            val response = httpClient.newCall(requestBuilder.build()).execute()
            if (response.isSuccessful || response.code == 201 || response.code == 204) {
                Result.success("Бэкап успешно выгружен на WebDAV (HTTP ${response.code})")
            } else {
                Result.failure(Exception("Ошибка WebDAV сервера: HTTP ${response.code} ${response.message}"))
            }
        } catch (e: Exception) {
            Log.e(TAG, "WebDAV upload failed", e)
            Result.failure(Exception("Не удалось загрузить на WebDAV: ${e.message}"))
        }
    }

    /**
     * Builds one of the two rotating auto-backup URLs, e.g.
     * https://dav.example/backup.json -> https://dav.example/backup_1.json
     */
    fun backupUrlForSlot(baseUrl: String, slot: Int): String {
        var url = baseUrl.trim()
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://$url"
        }
        if (url.endsWith("/")) return url + "3xui_backup_$slot.json"

        val slash = url.lastIndexOf('/')
        val dir = if (slash >= 0) url.substring(0, slash + 1) else ""
        val file = if (slash >= 0) url.substring(slash + 1) else url
        val dot = file.lastIndexOf('.')
        val stem = if (dot > 0) file.substring(0, dot) else file
        val ext = if (dot > 0) file.substring(dot) else ".json"
        return "$dir${stem}_$slot$ext"
    }

    /**
     * Downloads the backup JSON from a WebDAV server using HTTP GET.
     */
    suspend fun downloadFromWebdav(
        webdavUrl: String,
        username: String,
        password: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            var url = webdavUrl.trim()
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://$url"
            }
            if (url.endsWith("/")) {
                url += "3xui_backup.json"
            }

            val requestBuilder = Request.Builder()
                .url(url)
                .get()

            if (username.isNotBlank() || password.isNotBlank()) {
                requestBuilder.header("Authorization", Credentials.basic(username.trim(), password))
            }

            val response = httpClient.newCall(requestBuilder.build()).execute()
            if (response.isSuccessful) {
                val body = response.body?.string()
                if (!body.isNullOrBlank()) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("WebDAV вернул пустой ответ"))
                }
            } else {
                Result.failure(Exception("Ошибка WebDAV: HTTP ${response.code} ${response.message}"))
            }
        } catch (e: Exception) {
            Log.e(TAG, "WebDAV download failed", e)
            Result.failure(Exception("Не удалось загрузить с WebDAV: ${e.message}"))
        }
    }
}
