package com.aero.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AeroDemoScreen() }
    }
}

@Composable
fun AeroDemoScreen() {
    var espEnabled by remember { mutableStateOf(true) }
    var labelsEnabled by remember { mutableStateOf(true) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF080D18)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text("AERO  /  ESP PREVIEW", color = Color(0xFF7DD3FC), fontSize = 23.sp)
                Spacer(Modifier.height(6.dp))
                Text("АВТОНОМНЫЙ ТЕСТ ОТРИСОВКИ", color = Color(0xFF94A3B8), fontSize = 11.sp)
                Spacer(Modifier.height(18.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .background(Color(0xFF111C2E), RoundedCornerShape(18.dp))
                        .padding(10.dp)
                ) {
                    DemoArena(showBoxes = espEnabled, showLabels = labelsEnabled)
                    Text(
                        "SIMULATION  •  3 TEST OBJECTS",
                        modifier = Modifier.align(Alignment.TopStart).padding(8.dp),
                        color = Color(0xFF94A3B8),
                        fontSize = 9.sp
                    )
                    Text(
                        if (espEnabled) "PREVIEW: ON" else "PREVIEW: OFF",
                        modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp),
                        color = if (espEnabled) Color(0xFF4ADE80) else Color(0xFF94A3B8),
                        fontSize = 10.sp
                    )
                }

                Spacer(Modifier.height(16.dp))
                ToggleRow("ESP boxes", espEnabled) { espEnabled = it }
                Spacer(Modifier.height(8.dp))
                ToggleRow("Object labels", labelsEnabled) { labelsEnabled = it }
                Spacer(Modifier.height(14.dp))
                Text(
                    "На экране только искусственные объекты. Приложение не читает память, " +
                        "не взаимодействует со Standoff 2 и не показывает настоящих игроков.",
                    color = Color(0xFFCBD5E1),
                    fontSize = 12.sp,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

@Composable
private fun DemoArena(showBoxes: Boolean, showLabels: Boolean) {
    val transition = rememberInfiniteTransition(label = "demo-targets")
    val motion by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "target-motion"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        // Simple arena grid
        val gridColor = Color(0xFF26364D)
        val step = 34.dp.toPx()
        var x = 0f
        while (x < size.width) {
            drawLine(gridColor, androidx.compose.ui.geometry.Offset(x, 0f),
                androidx.compose.ui.geometry.Offset(x, size.height), strokeWidth = 1f)
            x += step
        }
        var y = 0f
        while (y < size.height) {
            drawLine(gridColor, androidx.compose.ui.geometry.Offset(0f, y),
                androidx.compose.ui.geometry.Offset(size.width, y), strokeWidth = 1f)
            y += step
        }

        if (showBoxes) {
            val positions = listOf(
                Triple(0.20f + motion * 0.08f, 0.35f, 0.16f),
                Triple(0.56f - motion * 0.10f, 0.48f, 0.18f),
                Triple(0.77f - motion * 0.04f, 0.24f, 0.13f)
            )
            positions.forEachIndexed { index, item ->
                val w = size.width * item.third
                val h = size.height * (0.25f + index * 0.035f)
                val left = size.width * item.first
                val top = size.height * item.second
                drawRoundRect(
                    color = Color(0xFF4ADE80),
                    topLeft = androidx.compose.ui.geometry.Offset(left, top),
                    size = androidx.compose.ui.geometry.Size(w, h),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(7.dp.toPx()),
                    style = Stroke(width = 2.dp.toPx())
                )
                drawCircle(
                    color = Color(0xFF4ADE80),
                    radius = 3.dp.toPx(),
                    center = androidx.compose.ui.geometry.Offset(left + w / 2f, top - 7.dp.toPx())
                )
                if (showLabels) {
                    // Small marker bars act as visual labels without using real game data.
                    drawLine(
                        color = Color(0xFF7DD3FC),
                        start = androidx.compose.ui.geometry.Offset(left, top - 13.dp.toPx()),
                        end = androidx.compose.ui.geometry.Offset(left + w * 0.72f, top - 13.dp.toPx()),
                        strokeWidth = 3.dp.toPx()
                    )
                }
            }
        } else {
            drawCircle(
                color = Color(0xFF64748B),
                radius = 5.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(size.width / 2f, size.height / 2f)
            )
        }
    }
}

@Composable
private fun ToggleRow(title: String, enabled: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF172338), RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = Color.White, fontSize = 14.sp)
        Switch(checked = enabled, onCheckedChange = onChange)
    }
}
