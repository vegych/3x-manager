package com.example.ui.i18n

object ChineseStrings : Strings by EnglishStrings {
    override val appName = "3x manager"
    override val sortCountFormat: (Int) -> String = { count -> "$count 个服务器" }
    override val sortUsage = "按使用频率"
    override val sortAlphabetical = "按字母"
    override val sortNewest = "最新"

    override val tunnelBannerPrefix = "隧道："
    override val disconnectButton = "断开"
    override val stopShort = "停止"

    override val noServersTitle = "没有已保存的服务器"
    override val noServersSubtitle = "点击右下角的「+」通过链接添加 3x-ui 面板"

    override val tunnelOnBadge = "隧道已开启"
    override val autoForwardBadge = "自动转发"
    override val sshTunnelBadge = "SSH 隧道"
    override val sshForwardRoute: (String) -> String = { name -> "SSH 转发 ➔ $name" }

    override val actionOpen = "打开"
    override val actionEdit = "编辑"
    override val actionDelete = "删除"

    override val addServerTitle = "添加 3x-ui 服务器"
    override val editServerTitle = "编辑服务器"
    override val labelNameField = "服务器名称（标签）"
    override val labelNamePlaceholder = "Frankfurt Edge 01"
    override val panelUrlField = "面板 URL *"
    override val panelUrlPlaceholder = "https://localhost:2370/secret/panel/"
    override val actionPaste = "粘贴"
    override val panelUsernameField = "面板用户名"
    override val panelPasswordField = "面板密码"
    override val panelApiKeyField = "3x-ui 面板 API 令牌（可选）"
    override val panelApiKeyHint = "用于 REST API（状态、入站）"
    override val panelApiKeyNote = "API 令牌用于 REST API（小组件、监控）。登录 Web 面板需要用户名和密码。"

    override val portForwardHeader = "端口转发服务器"
    override val portForwardSub = "指定中间 SSH 服务器："
    override val sshHostField = "SSH 服务器（中间主机）*"
    override val sshUserField = "SSH 用户"
    override val sshPortField = "端口"
    override val authTypeKey = "SSH 密钥"
    override val authTypePassword = "密码"
    override val keyAdded = "✓ SSH 密钥已添加"
    override val privateKeyPrompt = "SSH 私钥："
    override val actionPickFile = "选择文件"
    override val keyPassphraseField = "密钥密码（如有）"
    override val sshPasswordField = "SSH 密码"
    override val sshHostKeyTitle = "SSH 主机密钥"
    override val sshHostKeyHint = "首次连接时已保存指纹。如果服务器密钥已更改，请重置后重新连接。"
    override val sshHostKeyReset = "重置已保存的密钥"
    override val sshHostKeyResetDone = "SSH 主机密钥已重置"

    override val billingSectionHeader = "服务器续费与账单"
    override val billingSectionSub = "通过 API 提供付款提醒和余额"
    override val billingTypeNone = "已关闭"
    override val billingTypeMonthlyDay = "每月日期"
    override val billingTypeInterval = "周期（天）"
    override val billingTypeTimeweb = "Timeweb Cloud API"
    override val billingTypeSelectel = "Selectel API"
    override val billingTypeBeget = "Beget API"
    override val billingDayLabel = "付款日期（1-31）"
    override val billingDayHint = "在 30/31 天的月份不会偏移（例如始终 4 号）"
    override val billingIntervalLabel = "付款间隔（天）"
    override val billingIntervalHint = "例如 30 或 31 天"
    override val billingTimewebTokenLabel = "Timeweb Cloud API 令牌"
    override val billingSelectelKeyLabel = "Selectel API 密钥（X-token）"
    override val billingBegetKeyLabel = "Beget 登录名:密码或 API 令牌"
    override val billingCostMonthlyLabel = "每月费用（RUB，可选）"
    override val billingCostMonthlyHint = "根据余额计算剩余天数"
    override val billingCheckApiBtn = "检查 API"
    override val billingCheckingApi = "检查中…"
    override val billingRefreshTooltip = "刷新余额"
    override val btnExtendBilling = "+1 个月"
    override val msgBillingExtended: (String, String) -> String = { name, date ->
        "「$name」的付款已延长至 $date"
    }
    override val nextPaymentDateLabel = "下次付款日期："
    override val btnResetToAuto = "自动计算"
    override val btnReset = "重置"
    override val autoFromCurrentDate = "从当前日期开始（自动）"
    override val cycleStartLabel = "周期开始日期："
    override val calendarLabel = "日历"

    override val billingNotifSectionHeader = "服务器付款通知"
    override val billingNotifToggleLabel = "付款提醒"
    override val billingNotifToggleSub = "临近到期时在 Android 状态栏提醒"
    override val billingNotifDaysLabel = "提前提醒天数："
    override val billingNotifDay7 = "7 天"
    override val billingNotifDay3 = "3 天"
    override val billingNotifDay1 = "1 天"
    override val billingNotifPermissionDenied = "未授予通知权限"

    override val apiAutoRefreshToggleLabel = "API 余额自动刷新"
    override val apiAutoRefreshToggleSub = "定期检查 Timeweb、Selectel 和 Beget 余额"
    override val apiAutoRefreshIntervalLabel = "检查间隔（至少 2 小时）："

    override val autoCloseSponsorAdsToggleLabel = "自动关闭面板广告"
    override val autoCloseSponsorAdsToggleSub = "自动隐藏并关闭 3x-ui 面板中的赞助商横幅和弹窗"

    override val btnSave = "保存"
    override val btnCancel = "取消"
    override val btnDelete = "删除"

    override val toastKeySelected = "SSH 密钥已加载"
    override val toastKeyPasted = "密钥已粘贴"
    override val toastKeyReadError = "读取密钥时出错"

    override val deleteServerDialogTitle = "删除服务器？"
    override val deleteServerDialogText: (String) -> String = { name -> "从列表中删除「$name」？" }

    override val noPanelSelectedTitle = "未选择面板"
    override val noPanelSelectedSubtitle = "从服务器列表中选择面板"
    override val btnToServers = "返回服务器列表"
    override val desktopModeTooltip = "桌面模式"
    override val mobileModeTooltip = "移动模式"
    override val reloadTooltip = "刷新"
    override val tunnelConnectingStatus = "正在连接 SSH 隧道…"
    override val tunnelActiveBanner: (Int) -> String = { port -> "SSH 隧道已启用（: $port）" }
    override val tunnelFailedStatus = "无法建立 SSH 隧道"
    override val btnRetryConnection = "重试连接"

    override val settingsTitle = "设置"
    override val tabGeneral = "常规"
    override val tabBackup = "备份"
    override val tabAbout = "关于"

    override val themeTitle = "主题"
    override val themeDark = "深色"
    override val themeLight = "浅色"
    override val themeSystem = "系统"

    override val languageTitle = "界面语言"

    override val maskIpTitle = "隐藏 IP 地址"
    override val maskIpDescription = "用星号替换部分 IP（194.87.***.***）"

    override val tunnelPolicyTitle = "SSH 隧道关闭策略"
    override val policyPanelExitTitle = "离开面板时关闭"
    override val policyPanelExitDesc = "返回服务器列表时停止隧道"
    override val policyAppCloseTitle = "退出应用时关闭"
    override val policyAppCloseDesc = "仅在退出应用时关闭隧道——最小化会保持连接"
    override val policyNeverTitle = "后台保持运行"
    override val policyNeverDesc = "隧道持续运行，直到手动停止"

    override val activeTunnelCardTitle = "后台隧道已启用"
    override val activeTunnelCardDesc = "端口转发正在后台运行"
    override val btnStopTunnel = "停止隧道"

    override val localBackupTitle = "本地备份（JSON）"
    override val localBackupDesc = "导出或导入所有服务器配置"
    override val btnSaveFile = "保存"
    override val btnLoadFile = "加载"
    override val backupPassphraseLabel = "备份加密密码"
    override val backupPassphraseHint = "用于加密文件和 WebDAV 副本。没有密码将无法恢复。"
    override val backupPassphraseRequired = "请先设置备份加密密码"
    override val shareBackup = "分享 JSON"
    override val autoBackupTitle = "WebDAV 自动备份"
    override val autoBackupHint = "每天一次，保留最近 2 份：backup_1.json 和 backup_2.json"
    override val autoBackupNeedsPassphrase = "请设置自动备份密码"
    override val restoreConfirmTitle = "恢复备份？"
    override val restoreConfirmText = "现有服务器会保留，备份数据将被添加。继续？"

    override val webdavTitle = "WebDAV 云"
    override val webdavDesc = "Yandex Disk、Nextcloud、ownCloud 或自建服务器"
    override val webdavUrlField = "WebDAV 服务器 URL"
    override val webdavUserField = "WebDAV 用户名"
    override val webdavPassField = "密码（应用令牌）"
    override val btnUpload = "上传"
    override val btnDownload = "下载"
    override val webdavHint = "Yandex Disk：https://webdav.yandex.ru，使用 Yandex ID 的应用密码"
    override val urlRequired = "需要 URL"

    override val versionPrefix = "版本"
    override val btnCheckUpdates = "检查更新"
    override val btnCheckingUpdates = "检查中…"
    override val changelogTitle = "更新日志"
    override val btnGitHub = "GitHub 页面"

    override val updateAvailableTitle = "有可用更新！"
    override val updateAvailableText: (String, String) -> String = { current, latest ->
        "新版本 $latest 可用（当前：$current）。现在下载并安装？"
    }
    override val btnDownloadInstall = "下载并安装"
    override val btnDownloadBrowser = "在浏览器中下载"
    override val btnLater = "稍后"

    override val panelUpdateBadge: (String) -> String = { ver -> "3x-ui $ver" }
    override val panelUpdateDialogTitle = "3x-ui 面板更新"
    override val panelCurrentVersionLabel = "服务器上已安装"
    override val panelLatestVersionLabel = "GitHub 最新版本"
    override val panelServerLabel = "服务器"
    override val panelUpdateCommandTitle = "服务器上的更新命令"
    override val btnOpenGitHubReleases = "打开 GitHub Releases"
    override val btnCopyCommand = "复制命令"
    override val msgCommandCopied = "更新命令已复制"

    override val openTabsTitle = "已打开面板"
    override val openTabsCount: (Int) -> String = { count -> "已打开标签：$count" }
    override val closeTabTooltip = "关闭标签"
    override val closeAllTabs = "全部关闭"
    override val closeButton = "关闭"
    override val allServersMenu = "主菜单（所有服务器）"
    override val noOpenTabs = "没有打开的服务器"
    override val openTabsDrawerTooltip = "已打开服务器"
    override val selectServerHint = "在左侧选择服务器以打开面板"

    override val msgServerSaved: (String) -> String = { name -> "服务器「$name」已保存" }
    override val msgServerDeleted: (String) -> String = { name -> "服务器「$name」已删除" }
    override val undo = "撤销"
    override val billingExtended: (String) -> String = { date -> "付款已延长至 $date" }
    override val serverDeleted: (String) -> String = { name -> "服务器「$name」已删除" }
    override val msgBackupRestored: (Int) -> String = { count -> "已恢复服务器：$count" }
    override val msgWebdavSuccess = "备份已上传到 WebDAV"
    override val msgUpToDate: (String) -> String = { version -> "您已是最新版本（$version）" }
    override val msgUpdateAvailable: (String) -> String = { version -> "有可用更新：$version" }
}
