package com.flownotes.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowWidthSizeClass
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Companion.Expanded
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.flownotes.app.theme.FlowTokens
import com.flownotes.app.theme.FlowTypography
import com.flownotes.app.theme.LocalFlowTokens
import com.flownotes.app.theme.LocalFlowType
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon

@Composable
fun SettingsScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    onThemeToggle: (Boolean) -> Unit = {},
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    var darkMode by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Text(
            text = "Settings",
            style = type.display.withColor(tokens.fgPrimary),
            modifier = Modifier.padding(bottom = 24.dp),
        )

        SectionHeader(title = "Appearance", subtitle = "Theme and display")

        SettingsRow(
            icon = { SunIcon() },
            title = "Dark mode",
            subtitle = "Switch between light and dark themes",
            trailing = {
                Switch(
                    checked = darkMode,
                    onCheckedChange = { onThemeToggle(it); darkMode = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = tokens.accent,
                        checkedTrackColor = tokens.accentContainer,
                    ),
                )
            },
        )

        Divider()

        SectionHeader(title = "Account", subtitle = "Your profile")

        SettingsRow(
            icon = { PersonIcon() },
            title = "Profile",
            subtitle = "Edit your name, email, and avatar",
            trailing = { ChevronIcon() },
        )

        Divider()

        SectionHeader(title = "App", subtitle = "Preferences")

        SettingsRow(
            icon = { InfoIcon() },
            title = "About FlowNotes",
            subtitle = "Version 1.0.0 — Phase 1 UI/UX",
            trailing = { ChevronIcon() },
        )
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
    ) {
        Text(
            text = title,
            style = type.heading.withColor(tokens.fgPrimary),
        )
        Text(
            text = subtitle,
            style = type.bodyMedium.withColor(tokens.fgSecondary),
        )
    }
}

@Composable
private fun SettingsRow(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    trailing: @Composable () -> Unit,
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {},
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .size(40.dp)
                .background(tokens.bgCardElevated)
                .clip(RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center,
        ) {
            icon()
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = type.bodyLarge.withColor(tokens.fgPrimary),
            )
            Text(
                text = subtitle,
                style = type.bodySmall.withColor(tokens.fgSecondary),
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        trailing()
    }
}

@Composable
private fun Divider() {
    val tokens = LocalFlowTokens.current
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(tokens.border),
    )
}

private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier = modifier)
}

@Composable
private fun SunIcon() {
    Icon(
        imageVector = Icons.Default.WbSunny,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
    )
}

@Composable
private fun PersonIcon() {
    Icon(
        imageVector = Icons.Default.Person,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
    )
}

@Composable
private fun ChevronIcon() {
    Icon(
        imageVector = Icons.Default.ChevronRight,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
    )
}

@Composable
private fun InfoIcon() {
    Icon(
        imageVector = Icons.Default.Info,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
    )
}
