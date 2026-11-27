package com.rosmusic.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val RosBlack = Color(0xFF000000)
private val RosSurface = Color(0xFF171717)
private val RosAccent = Color(0xFFDAA8FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RosMusicApp() }
    }
}

@Composable
private fun RosMusicApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var transition by remember { mutableStateOf("AutoMix") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = RosBlack,
            surface = RosSurface,
            primary = RosAccent,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = RosBlack,
            bottomBar = {
                NavigationBar(containerColor = RosBlack, contentColor = Color.White) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                        label = { Text("Inicio") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                        label = { Text("Buscar") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Default.Album, contentDescription = "Biblioteca") },
                        label = { Text("Biblioteca") }
                    )
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(RosBlack)
                    .padding(padding)
                    .padding(horizontal = 22.dp, vertical = 24.dp)
            ) {
                Text("RosMusic", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(
                    when (selectedTab) {
                        1 -> "Busca la música que te mueve"
                        2 -> "Tu música, en un solo lugar"
                        else -> "Hecho para escuchar sin interrupciones"
                    },
                    color = Color.LightGray,
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(28.dp))
                Text("TU EXPERIENCIA", color = RosAccent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = RosSurface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("Modo de transición", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        Text("Elige cómo quieres que una canción dé paso a otra.", color = Color.LightGray, fontSize = 13.sp)
                        Spacer(Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("AutoMix", "Crossfade", "Normal").forEach { mode ->
                                FilterChip(
                                    selected = transition == mode,
                                    onClick = { transition = mode },
                                    label = { Text(mode) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = RosAccent,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = RosSurface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("Reproductor", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))
                        Text("Tu música aparecerá aquí cuando conectemos el catálogo.", color = Color.LightGray, fontSize = 13.sp)
                        Spacer(Modifier.height(18.dp))
                        Box(
                            modifier = Modifier.fillMaxWidth().height(110.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("♪", color = RosAccent, fontSize = 54.sp)
                        }
                        Text("Aún no hay canciones", color = Color.White, fontWeight = FontWeight.Medium)
                        Text("Estamos preparando el motor de reproducción.", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
