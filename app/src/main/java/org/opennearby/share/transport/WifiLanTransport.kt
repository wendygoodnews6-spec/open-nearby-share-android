package org.opennearby.share.transport

import java.io.InputStream
import java.io.OutputStream
import java.net.ServerSocket
import java.net.Socket
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SocketConnection(
    private val socket: Socket
) : Connection {
    override val input: InputStream =
        socket.getInputStream()
    override val output: OutputStream =
        socket.getOutputStream()

    override fun close() = socket.close()
}

class WifiLanTransport : Transport {
    override val name = "wifi-lan"
    private var server: ServerSocket? = null

    val port: Int
        get() = server?.localPort ?: 0

    override suspend fun connect(
        peer: Peer
    ): Connection = withContext(Dispatchers.IO) {
        SocketConnection(Socket(peer.address, peer.port))
    }

    override suspend fun listen(
        onConnection: (Connection) -> Unit
    ) = withContext(Dispatchers.IO) {
        server = ServerSocket(0)
        while (true) {
            val socket = server!!.accept()
            onConnection(SocketConnection(socket))
        }
    }

    override fun close() {
        server?.close()
        server = null
    }
}
