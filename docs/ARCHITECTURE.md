# Architecture

Discovery: BLE advertisements + mDNS
Negotiation: Nearby Connections offline frames, UKEY2 key exchange
Encryption: AES-256-CBC + HMAC-SHA256
Sharing: introduction, accept/reject, PIN, payload transfer

Transports:
1. Wi-Fi LAN
2. Wi-Fi Direct / hotspot
3. Bluetooth fallback
