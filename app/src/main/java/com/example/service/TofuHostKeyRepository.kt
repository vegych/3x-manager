package com.example.service

import com.jcraft.jsch.HostKey
import com.jcraft.jsch.HostKeyRepository
import com.jcraft.jsch.UserInfo

/**
 * Accepts an unknown host key once (TOFU), then requires the exact same key.
 *
 * A changed key makes [check] return [HostKeyRepository.CHANGED], so JSch aborts
 * the handshake instead of sending credentials to a potentially spoofed server.
 */
class TofuHostKeyRepository(
    private val expectedFingerprint: String?
) : HostKeyRepository {

    var acceptedFingerprint: String? = null
        private set

    override fun check(host: String?, key: ByteArray?): Int {
        if (key == null) return HostKeyRepository.NOT_INCLUDED
        val fingerprint = SshKnownHosts.fingerprintOf(key)
        acceptedFingerprint = fingerprint
        if (expectedFingerprint.isNullOrBlank()) return HostKeyRepository.OK
        return if (fingerprint == expectedFingerprint) HostKeyRepository.OK
        else HostKeyRepository.CHANGED
    }

    override fun add(hostkey: HostKey?, ui: UserInfo?) = Unit
    override fun remove(host: String?, type: String?) = Unit
    override fun remove(host: String?, type: String?, key: ByteArray?) = Unit
    override fun getKnownHostsRepositoryID(): String = "3x-manager-tofu"
    override fun getHostKey(): Array<HostKey> = emptyArray()
    override fun getHostKey(host: String?, type: String?): Array<HostKey> = emptyArray()
}
