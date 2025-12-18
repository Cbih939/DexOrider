package com.example.botuber

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.botuber.ui.theme.BotUberTheme

// Cores específicas deste Overlay
private val OverlayBackground = Color(0xFF191F28)
private val OverlayBorder = Color(0xFF2D3748)
private val UberBlue = Color(0xFF276EF1)
private val StatusGreen = Color(0xFF22C55E)
private val PowerRed = Color(0xFFEF4444)
private val TerminalBlack = Color(0xFF0F1115)

@Composable
fun OverlayScreen(
    onStopBot: () -> Unit,
    onPauseBot: () -> Unit, // <--- Novo parâmetro para o botão de Pausa
    onOpenConfig: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = OverlayBackground),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
        ) {
            Column(
                modifier = Modifier.border(1.dp, OverlayBorder, RoundedCornerShape(16.dp))
            ) {
                OverlayHeader(onOpenConfig)

                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {

                    // Linha de Cards
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp)
                                .border(1.dp, OverlayBorder, RoundedCornerShape(8.dp))
                                .background(Color(0xFF232A34), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("R$ 15.00", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                                Text("Min", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.align(Alignment.End).padding(end = 8.dp))
                            }
                            Text("$", color = UberBlue, fontSize = 12.sp, modifier = Modifier.align(Alignment.BottomStart).padding(8.dp))
                        }

                        Box(
                            modifier = Modifier
                                .weight(1.2f)
                                .height(60.dp)
                                .background(StatusGreen, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text("Last Accepted", color = Color.White, fontSize = 10.sp)
                                    Text("R$ 22.50 • 2.1km", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Slider de Sensibilidade
                    Text("SENSITIVITY", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        LinearProgressIndicator(
                            progress = { 0.7f },
                            modifier = Modifier
                                .weight(1f)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = UberBlue,
                            trackColor = Color(0xFF2D3748),
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("High", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Botões de Ação
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        // Botão Pause Bot
                        Button(
                            onClick = onPauseBot, // <--- Conectado à ação de voltar
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = UberBlue)
                        ) {
                            Icon(Icons.Default.Pause, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("PAUSE BOT", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Botão Power (Desligar)
                        Button(
                            onClick = onStopBot,
                            modifier = Modifier.size(50.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D3748)),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(Icons.Default.PowerSettingsNew, contentDescription = "Desligar", tint = PowerRed)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Link de Configuração
                    Box(
                        modifier = Modifier.fillMaxWidth().clickable { onOpenConfig() },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Settings, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Full Configuration", color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }

                // Rodapé Terminal
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(TerminalBlack)
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Terminal, contentDescription = null, tint = StatusGreen, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Listening for ride requests...",
                            color = Color.LightGray,
                            fontSize = 12.sp,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun OverlayHeader(onSettingsClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(UberBlue, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text("UBERBOT", color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp, letterSpacing = 1.sp)
                Text("SCANNING...", color = UberBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Minimize, contentDescription = "Minimizar", tint = Color.Gray, modifier = Modifier.padding(end = 16.dp))
            Icon(Icons.Default.Settings, contentDescription = "Config", tint = Color.Gray, modifier = Modifier.clickable { onSettingsClick() })
        }
    }
}

@Preview
@Composable
fun OverlayPreview() {
    BotUberTheme {
        OverlayScreen(onStopBot = {}, onPauseBot = {}, onOpenConfig = {})
    }
}