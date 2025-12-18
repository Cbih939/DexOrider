package com.example.botuber

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.botuber.ui.theme.BotUberTheme

// --- Cores do Tema ---
private val DarkBackground = Color(0xFF0F172A)
private val CardBackground = Color(0xFF1E293B)
private val TextColor = Color.White
private val SecondaryTextColor = Color(0xFF94A3B8)
private val HighlightColor = Color(0xFF3B82F6) // Azul
private val SuccessColor = Color(0xFF22C55E)   // Verde
private val ErrorColor = Color(0xFFEF4444)     // Vermelho

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BotStatusScreen(
    onNavigateToSettings: () -> Unit,
    onNavigateToFilters: () -> Unit,
    onStartOverlay: () -> Unit // Novo Callback
) {
    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("Bot Auto-Aceite", color = TextColor, fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = TextColor)
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Configurações", tint = TextColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground)
            )
        },
        bottomBar = {
            BotBottomNavigation(onNavigateToFilters)
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Passamos a função de iniciar para o Card de Controle
            item { StatusControlCard(onStartClick = onStartOverlay) }
            item { StatsRow() }
            item { EarningsCard() }
            item { RecentActivityHeader() }

            items(getDummyActivities()) { activity ->
                ActivityItemCard(activity)
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun StatusControlCard(onStartClick: () -> Unit) {
    // Bot começa "Parado" nesta tela
    var isBotActive by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(if (isBotActive) SuccessColor else SecondaryTextColor, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isBotActive) "Status: Rodando" else "Status: Parado",
                            color = TextColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isBotActive) "Overlay ativo sobre o Uber." else "Toque abaixo para iniciar.",
                        color = SecondaryTextColor,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botão INICIAR O BOT
            Button(
                onClick = onStartClick, // Chama a navegação para o Overlay
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HighlightColor, // Azul para Iniciar
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("INICIAR OVERLAY", fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ... (O RESTANTE DO ARQUIVO CONTINUA IGUAL: StatsRow, StatCard, EarningsCard, etc.)
// Para economizar espaço, copie as outras funções auxiliares do código anterior se necessário,
// elas não mudaram. A única mudança foi no StatusControlCard e na assinatura do BotStatusScreen.

@Composable
fun StatsRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        StatCard(
            modifier = Modifier.weight(1f),
            title = "Aceitas hoje",
            value = "12",
            icon = Icons.Outlined.CheckCircle,
            iconColor = HighlightColor
        )
        StatCard(
            modifier = Modifier.weight(1f),
            title = "Rejeitadas",
            value = "45",
            icon = Icons.Outlined.Cancel,
            iconColor = SecondaryTextColor
        )
    }
}

@Composable
fun StatCard(modifier: Modifier, title: String, value: String, icon: ImageVector, iconColor: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = title, color = SecondaryTextColor, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = value, color = TextColor, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun EarningsCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AttachMoney,
                        contentDescription = null,
                        tint = SuccessColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Ganhos estimados", color = SuccessColor, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
                Box(
                    modifier = Modifier
                        .background(SuccessColor.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("+15% vs ontem", color = SuccessColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("R$ 250,00", color = TextColor, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun RecentActivityHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Últimas Atividades", color = TextColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        TextButton(onClick = { }) {
            Text("Ver tudo", color = HighlightColor, fontSize = 14.sp)
        }
    }
}

@Composable
fun ActivityItemCard(activity: ActivityModel) {
    val isAccepted = activity.status == "Accepted"
    val iconBgColor = if (isAccepted) HighlightColor.copy(alpha = 0.2f) else Color(0xFF334155)
    val iconTint = if (isAccepted) HighlightColor else SecondaryTextColor
    val icon = if (activity.type == "Flash") Icons.Default.LocalShipping else Icons.Default.DirectionsCar

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(iconBgColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = activity.serviceName, color = TextColor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = activity.details, color = SecondaryTextColor, fontSize = 12.sp, maxLines = 1)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = activity.price, color = TextColor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = activity.timeAgo, color = SecondaryTextColor, fontSize = 11.sp)
            }
        }
    }
}

@Composable
fun BotBottomNavigation(onNavigateToFilters: () -> Unit) {
    NavigationBar(containerColor = DarkBackground) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Dashboard, contentDescription = "Início") },
            label = { Text("Início") },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = HighlightColor,
                selectedTextColor = HighlightColor,
                indicatorColor = DarkBackground,
                unselectedIconColor = SecondaryTextColor,
                unselectedTextColor = SecondaryTextColor
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Tune, contentDescription = "Filtros") },
            label = { Text("Filtros") },
            selected = false,
            onClick = onNavigateToFilters,
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = DarkBackground,
                unselectedIconColor = SecondaryTextColor,
                unselectedTextColor = SecondaryTextColor
            )
        )
        // ... Outros itens (Relatórios, Perfil) ...
        NavigationBarItem(
            icon = { Icon(Icons.Default.BarChart, contentDescription = "Relatórios") },
            label = { Text("Relatórios") },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(indicatorColor = DarkBackground, unselectedIconColor = SecondaryTextColor, unselectedTextColor = SecondaryTextColor)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(indicatorColor = DarkBackground, unselectedIconColor = SecondaryTextColor, unselectedTextColor = SecondaryTextColor)
        )
    }
}

data class ActivityModel(val serviceName: String, val details: String, val price: String, val timeAgo: String, val status: String, val type: String)

fun getDummyActivities(): List<ActivityModel> {
    return listOf(
        ActivityModel("UberX", "8.2km • Centro → Aeroporto", "R$ 24,50", "2 min atrás", "Accepted", "Car"),
        ActivityModel("Uber Promo", "Valor baixo detectado", "R$ 6,50", "15 min atrás", "Rejected", "Car"),
        ActivityModel("Uber Flash", "5.1km • Entrega", "R$ 18,20", "2h atrás", "Accepted", "Flash")
    )
}