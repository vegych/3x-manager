package com.example.data.backup

import org.json.JSONObject
import java.security.SecureRandom
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/**
 * Passphrase-based encryption for exported/WebDAV backups.
 *
 * AES-256-GCM with a PBKDF2-derived key. The passphrase is never stored inside the
 * backup; a lost passphrase means the backup cannot be restored.
 */
object BackupCrypto {
    private const val FORMAT = "3xui-backup-v3"
    private const val KDF = "PBKDF2WithHmacSHA1"
    private const val ITERATIONS = 120_000
    private const val KEY_BITS = 256
    private const val TAG_BITS = 128
    private const val SALT_BYTES = 16
    private const val IV_BYTES = 12
    private const val TRANSFORMATION = "AES/GCM/NoPadding"

    fun isEncryptedBackup(text: String): Boolean = try {
        JSONObject(text).optString("format") == FORMAT
    } catch (_: Exception) {
        false
    }

    fun encrypt(plainJson: String, passphrase: String): String {
        require(passphrase.isNotBlank()) { "Backup passphrase is empty" }
        val random = SecureRandom()
        val salt = ByteArray(SALT_BYTES).also { random.nextBytes(it) }
        val iv = ByteArray(IV_BYTES).also { random.nextBytes(it) }
        val key = deriveKey(passphrase, salt)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(
            Cipher.ENCRYPT_MODE,
            SecretKeySpec(key, "AES"),
            GCMParameterSpec(TAG_BITS, iv)
        )
        val cipherText = cipher.doFinal(plainJson.toByteArray(Charsets.UTF_8))
        return JSONObject()
            .put("format", FORMAT)
            .put("kdf", KDF)
            .put("iterations", ITERATIONS)
            .put("salt", b64(salt))
            .put("iv", b64(iv))
            .put("data", b64(cipherText))
            .toString()
    }

    fun decrypt(text: String, passphrase: String): Result<String> {
        return try {
            val root = JSONObject(text)
            if (root.optString("format") != FORMAT) {
                return Result.failure(Exception("Неизвестный формат резервной копии"))
            }
            val salt = Base64.getDecoder().decode(root.getString("salt"))
            val iv = Base64.getDecoder().decode(root.getString("iv"))
            val data = Base64.getDecoder().decode(root.getString("data"))
            val key = deriveKey(passphrase, salt)
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(
                Cipher.DECRYPT_MODE,
                SecretKeySpec(key, "AES"),
                GCMParameterSpec(TAG_BITS, iv)
            )
            Result.success(String(cipher.doFinal(data), Charsets.UTF_8))
        } catch (t: Throwable) {
            Result.failure(Exception("Не удалось расшифровать резервную копию. Проверьте пароль.", t))
        }
    }

    private fun deriveKey(passphrase: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(passphrase.toCharArray(), salt, ITERATIONS, KEY_BITS)
        return SecretKeyFactory.getInstance(KDF).generateSecret(spec).encoded
    }

    private fun b64(bytes: ByteArray): String = Base64.getEncoder().encodeToString(bytes)
}
