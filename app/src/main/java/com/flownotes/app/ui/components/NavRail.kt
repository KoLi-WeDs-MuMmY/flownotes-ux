package com.flownotes.app.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.flownotes.app.theme.FlowSpacing
import com.flownotes.app.theme.FlowTokens
import com.flownotes.app.theme.FlowTypography
import com.flownotes.app.theme.LocalFlowTokens
import androidx.compose.material.icons.Icons

@Composable
fun NavRailItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tokens = LocalFlowTokens.current

    val bgColor = if (selected) tokens.accentContainer else Color.Unspecified
    val textColor = if (selected) tokens.accent else tokens.fgSecondary
    val iconColor = if (selected) tokens.accent else tokens.fgTertiary

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .background(bgColor)
            .clipToBounds(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = FlowSpacing.sm, vertical = FlowSpacing.sm)
                .size(56.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconColor,
                modifier = Modifier.size(24.dp),
            )
            Text(
                text = label,
                style = FlowTypography.labelMedium.withColor(textColor),
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}

@Composable
fun NavRail(
    selectedIndex: Int,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val tokens = LocalFlowTokens.current

    val items = listOf(
        NavItem(0, "Folders", Icons.Default.Folder),
        NavItem(1, "Tags", Icons.Default.Label),
        NavItem(2, "Search", Icons.Default.Search),
    )

    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(tokens.bgCard),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        ) {
            items(items) { item ->
                NavRailItem(
                    icon = item.icon,
                    label = item.label,
                    selected = item.id == selectedIndex,
                    onClick = { onItemClick(item.id) },
                )
            }
        }
    }
}

private data class NavItem(
    val id: Int,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

@Composable
fun PlusIcon() = Icon(
    imageVector = Icons.Default.Add,
    contentDescription = "Add",
    modifier = Modifier.size(20.dp),
)

@Composable
fun ArrowBackIcon() = Icon(
    imageVector = Icons.Default.ArrowBack,
    contentDescription = "Back",
    modifier = Modifier.size(20.dp),
)

@Composable
fun MenuIcon() = Icon(
    imageVector = Icons.Default.Menu,
    contentDescription = "Menu",
    modifier = Modifier.size(24.dp),
)

@Composable
fun MoreVertIcon() = Icon(
    imageVector = Icons.Default.MoreVert,
    contentDescription = "More options",
    modifier = Modifier.size(24.dp),
)

@Composable
fun DocumentIcon() = Icon(
    imageVector = Icons.Default.Description,
    contentDescription = "Document",
    modifier = Modifier.size(20.dp),
)

@Composable
fun PersonIcon() = Icon(
    imageVector = Icons.Default.Person,
    contentDescription = "Person",
    modifier = Modifier.size(24.dp),
)

@Composable
fun FolderIcon() = Icon(
    imageVector = Icons.Default.Folder,
    contentDescription = "Folder",
    modifier = Modifier.size(24.dp),
)
