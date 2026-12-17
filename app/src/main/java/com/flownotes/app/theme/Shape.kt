package com.flownotes.app.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

data class FlowShapesData(
    val folderCard: RoundedCornerShape,
    val fileRow: RoundedCornerShape,
    val button: RoundedCornerShape,
    val chip: RoundedCornerShape,
    val dialog: RoundedCornerShape,
    val avatar: RoundedCornerShape,
)

val FlowShapes = FlowShapesData(
    folderCard = RoundedCornerShape(16.dp),
    fileRow = RoundedCornerShape(12.dp),
    button = RoundedCornerShape(12.dp),
    chip = RoundedCornerShape(8.dp),
    dialog = RoundedCornerShape(20.dp),
    avatar = RoundedCornerShape(20.dp),
)
