package com.flownotes.app.theme

import androidx.compose.ui.graphics.Color

// ════════════════════════════════════════════════════════════════════════════════
// PRIMITIVE TOKENS (raw values)
// ════════════════════════════════════════════════════════════════════════════════

val Slate50 = Color(0xFFF8FAFC)
val Slate100 = Color(0xFFF1F5F9)
val Slate200 = Color(0xFFE2E8F0)
val Slate300 = Color(0xFFCBD5E1)
val Slate400 = Color(0xFF94A3B8)
val Slate500 = Color(0xFF64748B)
val Slate600 = Color(0xFF475569)
val Slate700 = Color(0xFF334155)
val Slate800 = Color(0xFF1E293B)
val Slate900 = Color(0xFF0F172A)
val Slate950 = Color(0xFF020617)

val Blue50 = Color(0xFFEFF6FF)
val Blue100 = Color(0xFFDBEAFE)
val Blue500 = Color(0xFF3B82F6)
val Blue600 = Color(0xFF2563EB)
val Blue700 = Color(0xFF1D4ED8)

val Emerald500 = Color(0xFF10B981)
val Amber500 = Color(0xFFF59E0B)
val Rose500 = Color(0xFFF43F5E)

// ════════════════════════════════════════════════════════════════════════════════
// SEMANTIC TOKENS (light)
// ════════════════════════════════════════════════════════════════════════════════

val LightBgSurface = Slate50
val LightBgCard = Color.White
val LightBgCardElevated = Slate100
val LightFgPrimary = Slate900
val LightFgSecondary = Slate600
val LightFgTertiary = Slate400
val LightAccent = Blue600
val LightAccentContainer = Blue50
val LightBorder = Slate200
val LightBorderFocus = Blue600
val LightShadow = Color(0x1A000000)

// ════════════════════════════════════════════════════════════════════════════════
// SEMANTIC TOKENS (dark)
// ════════════════════════════════════════════════════════════════════════════════

val DarkBgSurface = Slate950
val DarkBgCard = Slate900
val DarkBgCardElevated = Slate800
val DarkFgPrimary = Slate50
val DarkFgSecondary = Slate300
val DarkFgTertiary = Slate500
val DarkAccent = Blue500
val DarkAccentContainer = Color(0xFF1E3A8A)
val DarkBorder = Slate800
val DarkBorderFocus = Blue500
val DarkShadow = Color(0x33000000)

// ════════════════════════════════════════════════════════════════════════════════
// COLOR THEME (light + dark)
// ════════════════════════════════════════════════════════════════════════════════

data class FlowTokens(
    val bgSurface: Color,
    val bgCard: Color,
    val bgCardElevated: Color,
    val fgPrimary: Color,
    val fgSecondary: Color,
    val fgTertiary: Color,
    val accent: Color,
    val accentContainer: Color,
    val border: Color,
    val borderFocus: Color,
    val shadow: Color,
    val onAccent: Color = Color.White,
)

val LightFlowTokens = FlowTokens(
    bgSurface = LightBgSurface,
    bgCard = LightBgCard,
    bgCardElevated = LightBgCardElevated,
    fgPrimary = LightFgPrimary,
    fgSecondary = LightFgSecondary,
    fgTertiary = LightFgTertiary,
    accent = LightAccent,
    accentContainer = LightAccentContainer,
    border = LightBorder,
    borderFocus = LightBorderFocus,
    shadow = LightShadow,
)

val DarkFlowTokens = FlowTokens(
    bgSurface = DarkBgSurface,
    bgCard = DarkBgCard,
    bgCardElevated = DarkBgCardElevated,
    fgPrimary = DarkFgPrimary,
    fgSecondary = DarkFgSecondary,
    fgTertiary = DarkFgTertiary,
    accent = DarkAccent,
    accentContainer = DarkAccentContainer,
    border = DarkBorder,
    borderFocus = DarkBorderFocus,
    shadow = DarkShadow,
)
