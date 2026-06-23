package com.example.practicaroner

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaroner.ui.theme.AppTheme

// informacion personal
data class UserProfile(
    val Nombre: String = "Roner Contreras",
    val Materia: String = "Desarrollo Movil",
    val Email: String = "contreras.con3@gmail.com",
    val Telefono: String = "+1 809-317-8610",
    val Proyectos: Int = 12,
    val Habilidades: List<String> = listOf("Kotlin", "Networking", "Html", "Base de datos", "Git")
)

// Pantalla principal
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    // Estado del Dark Mode
    var isDarkMode by remember { mutableStateOf(false) }

    // Envolvemos TODO en AppTheme para que el switch cambie el tema completo
    AppTheme(darkTheme = isDarkMode) {
        val perfil = UserProfile()

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Mi Perfil", fontWeight = FontWeight.Bold) },
                    actions = {
                        IconButton(onClick = { /* acción de editar */ }) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Editar perfil"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { /* cambiar foto */ },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        imageVector = Icons.Filled.CameraAlt,
                        contentDescription = "Cambiar foto",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        ) { paddingValues ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 20.dp)
            ) {
                // 1 ─ LOGO
                item {
                    AvatarSection(initials = "RC")
                }

                // 2 ─ Card: Nombre y Materia
                item {
                    CardInfoSection(
                        titulo1 = "Nombre", valor1 = perfil.Nombre,
                        titulo2 = "Carrera", valor2 = perfil.Materia
                    )
                }

                // 3 ─ Card: Email y Teléfono
                item {
                    CardInfoSection(
                        titulo1 = "Email", valor1 = perfil.Email,
                        titulo2 = "Teléfono", valor2 = perfil.Telefono
                    )
                }

                // 4 ─ Card: Estadísticas + Habilidades (chips)
                item {
                    CardHabilidades(
                        proyectos = perfil.Proyectos,
                        habilidades = perfil.Habilidades
                    )
                }

                // 5 ─ Switch Dark Mode
                item {
                    DarkModeSwitch(
                        isDark = isDarkMode,
                        onToggle = { isDarkMode = it }
                    )
                }
            }
        }
    }
}

// Avatar con animateColorAsState
@Composable
fun AvatarSection(initials: String) {
    var presionado by remember { mutableStateOf(false) }

    // Color animado
    val avatarColor by animateColorAsState(
        targetValue = if (presionado) Color(0xFF6200EE) else Color(0xFF1976D2),
        animationSpec = tween(durationMillis = 400),
        label = "avatarColor"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(avatarColor)
                .clickable { presionado = !presionado },  // toca para cambiar color
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = if (presionado) "¡Tócame de nuevo!" else "Toca el Logo",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.outline
        )
    }
}

// ─── Card genérica para 2 campos (nombre/carrera, email/teléfono) ─────────────
@Composable
fun CardInfoSection(
    titulo1: String, valor1: String,
    titulo2: String, valor2: String
) {
    // AnimatedVisibility: la card aparece con animación
    var visible by remember { mutableStateOf(false) }

    // Se hace visible en el primer frame (simula entrada)
    LaunchedEffect(Unit) { visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(500)) + slideInVertically(
            initialOffsetY = { it / 3 },
            animationSpec = tween(500)
        )
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Campo 1
                Text(
                    text = titulo1,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = valor1,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                // Campo 2
                Text(
                    text = titulo2,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = valor2,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

// ─── Card de habilidades con estadísticas y Chips ────────────────────────────
@Composable
fun CardHabilidades(
    proyectos: Int,
    habilidades: List<String>
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(700)) + slideInVertically(
            initialOffsetY = { it / 3 },
            animationSpec = tween(700)
        )
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Habilidades",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Estadísticas en fila
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    EstadisticaItem(valor = proyectos.toString(), etiqueta = "Proyectos")

                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                // Chips de habilidades
                Text(
                    "Tecnologías",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Wrap manual de chips (FlowRow requiere librería extra, usamos filas)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    habilidades.take(3).forEach { habilidad ->
                        AssistChip(
                            onClick = {},
                            label = { Text(habilidad, fontSize = 12.sp) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    habilidades.drop(3).forEach { habilidad ->
                        AssistChip(
                            onClick = {},
                            label = { Text(habilidad, fontSize = 12.sp) }
                        )
                    }
                }
            }
        }
    }
}

// ─── Ítem de estadística (número grande + etiqueta) ──────────────────────────
@Composable
fun EstadisticaItem(valor: String, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = valor,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline
        )
    }
}

// switch Modo Oscuro
@Composable
fun DarkModeSwitch(isDark: Boolean, onToggle: (Boolean) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isDark) "Modo oscuro" else "Modo claro",
                style = MaterialTheme.typography.bodyLarge
            )
            Switch(
                checked = isDark,
                onCheckedChange = onToggle
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen()
}
