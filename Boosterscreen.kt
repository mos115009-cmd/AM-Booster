package com.ambooster.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ambooster.manager.BoosterConnectionState
import com.ambooster.manager.BoosterManagerState
import com.ambooster.manager.RoutingMode

@Composable
fun BoosterScreen(
    state: BoosterManagerState,
    onStartBoost: () -> Unit,
    onStopBoost: () -> Unit,
    onBeastModeToggle: () -> Unit,
    onRoutingModeToggle: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D0D))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp)

        // Logo Text
        Text(
            text = "AM BOOSTER",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFF2400)
        )

        Spacer(modifier = Modifier.height(24.dp)

        // Circular Ping Meter
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(Color(0xFF161616),
                shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val progress =—
