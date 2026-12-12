package com.example.util

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.data.backup.BackupCrypto
import com.example.data.backup.BackupManager
import com.example.data.repository.AppRepository
import kotlinx.coroutines.flow.first

/**
 * Daily encrypted WebDAV backup. Two fixed slots are rotated, so the server keeps
 * the two most recent copies without needing directory listing/deletion support.
 */
class AutoBackupWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val prefs = applicationContext.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("auto_backup_enabled", false)) return Result.success()

        val passphrase = SecretCipher.decrypt(prefs.getString("backup_passphrase", "") ?: "")
        val webdavUrl = prefs.getString("webdav_url", "") ?: ""
        if (passphrase.isBlank() || webdavUrl.isBlank()) return Result.success()

        val webdavUser = prefs.getString("webdav_user", "") ?: ""
        val webdavPass = SecretCipher.decrypt(prefs.getString("webdav_pass", "") ?: "")
        val closePolicy = prefs.getString("tunnel_close_policy", "ON_APP_CLOSE") ?: "ON_APP_CLOSE"

        val repository = AppRepository(applicationContext)
        repository.encryptLegacySecrets()
        val servers = repository.allServers.first()
        val tunnels = repository.allTunnels.first()

        if (servers.isEmpty()) return Result.success()

        return try {
            val json = BackupManager.createBackupJson(servers, tunnels, closePolicy)
            val encrypted = BackupCrypto.encrypt(json, passphrase)
            val slot = if (prefs.getInt("auto_backup_slot", 1) == 2) 2 else 1
            val targetUrl = BackupManager.backupUrlForSlot(webdavUrl, slot)
            val upload = BackupManager.uploadToWebdav(targetUrl, webdavUser, webdavPass, encrypted)
            if (upload.isSuccess) {
                prefs.edit()
                    .putInt("auto_backup_slot", if (slot == 1) 2 else 1)
                    .putLong("auto_backup_last_at", System.currentTimeMillis())
                    .apply()
                Result.success()
            } else {
                if (runAttemptCount >= 3) Result.failure() else Result.retry()
            }
        } catch (t: Throwable) {
            if (runAttemptCount >= 3) Result.failure() else Result.retry()
        }
    }
}
