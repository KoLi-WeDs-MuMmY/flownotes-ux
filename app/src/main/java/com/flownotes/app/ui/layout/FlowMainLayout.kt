package com.flownotes.app.ui.layout

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Compact
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Expanded
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Medium
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.flownotes.app.theme.FlowTheme

@Composable
fun FlowMainLayout(
    windowSizeClass: WindowSizeClass,
    content: @Composable () -> Unit,
) {
    val isCompact = when (val width = windowSizeClass.widthSizeClass) {
        is Compact, is Medium -> true
        is Expanded -> false
    }

    MaterialTheme {
        FlowTheme {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
            ) { padding ->
                content()
            }
        }
    }
}
