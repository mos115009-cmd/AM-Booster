
package com.example.myapp

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import kotlinx.coroutines.delay

private val Dark = Color(0xFF080808)
private val Panel = Color(0xFF171313)
private val Red = Color(0xFFFF2535)
private val Green = Color(0xFF22D66B)
private val Yellow = Color(0xFFFFC342)

@Composable
fun BoosterScreen() {
    val context = LocalContext.current
    val controller = remember { GameModeController(context) }

    var running by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(0) }
    var level by remember { mutableFloatStateOf(25f) }
    var dndEnabled by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("READY") }

    val modeName = when {
        level < 35f -> "GAME MODE"
        level < 70f -> "PERFORMANCE MODE"
        else -> "BEAST MODE"
    }

    val modeColor = when {
        level < 35f -> Green
        level < 70f -> Yellow
        else -> Red
    }

    LaunchedEffect(running) {
        while (running) {
            delay(1000)
            seconds++
        }
    }

    val wheelRotation by rememberInfiniteTransition(
        label = "wheel"
    ).animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(450, easing = LinearEasing)
        ),
        label = "wheelRotation"
    )

    val wheelPosition by animateFloatAsState(
        targetValue = if (running) 1f else 0f,
        animationSpec = tween(900),
        label = "wheelPosition"
    )

    val time = String.format(
        "%02d:%02d:%02d",
        seconds / 3600,
        (seconds % 3600) / 60,
        seconds % 60
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Dark)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "AM-BOOSTER",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Black
            )
            Text(
                "GAMING MODE",
                color = Red,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(22.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(15.dp)
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .fillMaxWidth(0.48f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    time,
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "SESSION TIME",
                    color = Color.LightGray,
                    fontSize = 10.sp
                )

                Spacer(Modifier.height(12.dp))

                if (running) {
                    Button(
                        onClick = {
                            running = false
                            seconds = 0
                            status = "STOPPED"
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Red
                        )
                    ) {
                        Text("STOP")
                    }
                } else {
                    Button(
                        onClick = {
                            running = true
                            seconds = 0
                            status = "SESSION ACTIVE"
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Red
                        )
                    ) {
                        Text("START")
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth(0.48f)
                    .align(Alignment.CenterEnd)
                    .offset(x = (wheelPosition * 0).dp),
                contentAlignment = Alignment.Center
            ) {
                if (running) {
                    Text("🔥 🔥", fontSize = 24.sp)
                }

                Text(
                    "◉",
                    fontSize = 83.sp,
                    color = Color(0xFF888888),
                    modifier = Modifier.graphicsLayer {
                        rotationZ = if (running) wheelRotation else 0f
                    }
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // GAME MODE LEVEL
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Panel)
                .padding(16.dp)
        ) {
            Text(
                "GAME MODE LEVEL",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(10.dp))

            Text(
                modeName,
                color = modeColor,
                fontSize = 23.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "${level.toInt()}% PERFORMANCE PROFILE",
                color = Color.LightGray,
                fontSize = 11.sp
            )

            Slider(
                value = level,
                onValueChange = { level = it },
                valueRange = 0f..100f,
                steps = 19,
                colors = SliderDefaults.colors(
                    thumbColor = modeColor,
                    activeTrackColor = modeColor,
                    inactiveTrackColor = Color.DarkGray
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("GAME MODE", color = Green, fontSize = 10.sp)
                Text("PERFORMANCE", color = Yellow, fontSize = 10.sp)
                Text("BEAST MODE", color = Red, fontSize = 10.sp)
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    if (level >= 35f) {
                        if (controller.hasDoNotDisturbPermission()) {
                            dndEnabled = controller.setDoNotDisturb(true)
                            status = if (dndEnabled) {
                                "DO NOT DISTURB ENABLED"
                            } else {
                                "DND COULD NOT BE ENABLED"
                            }
                        } else {
                            status = "ALLOW DND ACCESS IN SETTINGS"
                            controller.openDoNotDisturbSettings()
                        }
                    } else {
                        status = "GAME MODE PROFILE SELECTED"
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Red
                )
            ) {
                Text(
                    "APPLY MODE",
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                status,
                color = modeColor,
                fontSize = 11.sp
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            "PARAMETERS",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ParameterCard(
                "GAME PING",
                "-- ms",
                Green,
                Modifier.weight(1f)
            )
            ParameterCard(
                "PACKET LOSS",
                "-- %",
                Red,
                Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ParameterCard(
                "PHONE TEMP",
                "-- °C",
                Yellow,
                Modifier.weight(1f)
            )
            ParameterCard(
                "SERVER",
                "Not connected",
                Color.White,
                Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            "OPTIONS",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(Modifier.height(8.dp))

        OptionRow(
            "CONNECTION LOCK",
            false
        ) {
            status = "CONNECTION LOCK NOT IMPLEMENTED YET"
        }

        Spacer(Modifier.weight(1f))

        Text(
            "MAXIMUM AVAILABLE DEVICE OPTIMIZATION",
            color = Red,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ParameterCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .height(90.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(Panel)
            .padding(12.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, color = Color.Gray, fontSize = 10.sp)
        Spacer(Modifier.height(7.dp))
        Text(
            value,
            color = color,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun OptionRow(
    title: String,
    checked: Boolean,
    onChecked: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Panel)
            .padding(13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            title,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Switch(
            checked = checked,
            onCheckedChange = onChecked,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Red
            )
        )
    }
}
