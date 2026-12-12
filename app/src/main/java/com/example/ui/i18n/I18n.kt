package com.example.ui.i18n

import java.util.Locale

enum class AppLanguage(val code: String, val title: String) {
    SYSTEM("system", "Auto"),
    RU("ru", "Русский"),
    EN("en", "English"),
    ES("es", "Español"),
    FR("fr", "Français"),
    DE("de", "Deutsch"),
    ZH("zh", "简体中文")
}

interface Strings {
    val appName: String
    val sortCountFormat: (Int) -> String
    val sortUsage: String
    val sortAlphabetical: String
    val sortNewest: String

    val tunnelBannerPrefix: String
    val disconnectButton: String
    val stopShort: String

    val noServersTitle: String
    val noServersSubtitle: String

    val tunnelOnBadge: String
    val autoForwardBadge: String
    val sshTunnelBadge: String
    val sshForwardRoute: (String) -> String

    val actionOpen: String
    val actionEdit: String
    val actionDelete: String

    val addServerTitle: String
    val editServerTitle: String
    val labelNameField: String
    val labelNamePlaceholder: String
    val panelUrlField: String
    val panelUrlPlaceholder: String
    val actionPaste: String
    val panelUsernameField: String
    val panelPasswordField: String
    val panelApiKeyField: String
    val panelApiKeyHint: String
    val panelApiKeyNote: String

    val portForwardHeader: String
    val portForwardSub: String
    val sshHostField: String
    val sshUserField: String
    val sshPortField: String
    val authTypeKey: String
    val authTypePassword: String
    val keyAdded: String
    val privateKeyPrompt: String
    val actionPickFile: String
    val keyPassphraseField: String
    val sshPasswordField: String
    val sshHostKeyTitle: String
    val sshHostKeyHint: String
    val sshHostKeyReset: String
    val sshHostKeyResetDone: String

    val billingSectionHeader: String
    val billingSectionSub: String
    val billingTypeNone: String
    val billingTypeMonthlyDay: String
    val billingTypeInterval: String
    val billingTypeTimeweb: String
    val billingTypeSelectel: String
    val billingTypeBeget: String
    val billingDayLabel: String
    val billingDayHint: String
    val billingIntervalLabel: String
    val billingIntervalHint: String
    val billingTimewebTokenLabel: String
    val billingSelectelKeyLabel: String
    val billingBegetKeyLabel: String
    val billingCostMonthlyLabel: String
    val billingCostMonthlyHint: String
    val billingCheckApiBtn: String
    val billingCheckingApi: String
    val billingRefreshTooltip: String
    val btnExtendBilling: String
    val msgBillingExtended: (String, String) -> String
    val nextPaymentDateLabel: String
    val btnResetToAuto: String
    val btnReset: String
    val autoFromCurrentDate: String
    val cycleStartLabel: String
    val calendarLabel: String

    val billingNotifSectionHeader: String
    val billingNotifToggleLabel: String
    val billingNotifToggleSub: String
    val billingNotifDaysLabel: String
    val billingNotifDay7: String
    val billingNotifDay3: String
    val billingNotifDay1: String
    val billingNotifPermissionDenied: String

    val apiAutoRefreshToggleLabel: String
    val apiAutoRefreshToggleSub: String
    val apiAutoRefreshIntervalLabel: String

    val autoCloseSponsorAdsToggleLabel: String
    val autoCloseSponsorAdsToggleSub: String

    val btnSave: String
    val btnCancel: String
    val btnDelete: String

    val toastKeySelected: String
    val toastKeyPasted: String
    val toastKeyReadError: String

    val deleteServerDialogTitle: String
    val deleteServerDialogText: (String) -> String

    val noPanelSelectedTitle: String
    val noPanelSelectedSubtitle: String
    val btnToServers: String
    val desktopModeTooltip: String
    val mobileModeTooltip: String
    val reloadTooltip: String
    val tunnelConnectingStatus: String
    val tunnelActiveBanner: (Int) -> String
    val tunnelFailedStatus: String
    val btnRetryConnection: String

    val settingsTitle: String
    val tabGeneral: String
    val tabBackup: String
    val tabAbout: String

    val themeTitle: String
    val themeDark: String
    val themeLight: String
    val themeSystem: String

    val languageTitle: String

    val maskIpTitle: String
    val maskIpDescription: String

    val tunnelPolicyTitle: String
    val policyPanelExitTitle: String
    val policyPanelExitDesc: String
    val policyAppCloseTitle: String
    val policyAppCloseDesc: String
    val policyNeverTitle: String
    val policyNeverDesc: String

    val activeTunnelCardTitle: String
    val activeTunnelCardDesc: String
    val btnStopTunnel: String

    val localBackupTitle: String
    val localBackupDesc: String
    val btnSaveFile: String
    val btnLoadFile: String
    val backupPassphraseLabel: String
    val backupPassphraseHint: String
    val backupPassphraseRequired: String
    val shareBackup: String
    val autoBackupTitle: String
    val autoBackupHint: String
    val autoBackupNeedsPassphrase: String
    val restoreConfirmTitle: String
    val restoreConfirmText: String

    val webdavTitle: String
    val webdavDesc: String
    val webdavUrlField: String
    val webdavUserField: String
    val webdavPassField: String
    val btnUpload: String
    val btnDownload: String
    val webdavHint: String
    val urlRequired: String

    val versionPrefix: String
    val btnCheckUpdates: String
    val btnCheckingUpdates: String
    val changelogTitle: String
    val btnGitHub: String

    val updateAvailableTitle: String
    val updateAvailableText: (String, String) -> String
    val btnDownloadInstall: String
    val btnDownloadBrowser: String
    val btnLater: String

    val panelUpdateBadge: (String) -> String
    val panelUpdateDialogTitle: String
    val panelCurrentVersionLabel: String
    val panelLatestVersionLabel: String
    val panelServerLabel: String
    val panelUpdateCommandTitle: String
    val btnOpenGitHubReleases: String
    val btnCopyCommand: String
    val msgCommandCopied: String

    val openTabsTitle: String
    val openTabsCount: (Int) -> String
    val closeTabTooltip: String
    val closeAllTabs: String
    val closeButton: String
    val allServersMenu: String
    val noOpenTabs: String
    val openTabsDrawerTooltip: String
    val selectServerHint: String

    val msgServerSaved: (String) -> String
    val msgServerDeleted: (String) -> String
    val undo: String
    val billingExtended: (String) -> String
    val serverDeleted: (String) -> String
    val msgBackupRestored: (Int) -> String
    val msgWebdavSuccess: String
    val msgUpToDate: (String) -> String
    val msgUpdateAvailable: (String) -> String
}

object RussianStrings : Strings {
    override val appName = "3x manager"
    override val sortCountFormat: (Int) -> String = { count ->
        val rem100 = count % 100
        val rem10 = count % 10
        val word = when {
            rem100 in 11..19 -> "серверов"
            rem10 == 1 -> "сервер"
            rem10 in 2..4 -> "сервера"
            else -> "серверов"
        }
        "$count $word"
    }
    override val sortUsage = "По частоте"
    override val sortAlphabetical = "По алфавиту"
    override val sortNewest = "По дате"

    override val tunnelBannerPrefix = "Туннель: "
    override val disconnectButton = "Отключить"
    override val stopShort = "Откл."

    override val noServersTitle = "Нет сохраненных серверов"
    override val noServersSubtitle = "Нажмите «+» справа снизу, чтобы добавить панель 3x-ui по ссылке"

    override val tunnelOnBadge = "Туннель ВКЛ"
    override val autoForwardBadge = "Автопроброс"
    override val sshTunnelBadge = "SSH Туннель"
    override val sshForwardRoute: (String) -> String = { name -> "SSH Проброс ➔ $name" }

    override val actionOpen = "Открыть"
    override val actionEdit = "Редактировать"
    override val actionDelete = "Удалить"

    override val addServerTitle = "Добавить сервер 3x-ui"
    override val editServerTitle = "Редактировать сервер"
    override val labelNameField = "Название (Label)"
    override val labelNamePlaceholder = "Frankfurt Edge 01"
    override val panelUrlField = "Ссылка на панель (URL) *"
    override val panelUrlPlaceholder = "https://localhost:2370/secret/panel/"
    override val actionPaste = "Вставить"
    override val panelUsernameField = "Логин от панели"
    override val panelPasswordField = "Пароль от панели"
    override val panelApiKeyField = "API-токен панели 3x-ui (опционально)"
    override val panelApiKeyHint = "Для REST API (статус, инбаунды)"
    override val panelApiKeyNote = "API-токен используется для REST API (виджеты, мониторинг). Для автоматического входа в веб-панель (браузер) требуются логин и пароль."

    override val portForwardHeader = "Сервер для проброса портов"
    override val portForwardSub = "Укажите промежуточный SSH-сервер (Intermediate host):"
    override val sshHostField = "SSH Сервер (Intermediate host) *"
    override val sshUserField = "SSH Юзер"
    override val sshPortField = "Порт"
    override val authTypeKey = "SSH Key"
    override val authTypePassword = "Пароль"
    override val keyAdded = "✓ SSH-ключ добавлен"
    override val privateKeyPrompt = "Приватный ключ SSH:"
    override val actionPickFile = "Выбрать файл"
    override val keyPassphraseField = "Passphrase ключа (если есть)"
    override val sshPasswordField = "SSH Пароль"
    override val sshHostKeyTitle = "SSH-ключ хоста"
    override val sshHostKeyHint = "Отпечаток сохранён при первом подключении. Если сервер сменил ключ, сбросьте его и подключитесь заново."
    override val sshHostKeyReset = "Сбросить сохранённый ключ"
    override val sshHostKeyResetDone = "Сохранённый SSH-ключ хоста сброшен"

    override val billingSectionHeader = "Оплата и продление сервера"
    override val billingSectionSub = "Напоминание об оплате и проверка баланса по API"
    override val billingTypeNone = "Отключено"
    override val billingTypeMonthlyDay = "Число месяца"
    override val billingTypeInterval = "Цикл (дней)"
    override val billingTypeTimeweb = "Timeweb Cloud API"
    override val billingTypeSelectel = "Selectel API"
    override val billingTypeBeget = "Beget API"
    override val billingDayLabel = "День месяца оплаты (1-31)"
    override val billingDayHint = "Дата не сдвинется при 30 или 31 дне (напр. всегда 4-го числа)"
    override val billingIntervalLabel = "Интервал оплаты (дней)"
    override val billingIntervalHint = "Например: 30 или 31 день"
    override val billingTimewebTokenLabel = "API-токен Timeweb Cloud"
    override val billingSelectelKeyLabel = "API-ключ Selectel (X-token)"
    override val billingBegetKeyLabel = "Логин:Пароль или API-токен Beget"
    override val billingCostMonthlyLabel = "Стоимость в месяц (₽, опционально)"
    override val billingCostMonthlyHint = "Для расчета оставшихся дней из баланса"
    override val billingCheckApiBtn = "Проверить API"
    override val billingCheckingApi = "Проверка..."
    override val billingRefreshTooltip = "Обновить баланс"
    override val btnExtendBilling = "+1 мес"
    override val msgBillingExtended: (String, String) -> String = { name, date -> "Оплата «$name» продлена до $date" }
    override val nextPaymentDateLabel = "Дата следующей оплаты:"
    override val btnResetToAuto = "Авто-расчет"
    override val btnReset = "Сбросить"
    override val autoFromCurrentDate = "От текущей даты (авто)"
    override val cycleStartLabel = "Стартовый день (дата отсчета цикла):"
    override val calendarLabel = "Календарь"

    override val billingNotifSectionHeader = "Уведомления об оплате серверов"
    override val billingNotifToggleLabel = "Уведомления об оплате"
    override val billingNotifToggleSub = "Напоминать в шторке Android при приближении срока оплаты"
    override val billingNotifDaysLabel = "За сколько дней напоминать:"
    override val billingNotifDay7 = "7 дней"
    override val billingNotifDay3 = "3 дня"
    override val billingNotifDay1 = "1 день"
    override val billingNotifPermissionDenied = "Разрешение на отправку уведомлений не предоставлено"

    override val apiAutoRefreshToggleLabel = "Автообновление баланса API"
    override val apiAutoRefreshToggleSub = "Периодически запрашивать баланс Timeweb, Selectel и Beget"
    override val apiAutoRefreshIntervalLabel = "Интервал обновления (не менее 2 часов):"

    override val autoCloseSponsorAdsToggleLabel = "Автозакрытие рекламы в панели"
    override val autoCloseSponsorAdsToggleSub = "Автоматически скрывать и закрывать баннеры и окна спонсоров в панели 3x-ui"

    override val btnSave = "Сохранить"
    override val btnCancel = "Отмена"
    override val btnDelete = "Удалить"

    override val toastKeySelected = "SSH-ключ успешно выбран"
    override val toastKeyPasted = "Ключ вставлен"
    override val toastKeyReadError = "Ошибка чтения ключа"

    override val deleteServerDialogTitle = "Удалить сервер?"
    override val deleteServerDialogText: (String) -> String = { name -> "Удалить «$name» из списка?" }

    override val noPanelSelectedTitle = "Панель не выбрана"
    override val noPanelSelectedSubtitle = "Выберите панель в списке серверов"
    override val btnToServers = "К списку серверов"
    override val desktopModeTooltip = "Режим ПК"
    override val mobileModeTooltip = "Мобильный режим"
    override val reloadTooltip = "Обновить"
    override val tunnelConnectingStatus = "Подключение SSH-туннеля..."
    override val tunnelActiveBanner: (Int) -> String = { port -> "SSH-туннель активен (: $port)" }
    override val tunnelFailedStatus = "Не удалось установить SSH-туннель"
    override val btnRetryConnection = "Повторить подключение"

    override val settingsTitle = "Настройки"
    override val tabGeneral = "Общие"
    override val tabBackup = "Бэкап"
    override val tabAbout = "О программе"

    override val themeTitle = "Тема оформления"
    override val themeDark = "Темная"
    override val themeLight = "Светлая"
    override val themeSystem = "Системная"

    override val languageTitle = "Язык интерфейса"

    override val maskIpTitle = "Скрытие IP-адресов"
    override val maskIpDescription = "Заменять часть IP звездочками (194.87.***.***)"

    override val tunnelPolicyTitle = "Политика закрытия SSH-туннелей"
    override val policyPanelExitTitle = "Закрывать при выходе из панели"
    override val policyPanelExitDesc = "Туннель выключается при возврате к списку серверов"
    override val policyAppCloseTitle = "Закрывать при выходе из приложения"
    override val policyAppCloseDesc = "Туннель закрывается только при выходе из приложения — сворачивание его не обрывает"
    override val policyNeverTitle = "Не закрывать (держать в фоне)"
    override val policyNeverDesc = "Туннель работает постоянно до ручного отключения"

    override val activeTunnelCardTitle = "Активен фоновый туннель"
    override val activeTunnelCardDesc = "Проброс портов работает в фоновом режиме"
    override val btnStopTunnel = "Остановить туннель"

    override val localBackupTitle = "Локальное сохранение (JSON)"
    override val localBackupDesc = "Экспорт/импорт файла настроек всех серверов"
    override val btnSaveFile = "Сохранить"
    override val btnLoadFile = "Загрузить"
    override val backupPassphraseLabel = "Пароль шифрования бэкапа"
    override val backupPassphraseHint = "Пароль нужен для шифрования файла и копии на WebDAV. Без него бэкап не восстановить."
    override val backupPassphraseRequired = "Сначала задайте пароль шифрования бэкапа"
    override val shareBackup = "Поделиться JSON"
    override val autoBackupTitle = "Автобэкап на WebDAV"
    override val autoBackupHint = "Раз в сутки, хранятся 2 последние копии: backup_1.json и backup_2.json"
    override val autoBackupNeedsPassphrase = "Для автобэкапа задайте пароль шифрования"
    override val restoreConfirmTitle = "Восстановить резервную копию?"
    override val restoreConfirmText = "Текущие серверы останутся, данные из бэкапа добавятся. Продолжить?"

    override val webdavTitle = "Облако WebDAV"
    override val webdavDesc = "Яндекс Диск, Nextcloud, ownCloud или персональный сервер"
    override val webdavUrlField = "URL WebDAV сервера"
    override val webdavUserField = "Логин WebDAV"
    override val webdavPassField = "Пароль (токен приложения)"
    override val btnUpload = "Выгрузить"
    override val btnDownload = "Загрузить"
    override val webdavHint = "Для Яндекс Диска: https://webdav.yandex.ru и пароль приложения из Яндекс ID"
    override val urlRequired = "Укажите URL"

    override val versionPrefix = "Версия"
    override val btnCheckUpdates = "Проверить обновления"
    override val btnCheckingUpdates = "Проверка..."
    override val changelogTitle = "История изменений"
    override val btnGitHub = "Страница на GitHub"

    override val updateAvailableTitle = "Доступно обновление!"
    override val updateAvailableText: (String, String) -> String = { current, latest ->
        "Доступна новая версия $latest (текущая: $current). Скачать и установить сейчас?"
    }
    override val btnDownloadInstall = "Скачать и установить"
    override val btnDownloadBrowser = "Скачать через браузер"
    override val btnLater = "Позже"

    override val panelUpdateBadge: (String) -> String = { ver -> "3x-ui $ver" }
    override val panelUpdateDialogTitle = "Обновление панели 3x-ui"
    override val panelCurrentVersionLabel = "Текущая версия на сервере"
    override val panelLatestVersionLabel = "Доступная версия на GitHub"
    override val panelServerLabel = "Сервер"
    override val panelUpdateCommandTitle = "Команда для обновления на сервере"
    override val btnOpenGitHubReleases = "Открыть GitHub Releases"
    override val btnCopyCommand = "Скопировать команду"
    override val msgCommandCopied = "Команда обновления скопирована в буфер"

    override val openTabsTitle = "Открытые панели"
    override val openTabsCount: (Int) -> String = { count -> "Открыто вкладок: $count" }
    override val closeTabTooltip = "Закрыть вкладку"
    override val closeAllTabs = "Закрыть все"
    override val closeButton = "Закрыть"
    override val allServersMenu = "Главное меню (Все сервера)"
    override val noOpenTabs = "Нет открытых серверов"
    override val openTabsDrawerTooltip = "Открытые серверы"
    override val selectServerHint = "Выберите сервер слева, чтобы открыть панель"

    override val msgServerSaved: (String) -> String = { name -> "Сервер «$name» сохранен" }
    override val msgServerDeleted: (String) -> String = { name -> "Сервер «$name» удален" }
    override val undo = "Отменить"
    override val billingExtended: (String) -> String = { date -> "Оплата продлена до $date" }
    override val serverDeleted: (String) -> String = { name -> "Сервер «$name» удалён" }
    override val msgBackupRestored: (Int) -> String = { count -> "Восстановлено серверов: $count" }
    override val msgWebdavSuccess = "Резервная копия выгружена на WebDAV"
    override val msgUpToDate: (String) -> String = { version -> "У вас установлена последняя версия ($version)" }
    override val msgUpdateAvailable: (String) -> String = { version -> "Доступно обновление: $version!" }
}

object EnglishStrings : Strings {
    override val appName = "3x manager"
    override val sortCountFormat: (Int) -> String = { count ->
        if (count == 1) "1 server" else "$count servers"
    }
    override val sortUsage = "By usage"
    override val sortAlphabetical = "Alphabetical"
    override val sortNewest = "Newest"

    override val tunnelBannerPrefix = "Tunnel: "
    override val disconnectButton = "Disconnect"
    override val stopShort = "Stop"

    override val noServersTitle = "No saved servers"
    override val noServersSubtitle = "Tap '+' at the bottom right to add a 3x-ui panel via link"

    override val tunnelOnBadge = "Tunnel ON"
    override val autoForwardBadge = "Auto forward"
    override val sshTunnelBadge = "SSH Tunnel"
    override val sshForwardRoute: (String) -> String = { name -> "SSH Forward ➔ $name" }

    override val actionOpen = "Open"
    override val actionEdit = "Edit"
    override val actionDelete = "Delete"

    override val addServerTitle = "Add 3x-ui Server"
    override val editServerTitle = "Edit Server"
    override val labelNameField = "Server Name (Label)"
    override val labelNamePlaceholder = "Frankfurt Edge 01"
    override val panelUrlField = "Panel URL *"
    override val panelUrlPlaceholder = "https://localhost:2370/secret/panel/"
    override val actionPaste = "Paste"
    override val panelUsernameField = "Panel Username"
    override val panelPasswordField = "Panel Password"
    override val panelApiKeyField = "3x-ui Panel API Token (optional)"
    override val panelApiKeyHint = "For REST API (status, inbounds)"
    override val panelApiKeyNote = "API token is used for REST API (widgets, monitoring). Login and password are required for the web panel."

    override val portForwardHeader = "Port Forwarding Server"
    override val portForwardSub = "Specify intermediate SSH server (Intermediate host):"
    override val sshHostField = "SSH Server (Intermediate host) *"
    override val sshUserField = "SSH User"
    override val sshPortField = "Port"
    override val authTypeKey = "SSH Key"
    override val authTypePassword = "Password"
    override val keyAdded = "✓ SSH Key added"
    override val privateKeyPrompt = "SSH Private Key:"
    override val actionPickFile = "Pick file"
    override val keyPassphraseField = "Key Passphrase (if any)"
    override val sshPasswordField = "SSH Password"
    override val sshHostKeyTitle = "SSH host key"
    override val sshHostKeyHint = "The fingerprint was saved on first connection. If the server key changed, reset it and connect again."
    override val sshHostKeyReset = "Reset saved host key"
    override val sshHostKeyResetDone = "Saved SSH host key reset"

    override val billingSectionHeader = "Server Renewal & Billing"
    override val billingSectionSub = "Payment reminders and balance tracking via API"
    override val billingTypeNone = "Disabled"
    override val billingTypeMonthlyDay = "Day of month"
    override val billingTypeInterval = "Cycle (days)"
    override val billingTypeTimeweb = "Timeweb Cloud API"
    override val billingTypeSelectel = "Selectel API"
    override val billingTypeBeget = "Beget API"
    override val billingDayLabel = "Payment day of month (1-31)"
    override val billingDayHint = "Date won't shift on 30 or 31 days (e.g. always on 4th)"
    override val billingIntervalLabel = "Payment interval (days)"
    override val billingIntervalHint = "E.g. 30 or 31 days"
    override val billingTimewebTokenLabel = "Timeweb Cloud API token"
    override val billingSelectelKeyLabel = "Selectel API key (X-token)"
    override val billingBegetKeyLabel = "Beget login:password or API token"
    override val billingCostMonthlyLabel = "Monthly cost (RUB, optional)"
    override val billingCostMonthlyHint = "To calculate remaining days from balance"
    override val billingCheckApiBtn = "Check API"
    override val billingCheckingApi = "Checking..."
    override val billingRefreshTooltip = "Refresh balance"
    override val btnExtendBilling = "+1 mo"
    override val msgBillingExtended: (String, String) -> String = { name, date -> "Payment for '$name' extended to $date" }
    override val nextPaymentDateLabel = "Next payment date:"
    override val btnResetToAuto = "Auto calculate"
    override val btnReset = "Reset"
    override val autoFromCurrentDate = "From current date (auto)"
    override val cycleStartLabel = "Cycle start date:"
    override val calendarLabel = "Calendar"

    override val billingNotifSectionHeader = "Server Payment Notifications"
    override val billingNotifToggleLabel = "Payment Reminders"
    override val billingNotifToggleSub = "Notify in Android status bar as due date approaches"
    override val billingNotifDaysLabel = "Notify before due date:"
    override val billingNotifDay7 = "7 days"
    override val billingNotifDay3 = "3 days"
    override val billingNotifDay1 = "1 day"
    override val billingNotifPermissionDenied = "Notification permission was not granted"

    override val apiAutoRefreshToggleLabel = "API Balance Auto-Refresh"
    override val apiAutoRefreshToggleSub = "Periodically check Timeweb, Selectel, and Beget balances"
    override val apiAutoRefreshIntervalLabel = "Check interval (min 2 hours):"

    override val autoCloseSponsorAdsToggleLabel = "Auto-close panel ads"
    override val autoCloseSponsorAdsToggleSub = "Automatically hide and close sponsor banners and popups in 3x-ui panel"

    override val btnSave = "Save"
    override val btnCancel = "Cancel"
    override val btnDelete = "Delete"

    override val toastKeySelected = "SSH key loaded successfully"
    override val toastKeyPasted = "Key pasted"
    override val toastKeyReadError = "Error reading key"

    override val deleteServerDialogTitle = "Delete server?"
    override val deleteServerDialogText: (String) -> String = { name -> "Delete '$name' from list?" }

    override val noPanelSelectedTitle = "No panel selected"
    override val noPanelSelectedSubtitle = "Select a panel from the servers list"
    override val btnToServers = "To server list"
    override val desktopModeTooltip = "Desktop mode"
    override val mobileModeTooltip = "Mobile mode"
    override val reloadTooltip = "Reload"
    override val tunnelConnectingStatus = "Connecting SSH tunnel..."
    override val tunnelActiveBanner: (Int) -> String = { port -> "SSH tunnel active (: $port)" }
    override val tunnelFailedStatus = "Failed to establish SSH tunnel"
    override val btnRetryConnection = "Retry connection"

    override val settingsTitle = "Settings"
    override val tabGeneral = "General"
    override val tabBackup = "Backup"
    override val tabAbout = "About"

    override val themeTitle = "Theme"
    override val themeDark = "Dark"
    override val themeLight = "Light"
    override val themeSystem = "System"

    override val languageTitle = "Interface Language"

    override val maskIpTitle = "Mask IP addresses"
    override val maskIpDescription = "Replace part of IP with asterisks (194.87.***.***)"

    override val tunnelPolicyTitle = "SSH Tunnel Closing Policy"
    override val policyPanelExitTitle = "Close when leaving panel"
    override val policyPanelExitDesc = "Tunnel stops when returning to server list"
    override val policyAppCloseTitle = "Close when exiting app"
    override val policyAppCloseDesc = "Tunnel closes only when you exit the app — minimizing keeps it alive"
    override val policyNeverTitle = "Keep running in background"
    override val policyNeverDesc = "Tunnel runs continuously until manually stopped"

    override val activeTunnelCardTitle = "Background Tunnel Active"
    override val activeTunnelCardDesc = "Port forwarding is running in background"
    override val btnStopTunnel = "Stop Tunnel"

    override val localBackupTitle = "Local Backup (JSON)"
    override val localBackupDesc = "Export or import server configurations file"
    override val btnSaveFile = "Save"
    override val btnLoadFile = "Load"
    override val backupPassphraseLabel = "Backup encryption password"
    override val backupPassphraseHint = "Used to encrypt the file and the WebDAV copy. Without it the backup cannot be restored."
    override val backupPassphraseRequired = "Set a backup encryption password first"
    override val shareBackup = "Share JSON"
    override val autoBackupTitle = "WebDAV auto-backup"
    override val autoBackupHint = "Once a day, keeps the 2 latest copies: backup_1.json and backup_2.json"
    override val autoBackupNeedsPassphrase = "Set an encryption password for auto-backup"
    override val restoreConfirmTitle = "Restore backup?"
    override val restoreConfirmText = "Existing servers stay; data from the backup will be added. Continue?"

    override val webdavTitle = "WebDAV Cloud"
    override val webdavDesc = "Yandex Disk, Nextcloud, ownCloud or custom server"
    override val webdavUrlField = "WebDAV Server URL"
    override val webdavUserField = "WebDAV Username"
    override val webdavPassField = "Password (app token)"
    override val btnUpload = "Upload"
    override val btnDownload = "Download"
    override val webdavHint = "For Yandex Disk: https://webdav.yandex.ru and app password from Yandex ID"
    override val urlRequired = "URL is required"

    override val versionPrefix = "Version"
    override val btnCheckUpdates = "Check for updates"
    override val btnCheckingUpdates = "Checking..."
    override val changelogTitle = "Changelog"
    override val btnGitHub = "GitHub Page"

    override val updateAvailableTitle = "Update Available!"
    override val updateAvailableText: (String, String) -> String = { current, latest ->
        "A new version $latest is available (current: $current). Download and install now?"
    }
    override val btnDownloadInstall = "Download & Install"
    override val btnDownloadBrowser = "Download in Browser"
    override val btnLater = "Later"

    override val panelUpdateBadge: (String) -> String = { ver -> "3x-ui $ver" }
    override val panelUpdateDialogTitle = "3x-ui Panel Update"
    override val panelCurrentVersionLabel = "Installed on server"
    override val panelLatestVersionLabel = "Latest on GitHub"
    override val panelServerLabel = "Server"
    override val panelUpdateCommandTitle = "Update command on server"
    override val btnOpenGitHubReleases = "Open GitHub Releases"
    override val btnCopyCommand = "Copy command"
    override val msgCommandCopied = "Update command copied to clipboard"

    override val openTabsTitle = "Active Panels"
    override val openTabsCount: (Int) -> String = { count -> "Open tabs: $count" }
    override val closeTabTooltip = "Close tab"
    override val closeAllTabs = "Close all"
    override val closeButton = "Close"
    override val allServersMenu = "Main Menu (All Servers)"
    override val noOpenTabs = "No open servers"
    override val openTabsDrawerTooltip = "Open servers"
    override val selectServerHint = "Select a server on the left to open its panel"

    override val msgServerSaved: (String) -> String = { name -> "Server \"$name\" saved" }
    override val msgServerDeleted: (String) -> String = { name -> "Server \"$name\" deleted" }
    override val undo = "Undo"
    override val billingExtended: (String) -> String = { date -> "Payment extended to $date" }
    override val serverDeleted: (String) -> String = { name -> "Server \"$name\" deleted" }
    override val msgBackupRestored: (Int) -> String = { count -> "Restored servers: $count" }
    override val msgWebdavSuccess = "Backup uploaded to WebDAV"
    override val msgUpToDate: (String) -> String = { version -> "You have the latest version ($version)" }
    override val msgUpdateAvailable: (String) -> String = { version -> "Update available: $version!" }
}

fun getAppStrings(language: AppLanguage): Strings {
    return when (language) {
        AppLanguage.RU -> RussianStrings
        AppLanguage.EN -> EnglishStrings
        AppLanguage.ES -> SpanishStrings
        AppLanguage.FR -> FrenchStrings
        AppLanguage.DE -> GermanStrings
        AppLanguage.ZH -> ChineseStrings
        AppLanguage.SYSTEM -> {
            val systemLang = Locale.getDefault().language.lowercase()
            when {
                systemLang.startsWith("ru") || systemLang.startsWith("be") ||
                    systemLang.startsWith("uk") || systemLang.startsWith("kk") -> RussianStrings
                systemLang.startsWith("es") -> SpanishStrings
                systemLang.startsWith("fr") -> FrenchStrings
                systemLang.startsWith("de") -> GermanStrings
                systemLang.startsWith("zh") -> ChineseStrings
                else -> EnglishStrings
            }
        }
    }
}
