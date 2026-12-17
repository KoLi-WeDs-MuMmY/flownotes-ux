package com.flownotes.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
fun FileRow(
    name: String,
    addedBy: String,
    avatarColor: Color = Color(0xFF3B82F6),
    avatarLetter: String = "A",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        color = if (isSelected) tokens.accentContainer else Color.Unspecified,
        shape = RoundedCornerShape(12.dp),
        border = if (isSelected) BorderStroke(1.dp, tokens.borderFocus)
        else BorderStroke(0.dp, Color.Unspecified),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.Description,
                contentDescription = "File",
                tint = tokens.fgTertiary,
                modifier = Modifier.size(20.dp),
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = name,
                    style = type.titleMedium.withColor(tokens.fgPrimary),
                    maxLines = 1,
                    overflow = androidx.compose.foundation.layout.Overflow.Ellipsis,
                )
            }

            Column(
                modifier = Modifier
                    .padding(start = 24.dp)
                    .weight(1f),
                horizontalAlignment = Alignment.End,
            ) {
                Text(
                    text = addedBy,
                    style = type.bodyMedium.withColor(tokens.fgSecondary),
                    maxLines = 1,
                    overflow = androidx.compose.foundation.layout.Overflow.Ellipsis,
                )
            }
        }
    }
}
