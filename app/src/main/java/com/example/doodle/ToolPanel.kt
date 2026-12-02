package com.example.doodle

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// The brush colors selection
val colorChoices = listOf(
    Color.Black,
    Color.Red,
    Color(0xFFFF9800), // orange
    Color(0xFF4CAF50), // green
    Color.Blue,
    Color(0xFF9C27B0)  // purple
)

// Brush size and color
@Composable
fun ToolPanel(
    brushSize: Float,
    onSizeChange: (Float) -> Unit,
    brushColor: Color,
    onColorChange: (Color) -> Unit,
    mirrorOn: Boolean,
    onMirrorClick: () -> Unit,
    canUndo: Boolean,
    canRedo: Boolean,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onClear: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Row 1: brush size slider
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Size: ${brushSize.toInt()}", modifier = Modifier.width(72.dp))
            Slider(
                value = brushSize,
                onValueChange = onSizeChange,
                valueRange = 2f..50f,
                modifier = Modifier.weight(1f)
            )
        }

        // Row 2: one round button per color. The chosen color gets a grey ring
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (color in colorChoices) {
                val ringWidth = if (color == brushColor) 4.dp else 0.dp
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(ringWidth, Color.Gray, CircleShape)
                        .clickable { onColorChange(color) }
                )
            }
        }

        // Row 3: action buttons
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            val smallPadding = PaddingValues(horizontal = 4.dp)
            Button(onClick = onUndo, enabled = canUndo, contentPadding = smallPadding,
                modifier = Modifier.weight(1f)) {Text("Undo")}
            Button(onClick = onRedo, enabled = canRedo, contentPadding = smallPadding,
                modifier = Modifier.weight(1f)) {Text("Redo")}
            Button(onClick = onMirrorClick, contentPadding = smallPadding,
                modifier = Modifier.weight(1f)) { Text(if (mirrorOn) "Mirror ✓" else "Mirror") }
            Button(onClick = onClear, contentPadding = smallPadding,
                modifier = Modifier.weight(1f)) { Text("Clear") }
        }
    }
}
