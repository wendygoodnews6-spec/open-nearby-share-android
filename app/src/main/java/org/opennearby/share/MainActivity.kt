package org.opennearby.share

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import org.opennearby.share.discovery.MdnsAdvertiser
import java.net.ServerSocket
import kotlin.concurrent.thread

class MainActivity : Activity() {

    private var advertiser: MdnsAdvertiser? = null
    private var server: ServerSocket? = null
    private var receiving = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val status = TextView(this).apply {
            text = "Not receiving"
            textSize = 18f
        }

        val button = Button(this).apply {
            text = "Start receiving"
            setOnClickListener {
                if (receiving) {
                    stopReceiving()
                    text = "Start receiving"
                    status.text = "Not receiving"
                } else {
                    startReceiving(status)
                    text = "Stop receiving"
                }
                receiving = !receiving
            }
        }

        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
            addView(status)
            addView(button)
        })
    }

    private fun startReceiving(status: TextView) {
        thread {
            try {
                val socket = ServerSocket(0)
                server = socket
                val name = Build.MODEL ?: "Android"
                advertiser = MdnsAdvertiser(this)
                advertiser?.start(name, socket.localPort)

                runOnUiThread {
                    status.text =
                        "Receiving as $name\n" +
                        "Port ${socket.localPort}"
                }

                while (!socket.isClosed) {
                    val client = socket.accept()
                    runOnUiThread {
                        status.text =
                            "Connection from " +
                            client.inetAddress.hostAddress
                    }
                    // TODO: ReceiverSession handshake
                    client.close()
                }
            } catch (e: Exception) {
                runOnUiThread {
                    status.text = "Error: ${e.message}"
                }
            }
        }
    }

    private fun stopReceiving() {
        advertiser?.stop()
        advertiser = null
        server?.close()
        server = null
    }

    override fun onDestroy() {
        stopReceiving()
        super.onDestroy()
    }
}
