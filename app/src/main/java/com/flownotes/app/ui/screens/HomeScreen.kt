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
import androidx.compose.foundation.lazy.LazyGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Companion.Expanded
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.flownotes.app.theme.FlowSpacing
import com.flownotes.app.theme.FlowTokens
import com.flownotes.app.theme.FlowTypography
import com.flownotes.app.theme.LocalFlowTokens
import com.flownotes.app.theme.LocalFlowType
import com.flownotes.app.ui.components.FileRow
import com.flownotes.app.ui.components.FolderCard
import com.flownotes.app.ui.components.PlusIcon
import androidx.compose.material.icons.Icons

@Composable
fun HomeScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    onFolderClick: (String) -> Unit = {},
    onFileClick: (String) -> Unit = {},
    onNewNote: () -> Unit = {},
) {
    val isTablet = windowWidthSizeClass == Expanded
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
                text = "Knowledge Base",
                style = type.display.withColor(tokens.fgPrimary),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "• General Knowledge",
                style = type.bodyMedium.withColor(tokens.fgSecondary),
            )
        }

        if (isTablet) {
            SectionHeader(title = "Folders", subtitle = "10 folders")
            FolderGrid(onFolderClick = onFolderClick)
            Spacer(modifier = Modifier.height(FlowSpacing.lg))
        }

        SectionHeader(title = "Files", subtitle = "All notes")
        FileList(onFileClick = onFileClick)

        if (!isTablet) {
            NewNoteButton(onNewNote = onNewNote)
        }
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
private fun FolderGrid(onFolderClick: (String) -> Unit) {
    val folders = listOf(
        FolderItem("General Knowledge", "10", listOf(Icons.Default.Description, Icons.Default.Person)),
        FolderItem("Onboarding", "15", listOf(Icons.Default.Description, Icons.Default.Description, Icons.Default.Description)),
        FolderItem("Integrations", "5", listOf(Icons.Default.Description, Icons.Default.Person)),
        FolderItem("Documents", "10", listOf(Icons.Default.Description, Icons.Default.Person)),
    )

    LazyGrid(
        modifier = Modifier.fillMaxWidth(),
        columns = GridCells.Fixed(256.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(folders) { folder ->
            FolderCard(
                name = folder.name,
                fileCount = "${folder.fileCount} Files",
                badgeIcons = folder.badges,
                onClick = { onFolderClick(folder.name) },
            )
        }
    }
}

@Composable
private fun FileList(onFileClick: (String) -> Unit) {
    val files = listOf(
        FileItem("Onboarding-Guide.pdf", "kevin@mail.com", Color(0xFF4CAF50), "K"),
        FileItem("Product-Roadmap.docx", "antonwe@gmail.com", Color(0xFF2196F3), "A"),
        FileItem("Q3-Review.pdf", "sarah@mail.com", Color(0xFF9C27B0), "S"),
        FileItem("Budget-2026.xlsx", "marcus@mail.com", Color(0xFFFF5722), "M"),
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
    ) {
        items(files) { file ->
            FileRow(
                name = file.name,
                addedBy = file.addedBy,
                avatarColor = file.avatarColor,
                avatarLetter = file.letter,
                onClick = { onFileClick(file.name) },
            )
            Divider()
        }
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

@Composable
private fun NewNoteButton(onNewNote: () -> Unit) {
    val tokens = LocalFlowTokens.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 32.dp),
        horizontalArrangement = Arrangement.End,
    ) {
        Button(
            onClick = onNewNote,
            colors = ButtonDefaults.buttonColors(
                containerColor = tokens.accent,
                contentColor = Color.White,
            ),
            shape = RoundedCornerShape(12.dp),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                PlusIcon()
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "New Note",
                    style = androidx.compose.material3.MaterialTheme.typography.labelLarge.withColor(
                        Color.White,
                    ).copy(fontWeight = FontWeight.Medium),
                )
            }
        }
    }
}

private data class FolderItem(
    val name: String,
    val fileCount: String,
    val badges: List<androidx.compose.ui.graphics.vector.ImageVector>,
)

private data class FileItem(
    val name: String,
    val addedBy: String,
    val avatarColor: Color,
    val letter: String,
)
