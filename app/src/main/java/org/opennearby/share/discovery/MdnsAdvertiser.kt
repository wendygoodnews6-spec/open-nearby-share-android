package org.opennearby.share.discovery

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.util.Base64

class MdnsAdvertiser(context: Context) {

    private val nsd = context.getSystemService(
        Context.NSD_SERVICE
    ) as NsdManager

    private var listener:
        NsdManager.RegistrationListener? = null

    fun start(deviceName: String, port: Int) {
        val endpoint = EndpointInfo.encode(deviceName)

        val info = NsdServiceInfo().apply {
            serviceType = "_FC9F5ED42C8A._tcp"
            serviceName = Base64.encodeToString(
                endpoint,
                Base64.URL_SAFE or Base64.NO_WRAP
            )
            setPort(port)
            setAttribute(
                "n",
                Base64.encodeToString(
                    endpoint,
                    Base64.URL_SAFE or Base64.NO_WRAP
                )
            )
        }

        listener = object :
            NsdManager.RegistrationListener {
            override fun onServiceRegistered(
                info: NsdServiceInfo
            ) {}
            override fun onRegistrationFailed(
                info: NsdServiceInfo, error: Int
            ) {}
            override fun onServiceUnregistered(
                info: NsdServiceInfo
            ) {}
            override fun onUnregistrationFailed(
                info: NsdServiceInfo, error: Int
            ) {}
        }

        nsd.registerService(
            info,
            NsdManager.PROTOCOL_DNS_SD,
            listener
        )
    }

    fun stop() {
        listener?.let { nsd.unregisterService(it) }
        listener = null
    }
}
