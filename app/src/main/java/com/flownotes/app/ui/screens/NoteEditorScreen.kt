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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Companion.Expanded
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.flownotes.app.theme.FlowSpacing
import com.flownotes.app.theme.FlowTokens
import com.flownotes.app.theme.FlowTypography
import com.flownotes.app.theme.LocalFlowTokens
import com.flownotes.app.theme.LocalFlowType
import androidx.compose.material.icons.Icons
import androidx.compose.material3.BasicTextField

@Composable
fun NoteEditorScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    noteTitle: String = "Untitled",
    onTitleChange: (String) -> Unit = {},
    onContentChange: (String) -> Unit = {},
) {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current
    val isTablet = windowWidthSizeClass == Expanded

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(if (isTablet) 24.dp else 16.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = tokens.fgSecondary,
                    modifier = Modifier.size(20.dp),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f),
            ) {
                BasicTextField(
                    value = noteTitle,
                    onValueChange = onTitleChange,
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = type.display.withColor(tokens.fgPrimary).copy(fontWeight = FontWeight.Bold),
                    decoration = {
                        androidx.compose.material3.BasicTextFieldDecorationBox(
                            placeholder = {
                                if (noteTitle.isEmpty()) {
                                    Text(
                                        text = "Untitled",
                                        style = type.display.withColor(tokens.fgTertiary),
                                    )
                                }
                            },
                            containerColor = Color.Unspecified,
                            innerTextField = { innerValue ->
                                androidx.compose.material3.BasicTextField(
                                    value = innerValue,
                                    onValueChange = {},
                                    modifier = Modifier.fillMaxWidth(),
                                    textStyle = type.display.withColor(tokens.fgPrimary),
                                )
                            },
                        )
                    },
                )
            }
        }

        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(tokens.border),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp),
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = onContentChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .height(400.dp),
                placeholder = { Text(text = "Start writing…", style = type.bodyLarge.withColor(tokens.fgTertiary)) },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color.Unspecified,
                    focusedContainerColor = Color.Unspecified,
                    unfocusedContainerColor = Color.Unspecified,
                ),
                textStyle = type.bodyLarge.withColor(tokens.fgPrimary),
                singleLine = false,
                maxLines = Int.MAX_VALUE,
            )
        }

        if (isTablet) {
            Spacer(modifier = Modifier.height(16.dp))
            EditorMetadata()
        }
    }
}

@Composable
private fun EditorMetadata() {
    val tokens = LocalFlowTokens.current
    val type = LocalFlowType.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
    ) {
        Text(
            text = "Details",
            style = type.heading.withColor(tokens.fgPrimary),
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = tokens.fgTertiary,
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "You",
                style = type.bodyMedium.withColor(tokens.fgSecondary),
            )
        }
    }
}

private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier = modifier)
}
