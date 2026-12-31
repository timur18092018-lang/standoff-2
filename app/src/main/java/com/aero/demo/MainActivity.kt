package com.aero.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    var espPreview by remember { mutableStateOf(false) }
    var autoFirePreview by remember { mutableStateOf(false) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF0B1020)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text("AERO PANEL", color = Color(0xFF7DD3FC), fontSize = 28.sp)
                Text(
                    "Android UI demo",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(24.dp))
                DemoToggle("ESP preview", espPreview) { espPreview = it }
                Spacer(Modifier.height(12.dp))
                DemoToggle("Auto Fire preview", autoFirePreview) { autoFirePreview = it }
                Spacer(Modifier.height(24.dp))
                Text(
                    "Демо-переключатели меняют только состояние интерфейса. " +
                        "Приложение не подключается к Standoff 2 и не влияет на игровой процесс.",
                    color = Color(0xFFCBD5E1),
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun DemoToggle(
    title: String,
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF172033), RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = Color.White, fontSize = 16.sp)
        Switch(checked = enabled, onCheckedChange = onEnabledChange)
    }
}
