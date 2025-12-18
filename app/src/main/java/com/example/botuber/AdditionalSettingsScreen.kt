package com.example.botuber

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Cores do Tema (Mesmas do restante do App)
private val DarkBackground = Color(0xFF0F172A)
private val CardBackground = Color(0xFF1E293B)
private val TextColor = Color.White
private val SecondaryTextColor = Color(0xFF94A3B8)
private val HighlightColor = Color(0xFF3B82F6) // Azul dos Switches e Sliders
private val DividerColor = Color(0xFF334155)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdditionalSettingsScreen(onNavigateBack: () -> Unit) {
    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text("Ajustes", color = TextColor, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = TextColor
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Seção Notificações
            SettingsGroup(title = "NOTIFICAÇÕES") {
                ToggleItem(
                    icon = Icons.Default.Notifications,
                    iconColor = Color(0xFF3B82F6), // Azul
                    title = "Notificar aceite",
                    subtitle = "Avisar ao pegar corrida",
                    initialState = true
                )
                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                ToggleItem(
                    icon = Icons.Default.Error,
                    iconColor = Color(0xFFEF4444), // Vermelho
                    title = "Alertas de erro",
                    initialState = true
                )
                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                ToggleItem(
                    icon = Icons.Default.Vibration,
                    iconColor = Color(0xFF3B82F6),
                    title = "Vibração",
                    initialState = false
                )
            }

            // Seção Sons
            SettingsGroup(title = "SONS") {
                NavigationItem(
                    icon = Icons.Default.MusicNote,
                    iconColor = Color(0xFF3B82F6),
                    title = "Som de Alerta",
                    valueText = "Radar (Padrão)"
                )
                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                VolumeSliderItem()
            }

            // Seção Aparência
            SettingsGroup(title = "APARÊNCIA") {
                ToggleItem(
                    icon = Icons.Default.DarkMode,
                    iconColor = Color(0xFFA855F7), // Roxo
                    title = "Preto Absoluto",
                    subtitle = "Economia de bateria (OLED)",
                    initialState = false
                )
            }

            // Seção Sobre
            SettingsGroup(title = "SOBRE") {
                NavigationItem(
                    icon = Icons.Default.MenuBook,
                    iconColor = Color(0xFF10B981), // Verde
                    title = "Guia de Uso"
                )
                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                NavigationItem(
                    icon = Icons.Default.Gavel,
                    iconColor = Color(0xFF3B82F6),
                    title = "Termos de Uso"
                )
                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                NavigationItem(
                    icon = Icons.Default.SupportAgent,
                    iconColor = Color(0xFFF59E0B), // Laranja
                    title = "Suporte"
                )
            }

            // Rodapé da Versão
            Column(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "AutoBot v2.4.1 (Build 492)",
                    color = SecondaryTextColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Made with ♥ for Drivers",
                    color = SecondaryTextColor.copy(alpha = 0.5f),
                    fontSize = 10.sp
                )
            }
        }
    }
}

// --- Componentes Auxiliares ---

@Composable
fun SettingsGroup(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column {
        Text(
            text = title,
            color = SecondaryTextColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
        )
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                content()
            }
        }
    }
}

@Composable
fun ToggleItem(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    subtitle: String? = null,
    initialState: Boolean
) {
    var isChecked by remember { mutableStateOf(initialState) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            IconBox(icon, iconColor)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, color = TextColor, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                if (subtitle != null) {
                    Text(text = subtitle, color = SecondaryTextColor, fontSize = 12.sp)
                }
            }
        }
        Switch(
            checked = isChecked,
            onCheckedChange = { isChecked = it },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = HighlightColor,
                uncheckedThumbColor = SecondaryTextColor,
                uncheckedTrackColor = DarkBackground
            )
        )
    }
}

@Composable
fun NavigationItem(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    valueText: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Ação futura */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBox(icon, iconColor)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = title, color = TextColor, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (valueText != null) {
                Text(text = valueText, color = SecondaryTextColor, fontSize = 14.sp, modifier = Modifier.padding(end = 8.dp))
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = SecondaryTextColor
            )
        }
    }
}

@Composable
fun VolumeSliderItem() {
    var sliderPosition by remember { mutableFloatStateOf(0.8f) }

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBox(Icons.Default.VolumeUp, HighlightColor)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "Volume do alerta", color = TextColor, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            colors = SliderDefaults.colors(
                thumbColor = HighlightColor,
                activeTrackColor = HighlightColor,
                inactiveTrackColor = DarkBackground
            )
        )
    }
}

@Composable
fun IconBox(icon: ImageVector, color: Color) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
    }
}