package com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation

import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// keyframes lets ONE animation have different timing and easing in each part.
// Falling uses FastOutLinearInEasing (starts slow, speeds up, like gravity); rising uses LinearOutSlowInEasing.
// The ball is squashed a little when it reaches the floor, using a second animated value.
@Preview(showBackground = true)
@Composable
fun BouncingBallExample() {
    val transition = rememberInfiniteTransition(label = "ball")
    val height by transition.animateFloat(
        initialValue = 0f, targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1000
                0f at 0 using FastOutLinearInEasing        // top: start falling
                1f at 450 using LinearOutSlowInEasing      // floor: start rising
                0f at 1000
            },
            repeatMode = RepeatMode.Restart
        ), label = "height"
    )

    Canvas(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        val radius = 28.dp.toPx()
        val floorY = size.height - 8.dp.toPx()
        val travel = floorY - 2 * radius
        val cx = size.width / 2

        // squash: the closer to the floor, the wider and flatter
        val squash = ((height - 0.9f).coerceAtLeast(0f)) * 10f      // 0..1 only near the floor
        val rx = radius * (1f + 0.35f * squash)
        val ry = radius * (1f - 0.30f * squash)
        val centerY = floorY - ry - (1f - height) * travel

        // shadow gets bigger and darker when the ball is near
        drawOval(
            Color.Black.copy(alpha = 0.10f + 0.20f * height),
            topLeft = Offset(cx - rx * (0.6f + 0.6f * height), floorY - 4.dp.toPx()),
            size = Size(2 * rx * (0.6f + 0.6f * height), 8.dp.toPx())
        )
        drawLine(Color.Gray, Offset(0f, floorY + 4.dp.toPx()), Offset(size.width, floorY + 4.dp.toPx()), 3.dp.toPx())
        drawOval(Color(0xFFE53935), topLeft = Offset(cx - rx, centerY - ry), size = Size(2 * rx, 2 * ry))
    }
}
