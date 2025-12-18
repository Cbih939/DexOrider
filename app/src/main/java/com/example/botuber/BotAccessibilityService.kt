package com.example.botuber

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.graphics.Rect
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.util.Log

class BotAccessibilityService : AccessibilityService() {

    // Variáveis para guardar o que achamos na tela
    private var currentPrice: Double = 0.0
    private var currentDistance: Double = 0.0
    private var acceptButtonNode: AccessibilityNodeInfo? = null

    // Configurações (Futuramente virão da sua tela de Configuração)
    private val minPriceConfig = 15.0
    private val maxDistanceConfig = 5.0

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.d("BotUber", "Serviço Conectado e Pronto para Caçar!")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Se o evento for nulo ou não for uma mudança de janela/conteúdo, ignoramos
        if (event == null) return

        // 1. Pega a raiz da tela (o topo da árvore de componentes visuais)
        val rootNode = rootInActiveWindow ?: return

        // Resetamos os valores antes de ler a tela novamente
        currentPrice = 0.0
        currentDistance = 0.0
        acceptButtonNode = null

        // 2. Começa a varredura recursiva
        scanScreen(rootNode)

        // 3. Analisa se vale a pena aceitar
        checkAndAcceptRide()
    }

    // Função Recursiva: Entra em cada pedacinho da tela para ler o texto
    private fun scanScreen(node: AccessibilityNodeInfo?) {
        if (node == null) return

        // Pega o texto do componente (se tiver)
        val text = node.text?.toString() ?: node.contentDescription?.toString()

        if (!text.isNullOrEmpty()) {
            // Log para você ver no Android Studio o que o robô está lendo
            Log.d("BotLeitura", "Li: $text")

            // A. Tenta achar o PREÇO (Ex: R$ 25,50)
            if (text.contains("R$")) {
                val value = extractNumber(text)
                if (value > 0) {
                    currentPrice = value
                    Log.d("BotUber", "Preço detectado: R$ $currentPrice")
                }
            }

            // B. Tenta achar a DISTÂNCIA (Ex: 2.5 km)
            // Cuidado: Às vezes aparece a distância DA viagem e a distância ATÉ o passageiro
            if (text.contains("km") && !text.contains("h")) { // Evita confundir com km/h se houver
                val value = extractNumber(text)
                if (value > 0) {
                    currentDistance = value
                    Log.d("BotUber", "Distância detectada: $currentDistance km")
                }
            }

            // C. Tenta achar o BOTÃO DE ACEITAR
            // O texto exato muda dependendo da versão do Uber. Pode ser "Aceitar", "Toque para aceitar", etc.
            // Vamos procurar por palavras-chave comuns.
            val lowerText = text.lowercase()
            if (lowerText == "aceitar" || lowerText.contains("toque para aceitar")) {
                acceptButtonNode = node
                Log.d("BotUber", "Botão Aceitar ENCONTRADO!")
            }
        }

        // Continua procurando nos filhos (componentes dentro deste componente)
        for (i in 0 until node.childCount) {
            scanScreen(node.getChild(i))
        }
    }

    // Função de Tomada de Decisão
    private fun checkAndAcceptRide() {
        // Só analisamos se tivermos encontrado preço e botão
        if (currentPrice > 0 && acceptButtonNode != null) {

            Log.d("BotAnalise", "Analisando: Preço $currentPrice (Mínimo: $minPriceConfig)")

            // Lógica Simples: Se o preço for maior que o mínimo
            if (currentPrice >= minPriceConfig) {

                // Se tiver distância, verifica também
                if (currentDistance > 0 && currentDistance > maxDistanceConfig) {
                    Log.d("BotUber", "RECUSADO: Distância $currentDistance é maior que o limite $maxDistanceConfig")
                    return
                }

                Log.w("BotUber", ">>> ACEITANDO CORRIDA! <<<")

                // Realiza o Clique!
                val clicked = acceptButtonNode?.performAction(AccessibilityNodeInfo.ACTION_CLICK)

                // Se o clique padrão falhar, tentamos clicar por Gesto (simula o dedo)
                if (clicked != true) {
                    clickByGesture(acceptButtonNode)
                }
            } else {
                Log.d("BotUber", "Ignorado: Valor baixo demais.")
            }
        }
    }

    // Utilitário para limpar o texto e pegar só o número (R$ 15,20 -> 15.20)
    private fun extractNumber(text: String): Double {
        return try {
            // Substitui vírgula por ponto e remove tudo que não for número ou ponto
            val cleanText = text.replace(",", ".")
                .replace(Regex("[^0-9.]"), "")
            cleanText.toDouble()
        } catch (e: Exception) {
            0.0
        }
    }

    // Utilitário para clicar usando simulação de toque (mais robusto que o clique simples)
    private fun clickByGesture(node: AccessibilityNodeInfo?) {
        if (node == null) return

        val rect = Rect()
        node.getBoundsInScreen(rect)

        val x = rect.centerX().toFloat()
        val y = rect.centerY().toFloat()

        val path = Path()
        path.moveTo(x, y)

        val builder = GestureDescription.Builder()
        val gesture = builder
            .addStroke(GestureDescription.StrokeDescription(path, 0, 100))
            .build()

        dispatchGesture(gesture, null, null)
    }

    override fun onInterrupt() {
        // Serviço parado
    }
}