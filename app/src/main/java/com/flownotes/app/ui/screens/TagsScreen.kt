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
import androidx.compose.foundation.lazy.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.material3.Chip
import androidx.compose.material3.ChipDefaults
import androidx.compose.material3.RoundedCornerShape
import androidx.compose.material3.Text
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

@Composable
fun TagsScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    onTagClick: (String) -> Unit = {},
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Tags",
                style = type.display.withColor(tokens.fgPrimary),
            )
        }

        SectionHeader(title = "All Tags", subtitle = "24 tags")
        Spacer(modifier = Modifier.height(16.dp))

        val tags = listOf(
            "Work", "Personal", "Ideas", "Projects", "Meetings",
            "Health", "Travel", "Finance", "Learning", "Archive",
            "Urgent", "Reference", "Drafts", "Published", "Templates",
        )

        if (windowWidthSizeClass == Expanded) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
            ) {
                tags.forEach { tag ->
                    TagChip(tag, onClick = { onTagClick(tag) })
                }
            }
        } else {
            LazyVerticalGrid(
                columns = androidx.compose.foundation.lazy.grid.GridCells.Adaptive(
                    minColumnWidth = 120.dp
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                items(tags) { tag ->
                    TagChip(tag, onClick = { onTagClick(tag) })
                }
            }
        }
    }
}

@Composable
private fun TagChip(tag: String, onClick: () -> Unit) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Chip(
        onClick = onClick,
        colors = ChipDefaults.colors(
            containerColor = tokens.bgCardElevated,
            selectedContainerColor = tokens.accentContainer,
        ),
        shape = RoundedCornerShape(8.dp),
    ) {
        Text(
            text = tag,
            style = type.labelMedium.withColor(tokens.fgPrimary),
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

private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier = modifier)
}
