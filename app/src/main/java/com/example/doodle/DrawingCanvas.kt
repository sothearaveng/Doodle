package com.example.doodle

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput

// One line the user drew should have color, thickness, and points that the finger passed through
class Line(val color: Color, val width: Float) {
    val points = mutableStateListOf<Offset>()
}

// The white drawing area
@Composable
fun DrawingCanvas(
    lines: List<Line>,
    onDrawStart: (Offset) -> Unit,
    onDrawMove: (Offset) -> Unit,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .clipToBounds()              // not allowed to draw outside the white area
            .background(Color.White)
            .pointerInput(Unit) {         // Waiting for input for finger drags
                detectDragGestures(
                    onDragStart = { point -> onDrawStart(point) },
                    onDrag = { change, _ ->
                        change.consume()
                        onDrawMove(change.position)
                    }
                )
            }
    ) {
        // Draw every line made and stay recorded
        for (line in lines) {
            drawOneLine(line)
        }
    }
}

// Draws one line connecting all of its points
private fun DrawScope.drawOneLine(line: Line) {
    if (line.points.isEmpty()) return

    val path = Path()
    path.moveTo(line.points[0].x, line.points[0].y)
    for (point in line.points) {
        path.lineTo(point.x, point.y)
    }

    drawPath(
        path = path,
        color = line.color,
        style = Stroke(width = line.width, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

