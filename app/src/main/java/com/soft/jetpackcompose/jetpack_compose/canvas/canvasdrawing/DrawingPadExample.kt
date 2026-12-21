package com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Canvas + drag gestures = a tiny paint app. Each line is a list of points that is turned into a Path while drawing.
// The points live in state lists, so every new point makes the Canvas redraw.
private class Line(val points: List<Offset>, val color: Color)

private fun DrawScope.drawLinePoints(points: List<Offset>, color: Color) {
    if (points.isEmpty()) return
    if (points.size == 1) { drawCircle(color, radius = 7f, center = points[0]); return }
    val path = Path().apply {
        moveTo(points[0].x, points[0].y)
        for (i in 1 until points.size) lineTo(points[i].x, points[i].y)
    }
    drawPath(path, color, style = Stroke(width = 14f, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

@Preview(showBackground = true)
@Composable
fun DrawingPadExample() {
    val colors = listOf(Color(0xFF263238), Color(0xFFE53935), Color(0xFF43A047), Color(0xFF0A66B0), Color(0xFFFFB300))
    var color by remember { mutableStateOf(colors[0]) }
    val lines = remember { mutableStateListOf<Line>() }
    val current = remember { mutableStateListOf<Offset>() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            colors.forEach { c ->
                Box(
                    Modifier.size(36.dp).clip(CircleShape).background(c)
                        .border(if (c == color) 4.dp else 0.dp, Color(0xFF9E9E9E), CircleShape)
                        .androidxClick { color = c }
                )
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(onClick = { lines.clear(); current.clear() }) { Text("Clear") }
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .border(2.dp, Color(0xFFBDBDBD), RoundedCornerShape(16.dp))
                .pointerInput(color) {
                    detectDragGestures(
                        onDragStart = { start -> current.clear(); current.add(start) },
                        onDrag = { change, _ -> change.consume(); current.add(change.position) },
                        onDragEnd = { lines.add(Line(current.toList(), color)); current.clear() },
                        onDragCancel = { current.clear() }
                    )
                }
        ) {
            lines.forEach { drawLinePoints(it.points, it.color) }
            drawLinePoints(current.toList(), color)
        }
        Text("Draw with your finger", style = MaterialTheme.typography.bodyMedium)
    }
}

private fun Modifier.androidxClick(onClick: () -> Unit): Modifier =
    this.then(Modifier.clickable(onClick = onClick))
