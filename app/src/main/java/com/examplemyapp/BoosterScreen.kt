package com.example.myapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BoosterScreen(viewModel: BoosterManager = BoosterManager(rememberCoroutineScope())) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Server: ${state.serverName}")
        Text("Ping: ${state.ping} ms")
        Button(onClick = { viewModel.toggleBoost() }) {
            Text(
                when (state.connectionState) {
                    ConnectionState.IDLE -> "Start Boost"
                    ConnectionState.CONNECTING -> "Boosting..."
                    ConnectionState.CONNECTED -> "Stop Boost"
                }
            )
        }
    }
}
