package com.example.ui.i18n

object SpanishStrings : Strings by EnglishStrings {
    override val appName = "3x manager"
    override val sortCountFormat: (Int) -> String = { count ->
        if (count == 1) "1 servidor" else "$count servidores"
    }
    override val sortUsage = "Por uso"
    override val sortAlphabetical = "Alfabético"
    override val sortNewest = "Recientes"

    override val disconnectButton = "Desconectar"
    override val stopShort = "Parar"

    override val noServersTitle = "No hay servidores guardados"
    override val noServersSubtitle = "Pulsa «+» abajo a la derecha para añadir un panel 3x-ui mediante un enlace"

    override val tunnelOnBadge = "Túnel ON"

    override val actionEdit = "Editar"
    override val actionDelete = "Eliminar"

    override val addServerTitle = "Añadir servidor 3x-ui"
    override val editServerTitle = "Editar servidor"
    override val labelNameField = "Nombre del servidor (etiqueta)"
    override val labelNamePlaceholder = "Frankfurt Edge 01"
    override val panelUrlField = "URL del panel *"
    override val panelUrlPlaceholder = "https://localhost:2370/secret/panel/"
    override val actionPaste = "Pegar"
    override val panelUsernameField = "Usuario del panel"
    override val panelPasswordField = "Contraseña del panel"
    override val panelApiKeyField = "Token API del panel 3x-ui (opcional)"
    override val panelApiKeyHint = "Para la API REST (estado, inbounds)"
    override val panelApiKeyNote = "El token API se usa para la API REST (widgets, monitorización). Para el panel web se necesitan usuario y contraseña."

    override val portForwardHeader = "Servidor de reenvío de puertos"
    override val portForwardSub = "Especifica el servidor SSH intermedio:"
    override val sshHostField = "Servidor SSH (host intermedio) *"
    override val sshUserField = "Usuario SSH"
    override val sshPortField = "Puerto"
    override val authTypeKey = "Clave SSH"
    override val authTypePassword = "Contraseña"
    override val keyAdded = "✓ Clave SSH añadida"
    override val privateKeyPrompt = "Clave privada SSH:"
    override val actionPickFile = "Elegir archivo"
    override val keyPassphraseField = "Frase de contraseña de la clave (si existe)"
    override val sshPasswordField = "Contraseña SSH"
    override val sshHostKeyTitle = "Clave de host SSH"
    override val sshHostKeyHint = "La huella se guardó en la primera conexión. Si la clave del servidor cambió, restablézcala y vuelva a conectar."
    override val sshHostKeyReset = "Restablecer clave guardada"
    override val sshHostKeyResetDone = "Clave de host SSH restablecida"

    override val billingSectionHeader = "Renovación y facturación del servidor"
    override val billingSectionSub = "Recordatorios de pago y saldo vía API"
    override val billingTypeNone = "Desactivado"
    override val billingIntervalLabel = "Intervalo de pago (días)"
    override val billingIntervalHint = "Por ejemplo, 30 o 31 días"
    override val billingTimewebTokenLabel = "Token API de Timeweb Cloud"
    override val billingSelectelKeyLabel = "Clave API de Selectel (X-token)"
    override val billingBegetKeyLabel = "Login:contraseña o token API de Beget"
    override val billingCostMonthlyLabel = "Coste mensual (RUB, opcional)"
    override val billingCostMonthlyHint = "Para calcular los días restantes según el saldo"
    override val billingCheckApiBtn = "Comprobar API"
    override val billingCheckingApi = "Comprobando..."
    override val billingRefreshTooltip = "Actualizar saldo"
    override val btnReset = "Restablecer"
    override val autoFromCurrentDate = "Desde la fecha actual (auto)"
    override val cycleStartLabel = "Fecha de inicio del ciclo:"
    override val calendarLabel = "Calendario"

    override val billingNotifToggleLabel = "Recordatorios de pago"
    override val billingNotifToggleSub = "Notificar en la barra de estado de Android al acercarse la fecha"
    override val billingNotifDaysLabel = "Avisar antes de la fecha:"
    override val billingNotifDay7 = "7 días"
    override val billingNotifDay3 = "3 días"
    override val billingNotifDay1 = "1 día"
    override val billingNotifPermissionDenied = "No se concedió el permiso de notificaciones"


    override val autoCloseSponsorAdsToggleLabel = "Cerrar anuncios del panel automáticamente"
    override val autoCloseSponsorAdsToggleSub = "Ocultar y cerrar automáticamente banners y ventanas de patrocinadores en el panel 3x-ui"

    override val btnSave = "Guardar"
    override val btnCancel = "Cancelar"
    override val btnDelete = "Eliminar"

    override val toastKeySelected = "Clave SSH cargada correctamente"
    override val toastKeyPasted = "Clave pegada"
    override val toastKeyReadError = "Error al leer la clave"

    override val deleteServerDialogTitle = "¿Eliminar servidor?"
    override val deleteServerDialogText: (String) -> String = { name -> "¿Eliminar «$name» de la lista?" }

    override val desktopModeTooltip = "Modo escritorio"
    override val mobileModeTooltip = "Modo móvil"
    override val reloadTooltip = "Recargar"

    override val settingsTitle = "Ajustes"
    override val tabGeneral = "General"
    override val tabBackup = "Copia de seguridad"

    override val themeTitle = "Tema"
    override val themeDark = "Oscuro"
    override val themeLight = "Claro"
    override val themeSystem = "Sistema"

    override val languageTitle = "Idioma de la interfaz"

    override val maskIpTitle = "Ocultar direcciones IP"

    override val tunnelPolicyTitle = "Política de cierre del túnel SSH"
    override val policyPanelExitTitle = "Cerrar al salir del panel"
    override val policyPanelExitDesc = "El túnel se detiene al volver a la lista de servidores"
    override val policyAppCloseTitle = "Cerrar al salir de la aplicación"
    override val policyAppCloseDesc = "El túnel solo se cierra al salir de la app; minimizarla lo mantiene activo"
    override val policyNeverTitle = "Mantener en segundo plano"
    override val policyNeverDesc = "El túnel funciona continuamente hasta detenerlo manualmente"


    override val localBackupTitle = "Copia local (JSON)"
    override val localBackupDesc = "Exportar o importar la configuración de todos los servidores"
    override val btnSaveFile = "Guardar"
    override val btnLoadFile = "Cargar"
    override val backupPassphraseLabel = "Contraseña de cifrado de la copia"
    override val backupPassphraseHint = "Se usa para cifrar el archivo y la copia en WebDAV. Sin ella no se puede restaurar."
    override val backupPassphraseRequired = "Primero establece una contraseña de cifrado"
    override val shareBackup = "Compartir JSON"
    override val autoBackupTitle = "Copia automática en WebDAV"
    override val autoBackupHint = "Una vez al día, conserva las 2 últimas copias: backup_1.json y backup_2.json"
    override val autoBackupNeedsPassphrase = "Establece una contraseña para la copia automática"
    override val restoreConfirmTitle = "¿Restaurar copia de seguridad?"
    override val restoreConfirmText = "Los servidores actuales se mantienen; se añadirán los datos de la copia. ¿Continuar?"

    override val webdavTitle = "Nube WebDAV"
    override val webdavDesc = "Yandex Disk, Nextcloud, ownCloud o servidor propio"
    override val webdavUrlField = "URL del servidor WebDAV"
    override val webdavUserField = "Usuario de WebDAV"
    override val webdavPassField = "Contraseña (token de la app)"
    override val btnUpload = "Subir"
    override val btnDownload = "Descargar"
    override val urlRequired = "Se requiere URL"

    override val versionPrefix = "Versión"
    override val btnCheckUpdates = "Buscar actualizaciones"
    override val changelogTitle = "Historial de cambios"

    override val updateAvailableTitle = "¡Actualización disponible!"
    override val btnDownloadInstall = "Descargar e instalar"
    override val btnDownloadBrowser = "Descargar en el navegador"
    override val btnLater = "Más tarde"

    override val panelUpdateBadge: (String) -> String = { ver -> "3x-ui $ver" }
    override val panelUpdateDialogTitle = "Actualización del panel 3x-ui"
    override val panelCurrentVersionLabel = "Instalada en el servidor"
    override val panelLatestVersionLabel = "Última en GitHub"
    override val panelServerLabel = "Servidor"
    override val btnOpenGitHubReleases = "Abrir GitHub Releases"

    override val openTabsTitle = "Paneles abiertos"
    override val openTabsCount: (Int) -> String = { count -> "Pestañas abiertas: $count" }
    override val closeTabTooltip = "Cerrar pestaña"
    override val closeAllTabs = "Cerrar todo"
    override val closeButton = "Cerrar"
    override val allServersMenu = "Menú principal (Todos los servidores)"
    override val noOpenTabs = "No hay servidores abiertos"
    override val openTabsDrawerTooltip = "Servidores abiertos"
    override val selectServerHint = "Selecciona un servidor a la izquierda para abrir su panel"

    override val msgServerSaved: (String) -> String = { name -> "Servidor «$name» guardado" }
    override val undo = "Deshacer"
    override val billingExtended: (String) -> String = { date -> "Pago ampliado hasta $date" }
    override val serverDeleted: (String) -> String = { name -> "Servidor «$name» eliminado" }
    override val msgBackupRestored: (Int) -> String = { count -> "Servidores restaurados: $count" }
}
