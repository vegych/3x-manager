package com.example.ui.i18n

object FrenchStrings : Strings by EnglishStrings {
    override val appName = "3x manager"
    override val sortCountFormat: (Int) -> String = { count ->
        if (count == 1) "1 serveur" else "$count serveurs"
    }
    override val sortUsage = "Par usage"
    override val sortAlphabetical = "Alphabétique"
    override val sortNewest = "Récents"

    override val tunnelBannerPrefix = "Tunnel : "
    override val disconnectButton = "Déconnecter"
    override val stopShort = "Arrêter"

    override val noServersTitle = "Aucun serveur enregistré"
    override val noServersSubtitle = "Appuyez sur « + » en bas à droite pour ajouter un panneau 3x-ui via un lien"

    override val tunnelOnBadge = "Tunnel ON"
    override val autoForwardBadge = "Redirection auto"
    override val sshTunnelBadge = "Tunnel SSH"
    override val sshForwardRoute: (String) -> String = { name -> "Redirection SSH ➔ $name" }

    override val actionOpen = "Ouvrir"
    override val actionEdit = "Modifier"
    override val actionDelete = "Supprimer"

    override val addServerTitle = "Ajouter un serveur 3x-ui"
    override val editServerTitle = "Modifier le serveur"
    override val labelNameField = "Nom du serveur (libellé)"
    override val labelNamePlaceholder = "Frankfurt Edge 01"
    override val panelUrlField = "URL du panneau *"
    override val panelUrlPlaceholder = "https://localhost:2370/secret/panel/"
    override val actionPaste = "Coller"
    override val panelUsernameField = "Utilisateur du panneau"
    override val panelPasswordField = "Mot de passe du panneau"
    override val panelApiKeyField = "Jeton API du panneau 3x-ui (facultatif)"
    override val panelApiKeyHint = "Pour l’API REST (état, inbounds)"
    override val panelApiKeyNote = "Le jeton API sert à l’API REST (widgets, supervision). L’identifiant et le mot de passe sont nécessaires pour le panneau web."

    override val portForwardHeader = "Serveur de redirection de ports"
    override val portForwardSub = "Indiquez le serveur SSH intermédiaire :"
    override val sshHostField = "Serveur SSH (hôte intermédiaire) *"
    override val sshUserField = "Utilisateur SSH"
    override val sshPortField = "Port"
    override val authTypeKey = "Clé SSH"
    override val authTypePassword = "Mot de passe"
    override val keyAdded = "✓ Clé SSH ajoutée"
    override val privateKeyPrompt = "Clé privée SSH :"
    override val actionPickFile = "Choisir un fichier"
    override val keyPassphraseField = "Phrase secrète de la clé (si applicable)"
    override val sshPasswordField = "Mot de passe SSH"
    override val sshHostKeyTitle = "Clé d’hôte SSH"
    override val sshHostKeyHint = "L’empreinte a été enregistrée lors de la première connexion. Si la clé du serveur a changé, réinitialisez-la et reconnectez-vous."
    override val sshHostKeyReset = "Réinitialiser la clé enregistrée"
    override val sshHostKeyResetDone = "Clé d’hôte SSH réinitialisée"

    override val billingSectionHeader = "Renouvellement et facturation"
    override val billingSectionSub = "Rappels de paiement et solde via API"
    override val billingTypeNone = "Désactivé"
    override val billingTypeMonthlyDay = "Jour du mois"
    override val billingTypeInterval = "Cycle (jours)"
    override val billingTypeTimeweb = "Timeweb Cloud API"
    override val billingTypeSelectel = "Selectel API"
    override val billingTypeBeget = "Beget API"
    override val billingDayLabel = "Jour de paiement du mois (1-31)"
    override val billingDayHint = "La date ne se décale pas sur les mois de 30/31 jours (ex. toujours le 4)"
    override val billingIntervalLabel = "Intervalle de paiement (jours)"
    override val billingIntervalHint = "Par exemple 30 ou 31 jours"
    override val billingTimewebTokenLabel = "Jeton API Timeweb Cloud"
    override val billingSelectelKeyLabel = "Clé API Selectel (X-token)"
    override val billingBegetKeyLabel = "Identifiant:mot de passe ou jeton API Beget"
    override val billingCostMonthlyLabel = "Coût mensuel (RUB, facultatif)"
    override val billingCostMonthlyHint = "Pour calculer les jours restants selon le solde"
    override val billingCheckApiBtn = "Vérifier l’API"
    override val billingCheckingApi = "Vérification..."
    override val billingRefreshTooltip = "Actualiser le solde"
    override val btnExtendBilling = "+1 mois"
    override val msgBillingExtended: (String, String) -> String = { name, date ->
        "Paiement de « $name » prolongé jusqu’au $date"
    }
    override val nextPaymentDateLabel = "Prochaine date de paiement :"
    override val btnResetToAuto = "Calcul automatique"
    override val btnReset = "Réinitialiser"
    override val autoFromCurrentDate = "À partir de la date actuelle (auto)"
    override val cycleStartLabel = "Date de début du cycle :"
    override val calendarLabel = "Calendrier"

    override val billingNotifSectionHeader = "Notifications de paiement du serveur"
    override val billingNotifToggleLabel = "Rappels de paiement"
    override val billingNotifToggleSub = "Notifier dans la barre d’état Android à l’approche de l’échéance"
    override val billingNotifDaysLabel = "Prévenir avant l’échéance :"
    override val billingNotifDay7 = "7 jours"
    override val billingNotifDay3 = "3 jours"
    override val billingNotifDay1 = "1 jour"
    override val billingNotifPermissionDenied = "L’autorisation de notification n’a pas été accordée"

    override val apiAutoRefreshToggleLabel = "Actualisation auto du solde API"
    override val apiAutoRefreshToggleSub = "Vérifier périodiquement les soldes Timeweb, Selectel et Beget"
    override val apiAutoRefreshIntervalLabel = "Intervalle de vérification (min. 2 heures) :"

    override val autoCloseSponsorAdsToggleLabel = "Fermer automatiquement les pubs du panneau"
    override val autoCloseSponsorAdsToggleSub = "Masquer et fermer automatiquement les bannières et fenêtres des sponsors dans le panneau 3x-ui"

    override val btnSave = "Enregistrer"
    override val btnCancel = "Annuler"
    override val btnDelete = "Supprimer"

    override val toastKeySelected = "Clé SSH chargée"
    override val toastKeyPasted = "Clé collée"
    override val toastKeyReadError = "Erreur de lecture de la clé"

    override val deleteServerDialogTitle = "Supprimer le serveur ?"
    override val deleteServerDialogText: (String) -> String = { name -> "Supprimer « $name » de la liste ?" }

    override val noPanelSelectedTitle = "Aucun panneau sélectionné"
    override val noPanelSelectedSubtitle = "Sélectionnez un panneau dans la liste des serveurs"
    override val btnToServers = "Vers la liste des serveurs"
    override val desktopModeTooltip = "Mode bureau"
    override val mobileModeTooltip = "Mode mobile"
    override val reloadTooltip = "Recharger"
    override val tunnelConnectingStatus = "Connexion du tunnel SSH..."
    override val tunnelActiveBanner: (Int) -> String = { port -> "Tunnel SSH actif (: $port)" }
    override val tunnelFailedStatus = "Impossible d’établir le tunnel SSH"
    override val btnRetryConnection = "Réessayer"

    override val settingsTitle = "Paramètres"
    override val tabGeneral = "Général"
    override val tabBackup = "Sauvegarde"
    override val tabAbout = "À propos"

    override val themeTitle = "Thème"
    override val themeDark = "Sombre"
    override val themeLight = "Clair"
    override val themeSystem = "Système"

    override val languageTitle = "Langue de l’interface"

    override val maskIpTitle = "Masquer les adresses IP"
    override val maskIpDescription = "Remplacer une partie de l’IP par des astérisques (194.87.***.***)"

    override val tunnelPolicyTitle = "Politique de fermeture du tunnel SSH"
    override val policyPanelExitTitle = "Fermer en quittant le panneau"
    override val policyPanelExitDesc = "Le tunnel s’arrête au retour à la liste des serveurs"
    override val policyAppCloseTitle = "Fermer en quittant l’application"
    override val policyAppCloseDesc = "Le tunnel ne se ferme qu’à la sortie de l’app ; la réduire le maintient actif"
    override val policyNeverTitle = "Maintenir en arrière-plan"
    override val policyNeverDesc = "Le tunnel fonctionne jusqu’à l’arrêt manuel"

    override val activeTunnelCardTitle = "Tunnel d’arrière-plan actif"
    override val activeTunnelCardDesc = "La redirection de ports fonctionne en arrière-plan"
    override val btnStopTunnel = "Arrêter le tunnel"

    override val localBackupTitle = "Sauvegarde locale (JSON)"
    override val localBackupDesc = "Exporter ou importer la configuration de tous les serveurs"
    override val btnSaveFile = "Enregistrer"
    override val btnLoadFile = "Charger"
    override val backupPassphraseLabel = "Mot de passe de chiffrement de la sauvegarde"
    override val backupPassphraseHint = "Sert à chiffrer le fichier et la copie WebDAV. Sans lui, la sauvegarde est irrécupérable."
    override val backupPassphraseRequired = "Définissez d’abord un mot de passe de chiffrement"
    override val shareBackup = "Partager le JSON"
    override val autoBackupTitle = "Sauvegarde auto WebDAV"
    override val autoBackupHint = "Une fois par jour, conserve les 2 dernières copies : backup_1.json et backup_2.json"
    override val autoBackupNeedsPassphrase = "Définissez un mot de passe pour la sauvegarde automatique"
    override val restoreConfirmTitle = "Restaurer la sauvegarde ?"
    override val restoreConfirmText = "Les serveurs actuels sont conservés ; les données de la sauvegarde seront ajoutées. Continuer ?"

    override val webdavTitle = "Cloud WebDAV"
    override val webdavDesc = "Yandex Disk, Nextcloud, ownCloud ou serveur personnel"
    override val webdavUrlField = "URL du serveur WebDAV"
    override val webdavUserField = "Utilisateur WebDAV"
    override val webdavPassField = "Mot de passe (jeton d’application)"
    override val btnUpload = "Envoyer"
    override val btnDownload = "Télécharger"
    override val webdavHint = "Pour Yandex Disk : https://webdav.yandex.ru et mot de passe d’application Yandex ID"
    override val urlRequired = "URL requise"

    override val versionPrefix = "Version"
    override val btnCheckUpdates = "Vérifier les mises à jour"
    override val btnCheckingUpdates = "Vérification..."
    override val changelogTitle = "Historique des versions"
    override val btnGitHub = "Page GitHub"

    override val updateAvailableTitle = "Mise à jour disponible !"
    override val updateAvailableText: (String, String) -> String = { current, latest ->
        "La version $latest est disponible (actuelle : $current). Télécharger et installer maintenant ?"
    }
    override val btnDownloadInstall = "Télécharger et installer"
    override val btnDownloadBrowser = "Télécharger dans le navigateur"
    override val btnLater = "Plus tard"

    override val panelUpdateBadge: (String) -> String = { ver -> "3x-ui $ver" }
    override val panelUpdateDialogTitle = "Mise à jour du panneau 3x-ui"
    override val panelCurrentVersionLabel = "Installée sur le serveur"
    override val panelLatestVersionLabel = "Dernière sur GitHub"
    override val panelServerLabel = "Serveur"
    override val panelUpdateCommandTitle = "Commande de mise à jour sur le serveur"
    override val btnOpenGitHubReleases = "Ouvrir GitHub Releases"
    override val btnCopyCommand = "Copier la commande"
    override val msgCommandCopied = "Commande de mise à jour copiée"

    override val openTabsTitle = "Panneaux ouverts"
    override val openTabsCount: (Int) -> String = { count -> "Onglets ouverts : $count" }
    override val closeTabTooltip = "Fermer l’onglet"
    override val closeAllTabs = "Tout fermer"
    override val closeButton = "Fermer"
    override val allServersMenu = "Menu principal (Tous les serveurs)"
    override val noOpenTabs = "Aucun serveur ouvert"
    override val openTabsDrawerTooltip = "Serveurs ouverts"
    override val selectServerHint = "Sélectionnez un serveur à gauche pour ouvrir son panneau"

    override val msgServerSaved: (String) -> String = { name -> "Serveur « $name » enregistré" }
    override val msgServerDeleted: (String) -> String = { name -> "Serveur « $name » supprimé" }
    override val undo = "Annuler"
    override val billingExtended: (String) -> String = { date -> "Paiement prolongé jusqu’au $date" }
    override val serverDeleted: (String) -> String = { name -> "Serveur « $name » supprimé" }
    override val msgBackupRestored: (Int) -> String = { count -> "Serveurs restaurés : $count" }
    override val msgWebdavSuccess = "Sauvegarde envoyée sur WebDAV"
    override val msgUpToDate: (String) -> String = { version -> "Vous avez la dernière version ($version)" }
    override val msgUpdateAvailable: (String) -> String = { version -> "Mise à jour disponible : $version" }
}
