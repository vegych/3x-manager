package com.example.data.repository

import android.content.Context
import com.example.data.db.AppDatabase
import com.example.data.db.ServerEntity
import com.example.data.db.TunnelConfigEntity
import com.example.data.db.withDecryptedSecrets
import com.example.data.db.withEncryptedSecrets
import com.example.service.NetworkUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class AppRepository(context: Context) {
    private val appContext = context.applicationContext
    private val database = AppDatabase.getDatabase(appContext)
    private val serverDao = database.serverDao()
    private val tunnelDao = database.tunnelDao()
    private val prefs = appContext.getSharedPreferences("app_settings", Context.MODE_PRIVATE)

    val allServers: Flow<List<ServerEntity>> =
        serverDao.getAllServers().map { list -> list.map { it.withDecryptedSecrets() } }
    val allTunnels: Flow<List<TunnelConfigEntity>> =
        tunnelDao.getAllTunnels().map { list -> list.map { it.withDecryptedSecrets() } }
    val defaultServer: Flow<ServerEntity?> =
        serverDao.getDefaultServer().map { it?.withDecryptedSecrets() }

    /** One-time migration of rows written before secret encryption was introduced. */
    suspend fun encryptLegacySecrets() = withContext(Dispatchers.IO) {
        if (prefs.getBoolean("secrets_encrypted_v1", false)) return@withContext
        val servers = serverDao.getAllServers().firstOrNull().orEmpty()
        servers.forEach { serverDao.updateServer(it.withEncryptedSecrets()) }
        val tunnels = tunnelDao.getAllTunnels().firstOrNull().orEmpty()
        tunnels.forEach { tunnelDao.updateTunnel(it.withEncryptedSecrets()) }
        prefs.edit().putBoolean("secrets_encrypted_v1", true).apply()
    }

    suspend fun recordServerUsage(id: Long) = withContext(Dispatchers.IO) {
        serverDao.incrementUsage(id)
    }

    suspend fun saveServer(server: ServerEntity): Long = withContext(Dispatchers.IO) {
        val stored = server.withEncryptedSecrets()
        if (server.id == 0L) {
            val id = serverDao.insertServer(stored)
            if (server.isDefault) {
                serverDao.clearDefaultServer()
                serverDao.setDefaultServer(id)
            }
            id
        } else {
            serverDao.updateServer(stored)
            if (server.isDefault) {
                serverDao.clearDefaultServer()
                serverDao.setDefaultServer(server.id)
            }
            server.id
        }
    }

    /** Re-inserts a deleted server with its original id (used by the delete-undo action). */
    suspend fun restoreServer(server: ServerEntity): Long = withContext(Dispatchers.IO) {
        val stored = server.withEncryptedSecrets()
        val id = serverDao.insertServer(stored)
        if (server.isDefault) {
            serverDao.clearDefaultServer()
            serverDao.setDefaultServer(id)
        }
        id
    }

    suspend fun deleteServer(server: ServerEntity) = withContext(Dispatchers.IO) {
        serverDao.deleteServer(server)
    }

    suspend fun setDefaultServer(id: Long) = withContext(Dispatchers.IO) {
        serverDao.clearDefaultServer()
        serverDao.setDefaultServer(id)
    }

    suspend fun pingServer(server: ServerEntity, tunnelPort: Int? = null): Long = withContext(Dispatchers.IO) {
        val targetHost: String
        val targetPort: Int
        if (server.useTunnel) {
            if (tunnelPort != null && tunnelPort > 0) {
                targetHost = "127.0.0.1"
                targetPort = tunnelPort
            } else {
                targetHost = server.sshHost.ifBlank { "127.0.0.1" }
                targetPort = server.sshPort
            }
        } else {
            targetHost = server.host
            targetPort = server.port
        }

        val latency = NetworkUtils.testConnection(targetHost, targetPort, 2000)
        val isOnline = latency >= 0
        serverDao.updateServerPing(server.id, isOnline, latency)
        latency
    }
}
