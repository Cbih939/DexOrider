package com.example.botuber

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Link
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.botuber.ui.theme.BotUberTheme
import kotlinx.coroutines.delay

// Cores do Tema
private val DarkBackground = Color(0xFF0F172A)
private val CardBackground = Color(0xFF1E293B)
private val TextColor = Color.White
private val HighlightColor = Color(0xFF3B82F6)
private val SecondaryTextColor = Color(0xFF94A3B8)

@Composable
fun SplashScreen(onNavigateToNextScreen: () -> Unit) {
    // Efeito que roda uma vez quando a tela abre
    LaunchedEffect(key1 = true) {
        // Tempo de espera da splash screen (ex: 3 segundos)
        delay(3000)
        // Navega para a próxima tela
        onNavigateToNextScreen()
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DarkBackground
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Conteúdo Central (Logo, Título, Loader)
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Card do Ícone
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.size(120.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Link, // Usando um ícone de link padrão
                            contentDescription = "Logo",
                            tint = HighlightColor,
                            modifier = Modifier.size(64.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Título
                Text(
                    text = "DriveLink",
                    color = TextColor,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Subtítulo
                Text(
                    text = "Automating your journey",
                    color = SecondaryTextColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Barra de Progresso Linear (Animação de carregamento)
                // Sem definir 'progress', ela fica indeterminada (animada)
                LinearProgressIndicator(
                    modifier = Modifier
                        .width(200.dp)
                        .height(4.dp),
                    color = HighlightColor,
                    trackColor = CardBackground
                )
            }

            // Rodapé (Versão)
            Text(
                text = "v1.0.2",
                color = SecondaryTextColor,
                fontSize = 12.sp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    BotUberTheme {
        SplashScreen(onNavigateToNextScreen = {})
    }
}