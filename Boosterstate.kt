package com.ambooster.model

enum class ConnectionState {
    IDLE,
    CONNECTING,
    CONNECTED
}

data class BoosterState(
    val pingMs: Long = 0L,
    val connectionState: ConnectionState = ConnectionState.IDLE,
    val serverName: String = "Auto"
)
