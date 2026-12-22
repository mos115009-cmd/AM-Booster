package com.example.myapp

enum class ConnectionState { IDLE, CONNECTING, CONNECTED

}

data class BoosterState(

val connectionState: ConnectionState =

ConnectionState.IDLE,

val ping: Int = 0,

val serverName: String = "Not Connected",

val packetLoss: Float = Of,

val deviceTemp: Float = 36.5f,

val isBeastMode: Boolean = false

)
