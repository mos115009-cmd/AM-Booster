
package com.example.myapp

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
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
    var running by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(0) }

    LaunchedEffect(running) {
        while (running) {
            delay(1000)
            seconds++
        }
    }

    val wheelPosition by animateFloatAsState(
        targetValue = if (running) 1f else 0f,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "wheel"
    )

    val rotation = rememberInfiniteTransition(label = "rotation")
    val wheelRotation by rotation.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            tween(450, easing = LinearEasing)
        ),
        label = "wheelRotation"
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

        Spacer(Modifier.height(25.dp))

        // MAIN BOOST SECTION
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(15.dp)
        ) {
            // Timer and Stop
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
                    "CONNECTION TIME",
                    color = Color.LightGray,
                    fontSize = 10.sp
                )

                Spacer(Modifier.height(15.dp))

                if (running) {
                    Button(
                        onClick = {
                            running = false
                            seconds = 0
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Red
                        )
                    ) {
                        Text("STOP", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Racing tire
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.48f)
                    .align(Alignment.CenterEnd)
                    .offset(x = (-wheelPosition * 0).dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (running) "🔥 🔥" else "",
                    fontSize = 24.sp
                )

                Text(
                    "◉",
                    fontSize = 83.sp,
                    color = Color(0xFF777777),
                    modifier = Modifier.graphicsLayer {
                        rotationZ = if (running) wheelRotation else 0f
                    }
                )

                if (!running) {
                    Button(
                        onClick = { running = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Red
                        )
                    ) {
                        Text("START", fontWeight = FontWeight.Black)
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            "PARAMETERS",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ParameterCard("GAME PING", "-- ms", Green, Modifier.weight(1f))
            ParameterCard("PACKET LOSS", "-- %", Red, Modifier.weight(1f))
        }

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ParameterCard("PHONE TEMP", "-- °C", Yellow, Modifier.weight(1f))
            ParameterCard("SERVER", "Frankfurt", Color.White, Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "OPTIONS",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(Modifier.height(10.dp))

        var beast by remember { mutableStateOf(false) }
        var lock by remember { mutableStateOf(false) }

        OptionRow("BEAST MODE", beast) { beast = it }
        OptionRow("CONNECTION LOCK", lock) { lock = it }

        OptionRow("CONNECTION LOG", false) {}

        Spacer(Modifier.weight(1f))

        Text(
            "MAXIMUM GAMING PERFORMANCE",
            color = Red,
            fontSize = 11.sp,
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
        Text(value, color = color, fontSize = 20.sp, fontWeight = FontWeight.Bold)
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
        Text(title, color = Color.White, fontWeight = FontWeight.Bold)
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
