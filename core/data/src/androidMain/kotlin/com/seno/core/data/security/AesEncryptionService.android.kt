package com.seno.core.data.security

import com.seno.core.data.security.KeyManager.TRANSFORMATION
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

actual class AesEncryptionService(
    private val secretKey: SecretKey
): EncryptionService {

    private val transformation = TRANSFORMATION
    private val cipher = Cipher.getInstance(transformation)
    private val tLen = 128

    override fun encrypt(bytes: ByteArray): ByteArray {
        cipher.init(Cipher.ENCRYPT_MODE, secretKey)
        val iv = cipher.iv

        val encrypted = cipher.doFinal(bytes)
        return iv + encrypted
    }

    /**
     * blockSize - 4 cause no padding in the cipher for GCM block mode
     **/
    override fun decrypt(bytes: ByteArray): ByteArray {
        val cipher = Cipher.getInstance(transformation)
        val iv = bytes.copyOfRange(0, (cipher.blockSize - 4))
        val data = bytes.copyOfRange((cipher.blockSize - 4), bytes.size)

        cipher.init(Cipher.DECRYPT_MODE, secretKey, GCMParameterSpec(tLen, iv))
        return cipher.doFinal(data)
    }
}