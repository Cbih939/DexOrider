package com.example.botuber

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AvTimer
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.botuber.ui.theme.BotUberTheme

// --- Cores Globais ---
private val DarkBackground = Color(0xFF0F172A)
private val CardBackground = Color(0xFF1E293B)
private val TextColor = Color.White
private val HighlightColor = Color(0xFF3B82F6)
private val ButtonColor = Color(0xFF2563EB)
private val SecondaryTextColor = Color(0xFF94A3B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BotUberTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

// --- NAVEGAÇÃO CENTRALIZADA ---
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // MUDANÇA: O startDestination agora é "splash"
    NavHost(navController = navController, startDestination = "splash") {

        // 0. TELA DE SPLASH (Carregamento)
        composable("splash") {
            SplashScreen(
                onNavigateToNextScreen = {
                    // Navega para o Dashboard e remove a splash da pilha de retorno
                    navController.navigate("dashboard") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        // 1. Tela Inicial (Boas-Vindas)
        composable("main") {
            MainScreen(navController = navController)
        }

        // 2. Tela de Configuração (Filtros e Valores)
        composable("configuration") {
            ConfigurationScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToAdditionalSettings = {
                    navController.navigate("additional_settings")
                }
            )
        }

        // 3. Tela de Ajustes Avançados (Notificações, Sons, etc.)
        composable("additional_settings") {
            AdditionalSettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // 4. Dashboard (Status e Histórico)
        composable("dashboard") {
            BotStatusScreen(
                onNavigateToSettings = {
                    navController.navigate("additional_settings")
                },
                onNavigateToFilters = {
                    navController.navigate("configuration")
                },
                onStartOverlay = {
                    navController.navigate("overlay")
                }
            )
        }

        // 5. Overlay (Simulação da Janela Flutuante)
        composable("overlay") {
            OverlayScreen(
                onStopBot = {
                    navController.popBackStack()
                },
                onPauseBot = {
                    navController.popBackStack()
                },
                onOpenConfig = {
                    navController.navigate("configuration")
                }
            )
        }
    }
}

// --- TELA PRINCIPAL (MainScreen - Mantida) ---
@Composable
fun MainScreen(navController: NavController, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Header()
            Spacer(modifier = Modifier.height(24.dp))
            MainImageWithEarnings()
            Spacer(modifier = Modifier.height(32.dp))
            AutomationTitle()
            Spacer(modifier = Modifier.height(24.dp))

            FeatureCard(
                icon = Icons.Default.MonetizationOn,
                title = "Filtro de Valor",
                description = "Defina o mínimo por KM rodado."
            )
            Spacer(modifier = Modifier.height(16.dp))
            FeatureCard(
                icon = Icons.Default.AvTimer,
                title = "Auto-Aceite Rápido",
                description = "Garante a corrida em milissegundos."
            )
            Spacer(modifier = Modifier.height(16.dp))
            FeatureCard(
                icon = Icons.Default.MyLocation,
                title = "Raio de Distância",
                description = "Evite buscar passageiros muito longe."
            )

            Spacer(modifier = Modifier.weight(1f))
            FooterButtons(navController = navController)
        }
    }
}

// --- COMPONENTES AUXILIARES DA HOME ---
@Composable
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.SmartToy,
            contentDescription = "Ícone do Bot",
            tint = ButtonColor,
            modifier = Modifier
                .size(40.dp)
                .background(CardBackground, CircleShape)
                .padding(8.dp)
        )
        Text(
            text = "UberAutoBot",
            color = TextColor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}

@Composable
fun MainImageWithEarnings() {
    Box(
        contentAlignment = Alignment.BottomStart,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        // Se a imagem 'map_background' existir em res/drawable, ela aparece.
        // Se não tiver a imagem, comente a linha abaixo para evitar crash.
        Image(
            painter = painterResource(id = R.drawable.map_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Card(
            modifier = Modifier.padding(16.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground.copy(alpha = 0.8f))
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text("GANHOS HOJE", color = SecondaryTextColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("R$ 342,50", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AutomationTitle() {
    Column(horizontalAlignment = Alignment.Start, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                append("Automatize seus ")
                withStyle(style = SpanStyle(color = HighlightColor)) { append("Ganhos") }
            },
            color = TextColor, fontSize = 28.sp, fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "O bot filtra e aceita as melhores oportunidades para você focar no volante.",
            color = SecondaryTextColor, fontSize = 16.sp
        )
    }
}

@Composable
fun FeatureCard(icon: ImageVector, title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = icon, contentDescription = title, tint = HighlightColor,
                modifier = Modifier.size(48.dp).background(Color.Black.copy(alpha = 0.3f), CircleShape).padding(12.dp)
            )
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(title, color = TextColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(description, color = SecondaryTextColor, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun FooterButtons(navController: NavController) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(
            onClick = { navController.navigate("dashboard") },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Entrar no Dashboard", fontSize = 18.sp)
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}