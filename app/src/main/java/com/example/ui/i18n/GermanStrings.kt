package com.example.ui.i18n

object GermanStrings : Strings by EnglishStrings {
    override val appName = "3x manager"
    override val sortCountFormat: (Int) -> String = { count ->
        if (count == 1) "1 Server" else "$count Server"
    }
    override val sortUsage = "Nach Nutzung"
    override val sortAlphabetical = "Alphabetisch"
    override val sortNewest = "Neueste"

    override val disconnectButton = "Trennen"
    override val stopShort = "Stopp"

    override val noServersTitle = "Keine Server gespeichert"
    override val noServersSubtitle = "Tippen Sie unten rechts auf „+“, um ein 3x-ui-Panel per Link hinzuzufügen"

    override val tunnelOnBadge = "Tunnel AN"

    override val actionEdit = "Bearbeiten"
    override val actionDelete = "Löschen"

    override val addServerTitle = "3x-ui-Server hinzufügen"
    override val editServerTitle = "Server bearbeiten"
    override val labelNameField = "Servername (Bezeichnung)"
    override val labelNamePlaceholder = "Frankfurt Edge 01"
    override val panelUrlField = "Panel-URL *"
    override val panelUrlPlaceholder = "https://localhost:2370/secret/panel/"
    override val actionPaste = "Einfügen"
    override val panelUsernameField = "Panel-Benutzername"
    override val panelPasswordField = "Panel-Passwort"
    override val panelApiKeyField = "3x-ui Panel-API-Token (optional)"
    override val panelApiKeyHint = "Für REST-API (Status, Inbounds)"
    override val panelApiKeyNote = "Der API-Token dient der REST-API (Widgets, Monitoring). Für das Web-Panel sind Benutzername und Passwort erforderlich."

    override val portForwardHeader = "Port-Weiterleitungsserver"
    override val portForwardSub = "SSH-Zwischenserver angeben:"
    override val sshHostField = "SSH-Server (Zwischenhost) *"
    override val sshUserField = "SSH-Benutzer"
    override val sshPortField = "Port"
    override val authTypeKey = "SSH-Schlüssel"
    override val authTypePassword = "Passwort"
    override val keyAdded = "✓ SSH-Schlüssel hinzugefügt"
    override val privateKeyPrompt = "Privater SSH-Schlüssel:"
    override val actionPickFile = "Datei wählen"
    override val keyPassphraseField = "Schlüssel-Passphrase (falls vorhanden)"
    override val sshPasswordField = "SSH-Passwort"
    override val sshHostKeyTitle = "SSH-Hostschlüssel"
    override val sshHostKeyHint = "Der Fingerabdruck wurde beim ersten Verbinden gespeichert. Wenn sich der Serverschlüssel geändert hat, setzen Sie ihn zurück und verbinden Sie erneut."
    override val sshHostKeyReset = "Gespeicherten Schlüssel zurücksetzen"
    override val sshHostKeyResetDone = "SSH-Hostschlüssel zurückgesetzt"

    override val billingSectionHeader = "Server-Verlängerung & Abrechnung"
    override val billingSectionSub = "Zahlungserinnerungen und Guthaben über API"
    override val billingTypeNone = "Deaktiviert"
    override val billingIntervalLabel = "Zahlungsintervall (Tage)"
    override val billingIntervalHint = "Zum Beispiel 30 oder 31 Tage"
    override val billingTimewebTokenLabel = "Timeweb Cloud API-Token"
    override val billingSelectelKeyLabel = "Selectel API-Schlüssel (X-token)"
    override val billingBegetKeyLabel = "Beget Login:Passwort oder API-Token"
    override val billingCostMonthlyLabel = "Monatliche Kosten (RUB, optional)"
    override val billingCostMonthlyHint = "Zur Berechnung der Resttage aus dem Guthaben"
    override val billingCheckApiBtn = "API prüfen"
    override val billingCheckingApi = "Prüfe..."
    override val billingRefreshTooltip = "Guthaben aktualisieren"
    override val btnReset = "Zurücksetzen"
    override val autoFromCurrentDate = "Ab heutigem Datum (auto)"
    override val cycleStartLabel = "Zyklusstart:"
    override val calendarLabel = "Kalender"

    override val billingNotifToggleLabel = "Zahlungserinnerungen"
    override val billingNotifToggleSub = "In der Android-Statusleiste benachrichtigen, wenn die Fälligkeit naht"
    override val billingNotifDaysLabel = "Erinnern vor Fälligkeit:"
    override val billingNotifDay7 = "7 Tage"
    override val billingNotifDay3 = "3 Tage"
    override val billingNotifDay1 = "1 Tag"
    override val billingNotifPermissionDenied = "Benachrichtigungsberechtigung wurde nicht erteilt"


    override val autoCloseSponsorAdsToggleLabel = "Panel-Werbung automatisch schließen"
    override val autoCloseSponsorAdsToggleSub = "Sponsoren-Banner und -Popups im 3x-ui-Panel automatisch ausblenden und schließen"

    override val btnSave = "Speichern"
    override val btnCancel = "Abbrechen"
    override val btnDelete = "Löschen"

    override val toastKeySelected = "SSH-Schlüssel geladen"
    override val toastKeyPasted = "Schlüssel eingefügt"
    override val toastKeyReadError = "Fehler beim Lesen des Schlüssels"

    override val deleteServerDialogTitle = "Server löschen?"
    override val deleteServerDialogText: (String) -> String = { name -> "„$name“ aus der Liste löschen?" }

    override val desktopModeTooltip = "Desktop-Modus"
    override val mobileModeTooltip = "Mobilmodus"
    override val reloadTooltip = "Neu laden"

    override val settingsTitle = "Einstellungen"
    override val tabGeneral = "Allgemein"
    override val tabBackup = "Backup"

    override val themeTitle = "Design"
    override val themeDark = "Dunkel"
    override val themeLight = "Hell"
    override val themeSystem = "System"

    override val languageTitle = "Sprache der Oberfläche"

    override val maskIpTitle = "IP-Adressen maskieren"

    override val tunnelPolicyTitle = "Richtlinie zum Schließen des SSH-Tunnels"
    override val policyPanelExitTitle = "Beim Verlassen des Panels schließen"
    override val policyPanelExitDesc = "Der Tunnel stoppt bei der Rückkehr zur Serverliste"
    override val policyAppCloseTitle = "Beim Beenden der App schließen"
    override val policyAppCloseDesc = "Der Tunnel wird nur beim Beenden der App geschlossen – Minimieren hält ihn aktiv"
    override val policyNeverTitle = "Im Hintergrund weiterlaufen lassen"
    override val policyNeverDesc = "Der Tunnel läuft bis zum manuellen Stoppen"


    override val localBackupTitle = "Lokales Backup (JSON)"
    override val localBackupDesc = "Konfiguration aller Server exportieren oder importieren"
    override val btnSaveFile = "Speichern"
    override val btnLoadFile = "Laden"
    override val backupPassphraseLabel = "Verschlüsselungspasswort für Backups"
    override val backupPassphraseHint = "Verschlüsselt die Datei und die WebDAV-Kopie. Ohne es kann das Backup nicht wiederhergestellt werden."
    override val backupPassphraseRequired = "Legen Sie zuerst ein Verschlüsselungspasswort fest"
    override val shareBackup = "JSON teilen"
    override val autoBackupTitle = "WebDAV-Auto-Backup"
    override val autoBackupHint = "Einmal täglich, behält die 2 neuesten Kopien: backup_1.json und backup_2.json"
    override val autoBackupNeedsPassphrase = "Legen Sie ein Passwort für das Auto-Backup fest"
    override val restoreConfirmTitle = "Backup wiederherstellen?"
    override val restoreConfirmText = "Vorhandene Server bleiben erhalten; Daten aus dem Backup werden hinzugefügt. Fortfahren?"

    override val webdavTitle = "WebDAV-Cloud"
    override val webdavDesc = "Yandex Disk, Nextcloud, ownCloud oder eigener Server"
    override val webdavUrlField = "WebDAV-Server-URL"
    override val webdavUserField = "WebDAV-Benutzername"
    override val webdavPassField = "Passwort (App-Token)"
    override val btnUpload = "Hochladen"
    override val btnDownload = "Herunterladen"
    override val urlRequired = "URL erforderlich"

    override val versionPrefix = "Version"
    override val btnCheckUpdates = "Nach Updates suchen"
    override val changelogTitle = "Änderungsverlauf"

    override val updateAvailableTitle = "Update verfügbar!"
    override val btnDownloadInstall = "Herunterladen & installieren"
    override val btnDownloadBrowser = "Im Browser herunterladen"
    override val btnLater = "Später"

    override val panelUpdateBadge: (String) -> String = { ver -> "3x-ui $ver" }
    override val panelUpdateDialogTitle = "3x-ui Panel-Update"
    override val panelCurrentVersionLabel = "Auf dem Server installiert"
    override val panelLatestVersionLabel = "Neueste auf GitHub"
    override val panelServerLabel = "Server"
    override val btnOpenGitHubReleases = "GitHub Releases öffnen"

    override val openTabsTitle = "Geöffnete Panels"
    override val openTabsCount: (Int) -> String = { count -> "Geöffnete Tabs: $count" }
    override val closeTabTooltip = "Tab schließen"
    override val closeAllTabs = "Alle schließen"
    override val closeButton = "Schließen"
    override val allServersMenu = "Hauptmenü (Alle Server)"
    override val noOpenTabs = "Keine Server geöffnet"
    override val openTabsDrawerTooltip = "Geöffnete Server"
    override val selectServerHint = "Wählen Sie links einen Server, um sein Panel zu öffnen"

    override val msgServerSaved: (String) -> String = { name -> "Server „$name“ gespeichert" }
    override val undo = "Rückgängig"
    override val billingExtended: (String) -> String = { date -> "Zahlung verlängert bis $date" }
    override val serverDeleted: (String) -> String = { name -> "Server „$name“ gelöscht" }
    override val msgBackupRestored: (Int) -> String = { count -> "Server wiederhergestellt: $count" }
}
