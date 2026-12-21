package com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.time.LocalTime

// A live analog clock. rotate(angle, pivot) { ... } turns the drawing around a point,
// so every hand is simply "a line pointing up", rotated to the right angle.
private fun DrawScope.hand(angle: Float, length: Float, width: Float, color: Color) {
    rotate(degrees = angle, pivot = center) {
        drawLine(color, start = center, end = Offset(center.x, center.y - length), strokeWidth = width, cap = StrokeCap.Round)
    }
}

@Preview(showBackground = true)
@Composable
fun CanvasClockExample() {
    var now by remember { mutableStateOf(LocalTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            now = LocalTime.now()
            delay(1000)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)
    ) {
        Canvas(modifier = Modifier.size(300.dp)) {
            val r = size.minDimension / 2
            drawCircle(Color.White, radius = r)
            drawCircle(Color(0xFF263238), radius = r, style = Stroke(width = 10f))
            for (i in 0 until 12) {                                                  // 12 hour ticks
                rotate(degrees = i * 30f, pivot = center) {
                    drawLine(Color(0xFF263238), Offset(center.x, center.y - r + 10f), Offset(center.x, center.y - r + 40f), strokeWidth = 8f, cap = StrokeCap.Round)
                }
            }
            val second = now.second * 6f
            val minute = now.minute * 6f + now.second * 0.1f
            val hour = (now.hour % 12) * 30f + now.minute * 0.5f
            hand(hour, r * 0.5f, 16f, Color(0xFF263238))
            hand(minute, r * 0.75f, 10f, Color(0xFF0A66B0))
            hand(second, r * 0.85f, 4f, Color(0xFFE53935))
            drawCircle(Color(0xFFE53935), radius = 14f)
        }
        Text(
            "%02d:%02d:%02d".format(now.hour, now.minute, now.second),
            style = MaterialTheme.typography.headlineMedium
        )
    }
}
