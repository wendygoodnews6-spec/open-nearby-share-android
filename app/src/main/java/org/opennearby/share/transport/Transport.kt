package org.opennearby.share.transport

import java.io.InputStream
import java.io.OutputStream

data class Peer(
    val id: String,
    val name: String,
    val address: String,
    val port: Int = 0
)

interface Connection {
    val input: InputStream
    val output: OutputStream
    fun close()
}

interface Transport {
    val name: String
    suspend fun connect(peer: Peer): Connection
    suspend fun listen(
        onConnection: (Connection) -> Unit
    )
    fun close()
}
