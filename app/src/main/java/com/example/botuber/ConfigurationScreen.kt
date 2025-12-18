package com.example.botuber

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.botuber.ui.theme.BotUberTheme
import kotlinx.coroutines.delay

// Definição das cores
private val DarkBackground = Color(0xFF0F172A)
private val CardBackground = Color(0xFF1E293B)
private val TextColor = Color.White
private val HighlightColor = Color(0xFF3B82F6)
private val ButtonColor = Color(0xFF2563EB)
private val SecondaryTextColor = Color(0xFF94A3B8)
private val WarningColor = Color(0xFFF59E0B)
private val SuccessGreen = Color(0xFF22C55E) // Verde para o ícone de sucesso

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigurationScreen(
    onNavigateBack: () -> Unit,
    onNavigateToAdditionalSettings: () -> Unit
) {
    // Estados para controlar os Modais
    var showSaveDialog by remember { mutableStateOf(false) }
    var showSuccessMessage by remember { mutableStateOf(false) }

    // Lógica para esconder a mensagem de sucesso automaticamente após 2 segundos
    if (showSuccessMessage) {
        LaunchedEffect(Unit) {
            delay(2500) // Espera 2.5 segundos
            showSuccessMessage = false
            // Opcional: Se quiser voltar para a tela anterior automaticamente, descomente abaixo:
            // onNavigateBack()
        }
    }

    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            TopAppBar(
                title = { Text("Configuração", color = TextColor, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = TextColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground)
            )
        },
        bottomBar = {
            ConfigurationBottomBar(onSaveClick = { showSaveDialog = true })
        }
    ) { innerPadding ->
        // Usamos um Box para poder sobrepor a mensagem de sucesso no conteúdo
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // Conteúdo principal com Scroll
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                BotStatusSection()
                FinancialParamsSection()
                LogisticsSection()
                AdvancedFiltersSection(onSettingsClick = onNavigateToAdditionalSettings)
                Spacer(modifier = Modifier.height(80.dp)) // Espaço extra no final para não cobrir conteúdo
            }

            // Componente de Mensagem de Sucesso (Sobreposição)
            // Usamos AnimatedVisibility para uma animação suave
            AnimatedVisibility(
                visible = showSuccessMessage,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 24.dp) // Fica um pouco acima da BottomBar se quisesse, ou no centro
            ) {
                SuccessNotificationCard()
            }
        }

        // Modal de Confirmação (Dialog)
        if (showSaveDialog) {
            SaveConfirmationDialog(
                onDismiss = { showSaveDialog = false },
                onConfirm = {
                    showSaveDialog = false
                    // Ativa a mensagem de sucesso
                    showSuccessMessage = true
                }
            )
        }
    }
}

// --- Componente: Notificação de Sucesso (O Card Branco da imagem) ---
@Composable
fun SuccessNotificationCard() {
    Card(
        shape = RoundedCornerShape(30.dp), // Borda bem redonda (Pill shape)
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.padding(horizontal = 32.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            // Ícone de Check Verde
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(SuccessGreen, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = "Configurações",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "salvas com sucesso!",
                    color = Color.Black,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp
                )
            }
        }
    }
}

// --- Componente: Modal de Confirmação ---
@Composable
fun SaveConfirmationDialog(onDismiss: () -> Unit, onConfirm: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(color = Color(0xFF1E3A8A), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Save,
                        contentDescription = null,
                        tint = HighlightColor,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Salvar Alterações?",
                    color = TextColor,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Você realmente deseja salvar as configurações de valores de corrida?",
                    color = SecondaryTextColor,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155))
                    ) {
                        Text("Cancelar", color = Color.White, fontWeight = FontWeight.SemiBold)
                    }

                    Button(
                        onClick = onConfirm,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
                    ) {
                        Text("Confirmar", color = Color.White, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

// --- Demais Seções (Mantidas iguais) ---

@Composable
fun BotStatusSection() {
    var isChecked by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.SmartToy,
                    contentDescription = "Ícone do Bot",
                    tint = HighlightColor,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFF3B82F6).copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                        .padding(8.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Status do Bot", color = TextColor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Ativar aceitação automática", color = SecondaryTextColor, fontSize = 14.sp)
                }
            }
            Switch(
                checked = isChecked,
                onCheckedChange = { isChecked = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = HighlightColor,
                    uncheckedThumbColor = SecondaryTextColor,
                    uncheckedTrackColor = DarkBackground.copy(alpha = 0.5f)
                )
            )
        }
    }
}

@Composable
fun FinancialParamsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionHeader(icon = Icons.Default.Payments, title = "Parâmetros Financeiros")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            InputField(label = "Valor Mínimo (R$)", initialValue = "15.00", unit = "R$", modifier = Modifier.weight(1f))
            InputField(label = "Mínimo por KM", initialValue = "2.50", unit = "R$", modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun LogisticsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionHeader(icon = Icons.Default.LocationOn, title = "Logística e Distância")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            InputField(label = "Distância Até Passageiro", initialValue = "3", unit = "km", modifier = Modifier.weight(1f))
            InputField(label = "Tempo Máx. Viagem", initialValue = "25", unit = "min", modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun AdvancedFiltersSection(onSettingsClick: () -> Unit) {
    var ignoreRisk by remember { mutableStateOf(false) }
    var prioritizeDynamic by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionHeader(icon = Icons.Default.FilterList, title = "Filtros Avançados")
        FilterSwitch(
            icon = Icons.Default.Warning,
            iconColor = WarningColor,
            text = "Ignorar Áreas de Risco",
            isChecked = ignoreRisk,
            onCheckedChange = { ignoreRisk = it }
        )
        FilterSwitch(
            icon = Icons.Default.ElectricBolt,
            iconColor = WarningColor,
            text = "Priorizar Dinâmico",
            isChecked = prioritizeDynamic,
            onCheckedChange = { prioritizeDynamic = it }
        )
        AdditionalBotSettingsCard(onClick = onSettingsClick)
    }
}

@Composable
fun SectionHeader(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(imageVector = icon, contentDescription = title, tint = HighlightColor)
        Text(title, color = TextColor, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun InputField(label: String, initialValue: String, unit: String, modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf(initialValue) }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, color = SecondaryTextColor, fontSize = 14.sp)
        Box(
            modifier = Modifier
                .background(CardBackground, RoundedCornerShape(8.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (unit == "R$") {
                    Text(text = "$unit ", color = TextColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                BasicTextField(
                    value = text,
                    onValueChange = { text = it },
                    textStyle = TextStyle(
                        color = TextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = if (unit != "R$") TextAlign.Start else TextAlign.End
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    cursorBrush = SolidColor(HighlightColor),
                    modifier = Modifier.weight(1f)
                )
                if (unit != "R$") {
                    Spacer(Modifier.width(8.dp))
                    Text(unit, color = SecondaryTextColor, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun FilterSwitch(icon: ImageVector, iconColor: Color, text: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(imageVector = icon, contentDescription = text, tint = iconColor)
                Text(text, color = TextColor, fontWeight = FontWeight.SemiBold)
            }
            Switch(
                checked = isChecked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = HighlightColor,
                    uncheckedThumbColor = SecondaryTextColor,
                    uncheckedTrackColor = DarkBackground.copy(alpha = 0.5f)
                )
            )
        }
    }
}

@Composable
fun AdditionalBotSettingsCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Default.Settings, contentDescription = "Configurações Adicionais", tint = SecondaryTextColor)
                Text("Configurações Adicionais do Bot", color = TextColor, fontWeight = FontWeight.SemiBold)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = "Avançar", tint = SecondaryTextColor)
        }
    }
}

@Composable
fun ConfigurationBottomBar(onSaveClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DarkBackground)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = { /* Ação Testar */ },
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CardBackground)
        ) {
            Icon(Icons.Default.PlayArrow, contentDescription = "Testar", tint = TextColor)
            Spacer(Modifier.width(8.dp))
            Text("Testar", color = TextColor, fontWeight = FontWeight.Bold)
        }

        Button(
            onClick = onSaveClick, // Chama a função que abre o dialog
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
        ) {
            Icon(Icons.Default.Save, contentDescription = "Salvar e Ativar", tint = Color.White)
            Spacer(Modifier.width(8.dp))
            Text("Salvar e Ativar", fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConfigurationScreenPreview() {
    BotUberTheme {
        ConfigurationScreen(onNavigateBack = {}, onNavigateToAdditionalSettings = {})
    }
}