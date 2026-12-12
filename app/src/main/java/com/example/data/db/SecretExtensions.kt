package com.example.data.db

import com.example.util.SecretCipher

fun ServerEntity.withEncryptedSecrets(): ServerEntity = copy(
    password = SecretCipher.encrypt(password),
    apiKey = SecretCipher.encrypt(apiKey),
    sshPassword = SecretCipher.encrypt(sshPassword),
    sshKey = SecretCipher.encrypt(sshKey),
    sshKeyPassphrase = SecretCipher.encrypt(sshKeyPassphrase),
    billingApiKey = SecretCipher.encrypt(billingApiKey)
)

fun ServerEntity.withDecryptedSecrets(): ServerEntity = copy(
    password = SecretCipher.decrypt(password),
    apiKey = SecretCipher.decrypt(apiKey),
    sshPassword = SecretCipher.decrypt(sshPassword),
    sshKey = SecretCipher.decrypt(sshKey),
    sshKeyPassphrase = SecretCipher.decrypt(sshKeyPassphrase),
    billingApiKey = SecretCipher.decrypt(billingApiKey)
)

fun TunnelConfigEntity.withEncryptedSecrets(): TunnelConfigEntity = copy(
    sshPassword = SecretCipher.encrypt(sshPassword),
    sshKey = SecretCipher.encrypt(sshKey),
    sshKeyPassphrase = SecretCipher.encrypt(sshKeyPassphrase)
)

fun TunnelConfigEntity.withDecryptedSecrets(): TunnelConfigEntity = copy(
    sshPassword = SecretCipher.decrypt(sshPassword),
    sshKey = SecretCipher.decrypt(sshKey),
    sshKeyPassphrase = SecretCipher.decrypt(sshKeyPassphrase)
)
