package com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Canvas animation = animate a number, and DRAW using it. The Canvas redraws every frame without recomposing,
// because the animated value is read inside the draw lambda.
// Here two numbers are animated at once: the rotation, and the length (sweep) of the arc.
@Preview(showBackground = true)
@Composable
fun SpinningLoaderExample() {
    val transition = rememberInfiniteTransition(label = "loader")
    val rotation by transition.animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing)), label = "rotation"
    )
    val sweep by transition.animateFloat(
        initialValue = 30f, targetValue = 270f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "sweep"
    )
    val color = MaterialTheme.colorScheme.primary
    val track = MaterialTheme.colorScheme.primaryContainer

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)
    ) {
        Canvas(modifier = Modifier.size(120.dp)) {
            val stroke = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            val inset = stroke.width / 2
            val arcSize = Size(size.width - stroke.width, size.height - stroke.width)
            drawArc(track, 0f, 360f, useCenter = false, topLeft = Offset(inset, inset), size = arcSize, style = stroke)
            drawArc(color, rotation, sweep, useCenter = false, topLeft = Offset(inset, inset), size = arcSize, style = stroke)
        }
        Text("Rotation and sweep animate together")
    }
}
