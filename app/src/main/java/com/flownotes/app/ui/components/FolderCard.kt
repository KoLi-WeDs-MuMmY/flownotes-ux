package com.flownotes.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.flownotes.app.theme.FlowSpacing
import com.flownotes.app.theme.FlowShapes
import com.flownotes.app.theme.FlowTokens
import com.flownotes.app.theme.FlowTypography
import com.flownotes.app.theme.LocalFlowTokens
import com.flownotes.app.theme.LocalFlowType

@Composable
fun FolderCard(
    name: String,
    fileCount: String,
    badgeIcons: List<ImageVector>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current
    val shapes = FlowShapes

    Card(
        modifier = modifier
            .width(180.dp)
            .height(220.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = tokens.bgCard,
        ),
        shape = shapes.folderCard,
        elevation = CardDefaults.elevatedCardElevation(2.dp),
        border = BorderStroke(1.dp, tokens.border),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            FolderGraphic(
                badgeIcons = badgeIcons,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
            )

            Text(
                text = name,
                style = type.titleLarge.withColor(tokens.fgPrimary),
                maxLines = 2,
                overflow = androidx.compose.foundation.layout.Overflow.Ellipsis,
            )

            Text(
                text = fileCount,
                style = type.bodyMedium.withColor(tokens.fgSecondary),
            )
        }
    }
}

@Composable
private fun FolderGraphic(
    badgeIcons: List<ImageVector>,
    modifier: Modifier = Modifier,
) {
    val tokens = LocalFlowTokens.current
    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .background(Color(0xFF7E8793))
            .clip(RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.BottomCenter,
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .size(56.dp, 20.dp)
                .background(Color(0xFF5E6770))
                .clip(RoundedCornerShape(4.dp)),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            badgeIcons.take(3).forEach { icon ->
                BadgeChip(icon)
            }
        }
    }
}

@Composable
private fun BadgeChip(icon: ImageVector) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .size(24.dp)
            .background(Color.White)
            .clip(RoundedCornerShape(6.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(14.dp),
        )
    }
}
