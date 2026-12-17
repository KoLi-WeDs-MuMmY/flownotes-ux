package com.flownotes.app.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val LocalFlowTokens = androidx.compose.runtime.staticCompositionLocalOf {
    LightFlowTokens
}

val LocalFlowTypography = androidx.compose.runtime.staticCompositionLocalOf {
    FlowTypography
}

val LocalFlowShapes = androidx.compose.runtime.staticCompositionLocalOf {
    FlowShapes
}

@Composable
fun FlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val tokens = if (darkTheme) DarkFlowTokens else LightFlowTokens

    val colorScheme = if (darkTheme) {
        ColorScheme.dark(
            primary = tokens.accent,
            onPrimary = Color.White,
            surface = tokens.bgCard,
            onSurface = tokens.fgPrimary,
            background = tokens.bgSurface,
            onBackground = tokens.fgPrimary,
            error = tokens.accent,
            onError = Color.White,
        )
    } else {
        ColorScheme.light(
            primary = tokens.accent,
            onPrimary = Color.White,
            surface = tokens.bgCard,
            onSurface = tokens.fgPrimary,
            background = tokens.bgSurface,
            onBackground = tokens.fgPrimary,
            error = tokens.accent,
            onError = Color.White,
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = {
            CompositionLocalProvider(LocalFlowTokens provides tokens) {
                CompositionLocalProvider(LocalFlowTypography provides FlowTypography) {
                    CompositionLocalProvider(LocalFlowShapes provides FlowShapes) {
                        content()
                    }
                }
            }
        }
    )
}

@Composable
fun FlowTokens(): FlowTokens = LocalFlowTokens.current

@Composable
fun FlowType(): FlowTypographyData = LocalFlowTypography.current

@Composable
fun FlowShape(): FlowShapesData = LocalFlowShapes.current

object FlowSpacing {
    val xs = 4.dp
    val sm = 8.dp
    val md = 16.dp
    val lg = 24.dp
    val xl = 32.dp
    val xxl = 48.dp
}
