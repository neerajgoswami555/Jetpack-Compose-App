package com.soft.jetpackcompose.jetpack_compose.animation.basicanimations

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.LinearEasing
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// rememberInfiniteTransition: animations that never stop (loading icons, pulsing hearts, attention hints).
@Preview(showBackground = true)
@Composable
fun InfiniteTransitionExample() {
    val transition = rememberInfiniteTransition(label = "loop")

    // 1.0 -> 1.4 -> 1.0 ... (Reverse mode plays the animation backwards each time)
    val pulse by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1.4f,
        animationSpec = infiniteRepeatable(tween(700, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse"
    )
    // 0 -> 360 degrees, then again from 0 (Restart mode)
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1500, easing = LinearEasing), RepeatMode.Restart),
        label = "angle"
    )
    val blink by transition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "blink"
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(48.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Filled.Favorite, contentDescription = "Pulsing heart",
            modifier = Modifier.size(64.dp).scale(pulse), tint = Color(0xFFE53935)
        )
        Icon(
            Icons.Filled.Refresh, contentDescription = "Spinning icon",
            modifier = Modifier.size(64.dp).rotate(angle), tint = Color(0xFF0A66B0)
        )
        Text("Blinking text", modifier = Modifier.alpha(blink), color = Color(0xFF43A047))
    }
}
