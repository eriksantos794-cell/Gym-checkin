package com.gymcheckin.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/**
 * Paleta clara do Gym Check-In.
 * Mantém contraste em cards claros e ícones modernos no dashboard.
 */
object AppColors {

    val Violet = Color(0xFF8B5CF6)
    val VioletDeep = Color(0xFF6D28D9)
    val VioletSoft = Color(0xFFEDE9FE)
    val Blue = Color(0xFF2563EB)
    val Teal = Color(0xFF0D9488)
    val Amber = Color(0xFFF59E0B)
    val Coral = Color(0xFFEF4444)
    val Pink = Color(0xFFEC4899)

    val BgTop = Color(0xFFF8FAFC)
    val BgMid1 = Color(0xFFF1F5F9)
    val BgMid2 = Color(0xFFEFF6FF)
    val BgBottom = Color(0xFFEDE9FE)

    val TextPrimary = Color(0xFF0F172A)
    val TextSecondary = Color(0xFF475569)
    val TextMuted = Color(0xFF94A3B8)

    val StatusInfo = Color(0xFF0284C7)
    val StatusGood = Color(0xFF16A34A)
    val StatusWarning = Color(0xFFEAB308)
    val StatusAlert = Color(0xFFF97316)
    val StatusDanger = Color(0xFFDC2626)

    val Glass = Color(0xFFFFFFFF)
    val GlassSoft = Color(0xFFF8FAFC)
    val GlassBorder = Color(0xFFE2E8F0)
    val Border = Color(0xFFE2E8F0)
    val NavBg = Color(0xFFFFFFFF)
    val WaterGoalDoneBg = Color(0xFFE0F2FE)

    val backgroundGradient = Brush.linearGradient(
        colors = listOf(BgTop, BgMid1, BgMid2, BgBottom)
    )

    val accentGradient = Brush.linearGradient(
        colors = listOf(VioletDeep, Blue)
    )

    val waterGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF38BDF8), Teal)
    )

    // Gradientes coloridos usados nos ícones da navegação inferior (visual mais atual)
    val navGradientHome = Brush.linearGradient(colors = listOf(Color(0xFFA855F7), Color(0xFF3B82F6)))
    val navGradientCalendar = Brush.linearGradient(colors = listOf(Color(0xFF06B6D4), Color(0xFF10B981)))
    val navGradientImc = Brush.linearGradient(colors = listOf(Color(0xFF14B8A6), Color(0xFF22C55E)))
    val navGradientReports = Brush.linearGradient(colors = listOf(Color(0xFFF59E0B), Color(0xFFEF4444)))
    val navGradientProfile = Brush.linearGradient(colors = listOf(Color(0xFFF472B6), Color(0xFFA855F7)))
    val navGradientConfig = Brush.linearGradient(colors = listOf(Color(0xFF6366F1), Color(0xFF8B5CF6)))
    val navGradientNutrition = Brush.linearGradient(colors = listOf(Color(0xFFFB923C), Color(0xFFF43F5E)))

    /**
     * Cor dinâmica para barras/anéis de progresso: vermelho no início,
     * amarelo pela metade da meta, verde perto de completar.
     */
    fun progressColor(percent: Float): Color {
        val p = percent.coerceIn(0f, 1f)
        return if (p < 0.5f) {
            androidx.compose.ui.graphics.lerp(StatusDanger, StatusWarning, p / 0.5f)
        } else {
            androidx.compose.ui.graphics.lerp(StatusWarning, StatusGood, (p - 0.5f) / 0.5f)
        }
    }

    fun scheme(): ColorScheme = lightColorScheme(
        primary = VioletDeep,
        secondary = Teal,
        tertiary = Blue,
        surface = Glass,
        background = BgTop,
        onPrimary = Color.White,
        onSecondary = Color.White,
        onSurface = TextPrimary,
        onBackground = TextPrimary,
        error = StatusDanger,
        onError = Color.White
    )

    fun bmiCategoryColor(category: String): Color = when (category) {
        "Abaixo do peso" -> StatusInfo
        "Peso normal" -> StatusGood
        "Sobrepeso" -> StatusWarning
        "Obesidade grau I" -> StatusAlert
        "Obesidade grau II" -> StatusAlert
        "Obesidade grau III" -> StatusDanger
        else -> StatusInfo
    }
}
