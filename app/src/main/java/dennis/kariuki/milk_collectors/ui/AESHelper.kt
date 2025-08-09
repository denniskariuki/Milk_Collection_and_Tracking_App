package dennis.kariuki.milk_collectors.ui

import android.util.Base64
import java.net.URLDecoder
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

object AESHelper {
    // <-- SET THIS to the exact base64 string printed by your Flask app (no prefix, no whitespace)
    // Example: "gpzxOUW7QjW16InF5ZFeAkAxCwHA2BQvpQX04+2FoRQ="
    private const val KEY_BASE64 = "eu3zznw9vWfcLRUpb784vJtPnys0Xg3iPJdwS+9kl8w="

    private val keyBytes: ByteArray by lazy {
        val kb = Base64.decode(KEY_BASE64, Base64.DEFAULT)
        require(kb.size == 32) { "AES key must be 32 bytes (256-bit). Actual size: ${kb.size}" }
        kb
    }

    /** Normalize scanned token (handles URL-encoding and stray whitespace). */
    fun safeNormalizeToken(scanned: String): String {
        var token = scanned.trim()

        // If token was URL-encoded, decode once
        try {
            token = URLDecoder.decode(token, "UTF-8")
        } catch (_: Exception) { /* ignore */ }

        // Remove accidental prefixes (common when copying)
        listOf("token=", "token:", "AES_KEY_BASE64:", "AES_KEY:").forEach { p ->
            if (token.startsWith(p, ignoreCase = true)) token = token.substring(p.length)
        }

        return token.trim()
    }

    /**
     * Decrypts token produced by Flask (Base64(iv + ciphertext)). Returns plaintext JSON/string.
     */
    fun decryptToken(tokenBase64: String): String {
        val raw = Base64.decode(tokenBase64, Base64.DEFAULT)
        require(raw.size > 16) { "Token too short" }

        val iv = raw.copyOfRange(0, 16)
        val ct = raw.copyOfRange(16, raw.size)

        val secretKey = SecretKeySpec(keyBytes, "AES")
        val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
        cipher.init(Cipher.DECRYPT_MODE, secretKey, IvParameterSpec(iv))
        val plain = cipher.doFinal(ct)
        return String(plain, Charsets.UTF_8)
    }
}
