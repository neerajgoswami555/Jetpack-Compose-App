package com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Canvas gives you a DrawScope: draw anything with pixels. size = the canvas size in px.
// Positions are in pixels from the top-left corner, so here they are written as fractions of the width/height.
@Preview(showBackground = true)
@Composable
fun CanvasShapesExample() {
    Canvas(modifier = Modifier.fillMaxWidth().height(520.dp).padding(16.dp)) {
        val w = size.width
        val h = size.height

        drawRect(Color(0xFFE3F2FD), size = size)                                   // background
        drawRect(Color(0xFF0A66B0), topLeft = Offset(0f, 0f), size = Size(w * 0.4f, h * 0.18f))
        drawRoundRect(
            Color(0xFF43A047), topLeft = Offset(w * 0.5f, 0f),
            size = Size(w * 0.5f, h * 0.18f), cornerRadius = CornerRadius(40f)
        )
        drawCircle(Color(0xFFE53935), radius = w * 0.14f, center = Offset(w * 0.2f, h * 0.38f))
        drawCircle(                                                                  // gradient circle
            brush = Brush.radialGradient(listOf(Color(0xFFFFEB3B), Color(0xFFFF6F00)), center = Offset(w * 0.65f, h * 0.38f), radius = w * 0.16f),
            radius = w * 0.16f, center = Offset(w * 0.65f, h * 0.38f)
        )
        drawOval(Color(0xFF8E24AA), topLeft = Offset(0f, h * 0.55f), size = Size(w * 0.45f, h * 0.15f))
        drawArc(                                                                     // pie slice
            color = Color(0xFF00897B), startAngle = -30f, sweepAngle = 240f, useCenter = true,
            topLeft = Offset(w * 0.55f, h * 0.52f), size = Size(w * 0.4f, w * 0.4f)
        )
        drawArc(                                                                     // arc outline
            color = Color(0xFF263238), startAngle = 0f, sweepAngle = 270f, useCenter = false,
            topLeft = Offset(w * 0.05f, h * 0.72f), size = Size(w * 0.3f, w * 0.3f),
            style = Stroke(width = 14f, cap = StrokeCap.Round)
        )
        drawLine(                                                                    // gradient line
            brush = Brush.horizontalGradient(listOf(Color.Red, Color.Blue)),
            start = Offset(0f, h * 0.97f), end = Offset(w, h * 0.97f), strokeWidth = 12f, cap = StrokeCap.Round
        )
    }
}
