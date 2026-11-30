package com.example.doodle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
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

// The whole screen. For now it is just the drawing area.
@Composable
fun DoodleScreen(modifier: Modifier = Modifier) {
    // The app's memory: every line on the canvas.
    // When this list changes, Compose redraws the screen by itself.
    val lines = remember { mutableStateListOf<Line>() }

    DrawingCanvas(
        lines = lines,
        // Finger touches down: start a new black line, 10 pixels thick.
        onDrawStart = { point ->
            val newLine = Line(Color.Black, 10f)
            newLine.points.add(point)
            lines.add(newLine)
        },
        // Finger moves: add the new point to the newest line.
        onDrawMove = { point -> lines.lastOrNull()?.points?.add(point) },
        modifier = modifier.fillMaxSize()
    )
}
