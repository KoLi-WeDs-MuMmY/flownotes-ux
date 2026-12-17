package com.flownotes.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.Icon
import androidx.compose.material3.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Companion.Expanded
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.flownotes.app.theme.FlowSpacing
import com.flownotes.app.theme.FlowTokens
import com.flownotes.app.theme.FlowTypography
import com.flownotes.app.theme.LocalFlowTokens
import com.flownotes.app.theme.LocalFlowType
import androidx.compose.material.icons.Icons

@Composable
fun SearchScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    onResultClick: (String) -> Unit = {},
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Text(
            text = "Search",
            style = type.display.withColor(tokens.fgPrimary),
            modifier = Modifier.padding(bottom = 16.dp),
        )

        SearchBar()

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader(title = "Recent", subtitle = "3 results")
        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            val results = listOf(
                SearchResult("Onboarding-Guide.pdf", "General Knowledge"),
                SearchResult("Product-Roadmap.docx", "Integrations"),
                SearchResult("Q3-Review.pdf", "Documents"),
            )
            results.forEach { result ->
                SearchResultRow(
                    title = result.title,
                    folder = result.folder,
                    onClick = { onResultClick(result.title) },
                )
            }
        }
    }
}

@Composable
private fun SearchBar() {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    TextField(
        value = "",
        onValueChange = {},
        label = { Text(text = "Search notes…", style = type.bodyMedium.withColor(tokens.fgSecondary)) },
        leadingIcon = { Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
        ) },
        trailingIcon = { Icon(
            imageVector = Icons.Default.Clear,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
        ) },
        colors = TextFieldDefaults.textFieldColors(
            backgroundColor = tokens.bgCard,
            focusedContainerColor = tokens.bgCard,
            unfocusedContainerColor = tokens.bgCard,
            cursorColor = tokens.accent,
        ),
        shape = RoundedCornerShape(12.dp),
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
    )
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
private fun SearchResultRow(title: String, folder: String, onClick: () -> Unit) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Default.Description,
            contentDescription = null,
            tint = tokens.fgTertiary,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = type.titleMedium.withColor(tokens.fgPrimary),
                maxLines = 1,
                overflow = androidx.compose.foundation.layout.Overflow.Ellipsis,
            )
            Text(
                text = folder,
                style = type.bodySmall.withColor(tokens.fgSecondary),
            )
        }
    }
}

private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier = modifier)
}

private data class SearchResult(val title: String, val folder: String)
