package com.example.service

import android.content.Context
import android.util.Base64
import java.security.MessageDigest

/**
 * Trust-on-first-use storage for SSH host keys.
 *
 * The fingerprint is bound to the server id plus the SSH host/port, so changing
 * the host or port starts a new TOFU check instead of silently trusting the old key.
 */
object SshKnownHosts {
    private const val PREFS = "ssh_known_hosts"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private fun prefKey(id: Long, host: String, port: Int): String =
        "$id|${host.trim().lowercase()}|$port"

    fun getFingerprint(context: Context, id: Long, host: String, port: Int): String? =
        prefs(context).getString(prefKey(id, host, port), null)

    fun saveFingerprint(context: Context, id: Long, host: String, port: Int, fingerprint: String) {
        if (id <= 0 || host.isBlank() || fingerprint.isBlank()) return
        prefs(context).edit().putString(prefKey(id, host, port), fingerprint).apply()
    }

    fun clear(context: Context, id: Long) {
        if (id <= 0) return
        val p = prefs(context)
        val keys = p.all.keys.filter { it.startsWith("$id|") }
        if (keys.isNotEmpty()) {
            p.edit().apply { keys.forEach { remove(it) } }.apply()
        }
    }

    fun hasFingerprint(context: Context, id: Long): Boolean =
        id > 0 && prefs(context).all.keys.any { it.startsWith("$id|") }

    fun fingerprintOf(hostKeyBlob: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(hostKeyBlob)
        return "SHA256:" + Base64.encodeToString(digest, Base64.NO_WRAP)
    }
}
