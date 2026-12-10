package com.example.universaltvremote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.universaltvremote.ui.theme.UniversalTvRemoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UniversalTvRemoteTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF1A0A2E)) {
                    UniversalRemoteScreen()
                }
            }
        }
    }
}

@Composable
fun UniversalRemoteScreen() {
    var selectedRemote by remember { mutableStateOf("Xumo") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top toggle bar centered
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChip(
                selected = selectedRemote == "Xumo",
                onClick = { selectedRemote = "Xumo" },
                label = { Text("Xumo") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFE91E63)
                )
            )
            Spacer(modifier = Modifier.width(16.dp))
            FilterChip(
                selected = selectedRemote == "Fire TV",
                onClick = { selectedRemote = "Fire TV" },
                label = { Text("Fire TV") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFFF6B00)
                )
            )
        }

        Text(
            text = if (selectedRemote == "Xumo") "Main bedroom" else "Johnny's Fire TV",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Power and Volume - cloned from Xumo config for both
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { /* TODO: send power command */ },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935)),
                modifier = Modifier.size(80.dp)
            ) {
                Text("⏻", fontSize = 28.sp, color = Color.White)
            }
            Button(
                onClick = { /* TODO: volume */ },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A148C)),
                modifier = Modifier.size(80.dp)
            ) {
                Text("🔊", fontSize = 24.sp)
            }
            Button(
                onClick = { /* TODO: settings */ },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A148C)),
                modifier = Modifier.size(80.dp)
            ) {
                Text("⚙", fontSize = 24.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* TODO: play/pause */ },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D1B4E))
        ) {
            Text("▶❚❚", fontSize = 24.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(40.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { /* up */ }, shape = RoundedCornerShape(16.dp), modifier = Modifier.size(100.dp, 50.dp)) { Text("▲") }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(onClick = { /* left */ }, shape = RoundedCornerShape(16.dp), modifier = Modifier.size(50.dp, 100.dp)) { Text("◀") }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = { /* select */ },
                    shape = CircleShape,
                    modifier = Modifier.size(80.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3D1F5C))
                ) { Text("●", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = { /* right */ }, shape = RoundedCornerShape(16.dp), modifier = Modifier.size(50.dp, 100.dp)) { Text("▶") }
            }
            Button(onClick = { /* down */ }, shape = RoundedCornerShape(16.dp), modifier = Modifier.size(100.dp, 50.dp)) { Text("▼") }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { /* back */ }, shape = CircleShape, modifier = Modifier.size(64.dp)) { Text("↩") }
            Button(onClick = { /* home */ }, shape = CircleShape, modifier = Modifier.size(64.dp)) { Text("⌂") }
            Button(onClick = { /* add */ }, shape = CircleShape, modifier = Modifier.size(64.dp)) { Text("+") }
        }
    }
}
