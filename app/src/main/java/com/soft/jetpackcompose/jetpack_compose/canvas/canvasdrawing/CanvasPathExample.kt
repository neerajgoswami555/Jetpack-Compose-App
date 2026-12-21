package com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Path = a free-form outline: moveTo (lift the pen), lineTo (straight), cubicTo (curve), close.
// You can fill it or stroke it, and a PathEffect can make the stroke dashed.
private fun starPath(cx: Float, cy: Float, outer: Float, inner: Float): Path {
    val path = Path()
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) outer else inner
        val a = PI / 5 * i - PI / 2
        val x = cx + (r * cos(a)).toFloat()
        val y = cy + (r * sin(a)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

@Preview(showBackground = true)
@Composable
fun CanvasPathExample() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Star: lineTo + close", style = MaterialTheme.typography.titleMedium)
        Canvas(modifier = Modifier.fillMaxWidth().height(180.dp)) {
            val star = starPath(size.width * 0.25f, size.height / 2, size.height * 0.48f, size.height * 0.2f)
            drawPath(star, Color(0xFFFFB300))                                        // filled
            val star2 = starPath(size.width * 0.7f, size.height / 2, size.height * 0.48f, size.height * 0.2f)
            drawPath(star2, Color(0xFFE65100), style = Stroke(width = 8f, join = StrokeJoin.Round)) // outline only
        }

        Text("Wave: cubicTo (curve)", style = MaterialTheme.typography.titleMedium)
        Canvas(modifier = Modifier.fillMaxWidth().height(140.dp)) {
            val w = size.width
            val h = size.height
            val wave = Path().apply {
                moveTo(0f, h / 2)
                cubicTo(w * 0.15f, 0f, w * 0.35f, 0f, w * 0.5f, h / 2)
                cubicTo(w * 0.65f, h, w * 0.85f, h, w, h / 2)
            }
            drawPath(wave, Color(0xFF0A66B0), style = Stroke(width = 12f, cap = StrokeCap.Round))
        }

        Text("Dashed stroke: PathEffect", style = MaterialTheme.typography.titleMedium)
        Canvas(modifier = Modifier.fillMaxWidth().height(60.dp)) {
            val line = Path().apply { moveTo(0f, size.height / 2); lineTo(size.width, size.height / 2) }
            drawPath(
                line, Color(0xFF43A047),
                style = Stroke(width = 10f, cap = StrokeCap.Round, pathEffect = PathEffect.dashPathEffect(floatArrayOf(40f, 30f)))
            )
        }
    }
}
