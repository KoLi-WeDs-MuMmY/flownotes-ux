package com.flownotes.app.ui.screens

import androidx.compose.foundation.layout.WindowWidthSizeClass
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable

@Composable
fun ContentPane(
    screen: Int,
    onNewNote: () -> Unit,
    onThemeToggle: (Boolean) -> Unit,
    windowWidthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
) {
    when (screen) {
        0 -> HomeScreen(
            windowWidthSizeClass = windowWidthSizeClass,
            onNewNote = onNewNote,
        )
        1 -> TagsScreen(windowWidthSizeClass = windowWidthSizeClass)
        2 -> SearchScreen(windowWidthSizeClass = windowWidthSizeClass)
        else -> HomeScreen(
            windowWidthSizeClass = windowWidthSizeClass,
            onNewNote = onNewNote,
        )
    }
}
