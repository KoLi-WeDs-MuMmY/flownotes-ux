package com.flownotes.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Companion.Expanded
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.flownotes.app.theme.FlowTheme
import com.flownotes.app.theme.LocalFlowTokens
import com.flownotes.app.ui.components.NavRail
import com.flownotes.app.ui.layout.FlowMainLayout
import com.flownotes.app.ui.screens.ContentPane

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlowApp()
        }
    }
}

@Composable
fun FlowApp() {
    val windowSizeClass = calculateWindowSizeClass { }
    var selectedScreen by remember { mutableStateOf(0) }
    var showEditor by remember { mutableStateOf(false) }
    var darkMode by remember { mutableStateOf(false) }

    FlowTheme(darkTheme = darkMode) {
        FlowMainLayout(windowSizeClass = windowSizeClass) {
            if (showEditor) {
                com.flownotes.app.ui.screens.NoteEditorScreen(
                    windowWidthSizeClass = windowSizeClass.widthSizeClass,
                    onContentChange = {},
                )
            } else {
                MainContent(
                    windowWidthSizeClass = windowSizeClass.widthSizeClass,
                    selectedScreen = selectedScreen,
                    onScreenChange = { selectedScreen = it },
                    onNewNote = { showEditor = true },
                    onThemeToggle = { darkMode = it },
                )
            }
        }
    }
}

@Composable
fun MainContent(
    windowWidthSizeClass: WindowWidthSizeClass,
    selectedScreen: Int,
    onScreenChange: (Int) -> Unit,
    onNewNote: () -> Unit,
    onThemeToggle: (Boolean) -> Unit,
) {
    val tokens = LocalFlowTokens.current

    if (windowWidthSizeClass == Expanded) {
        Row(
            modifier = Modifier.fillMaxSize(),
        ) {
            NavRail(
                selectedIndex = selectedScreen,
                onItemClick = onScreenChange,
                modifier = Modifier.width(80.dp),
            )
            Spacer(
                modifier = Modifier
                    .width(1.dp)
                    .height(48.dp)
                    .background(tokens.border),
            )
            ContentPane(
                screen = selectedScreen,
                onNewNote = onNewNote,
                onThemeToggle = onThemeToggle,
                windowWidthSizeClass = windowWidthSizeClass,
                modifier = Modifier.weight(1f),
            )
        }
    } else {
        ContentPane(
            screen = selectedScreen,
            onNewNote = onNewNote,
            onThemeToggle = onThemeToggle,
            windowWidthSizeClass = windowWidthSizeClass,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
