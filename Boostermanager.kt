package com.ambooster.manager

import com.ambooster.network.KonamiServer
import com.ambooster.network.KonamiServers
import com.ambooster.network.PingResult

enum class BoosterConnectionState {
    IDLE,
    CONNECTING,
    ACTIVE,
    DISCONNECTING,
    ERROR
}

enum class RoutingMode {
    P2P,
    SERVER
}

data class PingLogEntry(
    val serverName: String,
    val latencyMs: Long?,
    val packetLossPercent: Double,
    val isReachable: Boolean,
    val timestampMs: Long = System.currentTimeMillis()
)

data class BoosterManagerState(
    val connectionState: BoosterConnectionState = BoosterConnectionState.IDLE,
    val selectedServer: KonamiServer? = KonamiServers.getRecommendedForEgypt().firstOrNull(),
    val currentPingMs: Long? = null,
    val packetLossPercent: Double = 0.0,
    val deviceTempCelsius: Float? = null,
    val connectionDurationSeconds: Long = 0L,
    val isBeastModeEnabled: Boolean = false,
    val isConnectionLockEnabled: Boolean = false,
    val routingMode: RoutingMode = RoutingMode.SERVER,
    val lastPingResults: List<PingResult> = emptyList(),
    val pingLog: List<PingLogEntry> = emptyList(),
    val errorMessage: String? = null
)

class BoosterManager {
    // Current telemetry and connection states
    // Keep references to active servers
    // Handle connection logic

    fun toggleBeastMode() {
        // Clears cache when activated
    }
}
