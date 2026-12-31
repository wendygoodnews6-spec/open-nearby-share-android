package org.opennearby.share.protocol

import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.InputStream
import java.io.OutputStream

// Nearby Share TCP framing:
// every message is prefixed with a 4-byte
// big-endian length.
class FrameIO(input: InputStream, output: OutputStream) {
    private val inp = DataInputStream(input)
    private val out = DataOutputStream(output)

    fun readFrame(): ByteArray? {
        val len = try {
            inp.readInt()
        } catch (e: Exception) {
            return null
        }
        require(len in 0..8_388_608)
        return ByteArray(len).also { inp.readFully(it) }
    }

    @Synchronized
    fun writeFrame(bytes: ByteArray) {
        out.writeInt(bytes.size)
        out.write(bytes)
        out.flush()
    }
}
