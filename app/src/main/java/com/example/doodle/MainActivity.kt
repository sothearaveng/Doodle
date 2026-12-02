package com.example.doodle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.doodle.ui.theme.DoodleTheme

// The app starts here. It shows DoodleScreen inside the app's theme.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DoodleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DoodleScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// The whole screen: the tool panel on top and the drawing area below.
@Composable
fun DoodleScreen(modifier: Modifier = Modifier) {
    // When any of these change, Compose redraws the screen by itself.
    val lines = remember { mutableStateListOf<Line>() }      // lines on the canvas
    val undoneLines = remember {mutableStateListOf<Line>()} // lines deleted on undo
    var brushColor by remember { mutableStateOf(Color.Black) }
    var brushSize by remember { mutableFloatStateOf(10f) }
    var mirrorOn by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {
        ToolPanel(
            brushSize = brushSize,
            onSizeChange = { newSize -> brushSize = newSize },
            brushColor = brushColor,
            onColorChange = { newColor -> brushColor = newColor },
            mirrorOn = mirrorOn,
            onMirrorClick = { mirrorOn = !mirrorOn }, // switch on/off
            canUndo = lines.isNotEmpty(),
            canRedo =undoneLines.isNotEmpty(),
            // Undo: move the newest line from "lines" to "undoneLines"
            onUndo = {undoneLines.add(lines.removeAt(lines.lastIndex))},
            // Redo: move it back
            onRedo = {lines.add(undoneLines.removeAt(undoneLines.lastIndex))},
            onClear = {
                lines.clear() // remove every line
                undoneLines.clear()
            }
        )

        DrawingCanvas(
            lines = lines,
            showMirrorGuide = mirrorOn,
            // Finger touches down: start a new line with the current brush.
            onDrawStart = { point ->
                val newLine = Line(brushColor, brushSize, mirrorOn)
                newLine.points.add(point)
                lines.add(newLine)
                undoneLines.clear() // after drawing, the old Redo steps stop applying
            },
            // Finger moves: add the new point to the newest line.
            onDrawMove = { point -> lines.lastOrNull()?.points?.add(point) },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f) // the canvas fills all the space under the tool panel
        )
    }
}
