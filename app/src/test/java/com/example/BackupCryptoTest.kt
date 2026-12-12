package com.example

import com.example.data.backup.BackupCrypto
import com.example.data.backup.BackupManager
import com.example.data.db.ServerEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BackupCryptoTest {

    @Test
    fun `encrypted backup round trips`() {
        val source = """{"version":2,"servers":[]}"""
        val encrypted = BackupCrypto.encrypt(source, "correct horse battery staple")

        assertTrue(BackupCrypto.isEncryptedBackup(encrypted))
        assertFalse(BackupCrypto.isEncryptedBackup(source))
        assertEquals(source, BackupCrypto.decrypt(encrypted, "correct horse battery staple").getOrThrow())
    }

    @Test
    fun `wrong passphrase does not decrypt`() {
        val encrypted = BackupCrypto.encrypt("""{"version":2}""", "right")
        assertTrue(BackupCrypto.decrypt(encrypted, "wrong").isFailure)
    }

    @Test
    fun `backup json keeps billing fields`() {
        val server = ServerEntity(
            name = "Test node",
            host = "203.0.113.10",
            billingType = "INTERVAL_DAYS",
            billingIntervalDays = 45,
            billingLastPaidDate = 1_700_000_000_000L,
            billingCostMonthly = 9.99
        )
        val json = BackupManager.createBackupJson(listOf(server), emptyList(), "NEVER")
        val parsed = BackupManager.parseBackupJson(json).getOrThrow()
        val restored = parsed.first.single()

        assertEquals("Test node", restored.name)
        assertEquals("INTERVAL_DAYS", restored.billingType)
        assertEquals(45, restored.billingIntervalDays)
        assertEquals(9.99, restored.billingCostMonthly, 0.001)
        assertEquals("NEVER", parsed.second["tunnel_close_policy"])
    }
}
