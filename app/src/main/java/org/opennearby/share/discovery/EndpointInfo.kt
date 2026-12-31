package org.opennearby.share.discovery

import java.io.ByteArrayOutputStream
import java.security.SecureRandom

object EndpointInfo {

    // Device types: 1=phone, 2=tablet, 3=laptop
    fun encode(
        name: String,
        deviceType: Int = 1
    ): ByteArray {
        val nameBytes = name.toByteArray(Charsets.UTF_8)
        val out = ByteArrayOutputStream()

        // Version 1, hidden=0, device type
        val first = (1 shl 5) or (deviceType shl 1)
        out.write(first)

        // 16 random bytes: salt / encrypted metadata
        val random = ByteArray(16)
        SecureRandom().nextBytes(random)
        out.write(random)

        out.write(nameBytes.size)
        out.write(nameBytes)
        return out.toByteArray()
    }

    fun decodeName(bytes: ByteArray): String {
        if (bytes.size < 18) return "Unknown"
        val len = bytes[17].toInt() and 0xFF
        val end = minOf(18 + len, bytes.size)
        return String(bytes, 18, end - 18, Charsets.UTF_8)
    }
}
