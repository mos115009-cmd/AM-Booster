package com.example.myapp

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.delay
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BoosterManager(private val scope: CoroutineScope) {

    private val _uiState = MutableStateFlow(BoosterState())
    val uiState: StateFlow<BoosterState> = _uiState.asStateFlow()

    fun toggleBoost() {
        if (_uiState.value.connectionState == ConnectionState.CONNECTED) {
            stopBoost()
        } else {
            startBoost()
        }
    }

    private fun startBoost() {
        scope.launch(Dispatchers.Default) {
            _uiState.value = _uiState.value.copy(
                connectionState = ConnectionState.CONNECTING,
                serverName = "Konami US-East"
            )
            delay(1500)
            _uiState.value = _uiState.value.copy(
                connectionState = ConnectionState.CONNECTED,
                ping = 18,
                packetLoss = 0.0f
            )
        }
    }

    private fun stopBoost() {
        _uiState.value = BoosterState()
    }

    fun toggleBeastMode() {
        val newState = !_uiState.value.isBeastMode
        _uiState.value = _uiState.value.copy(isBeastMode = newState)
    }
}
