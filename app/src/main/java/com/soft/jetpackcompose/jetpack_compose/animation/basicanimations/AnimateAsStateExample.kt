package com.soft.jetpackcompose.jetpack_compose.animation.basicanimations

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// animate*AsState: change a state value and Compose animates smoothly to the new one.
// Colour, size, corner radius and rotation all animate from the single Boolean "on".
@Preview(showBackground = true)
@Composable
fun AnimateAsStateExample() {
    var on by remember { mutableStateOf(false) }

    val color by animateColorAsState(
        targetValue = if (on) Color(0xFFE53935) else Color(0xFF0A66B0),
        animationSpec = tween(durationMillis = 600),
        label = "color"
    )
    val size by animateDpAsState(
        targetValue = if (on) 200.dp else 100.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy), // bouncy
        label = "size"
    )
    val corner by animateDpAsState(if (on) 100.dp else 8.dp, label = "corner")
    val rotation by animateFloatAsState(if (on) 180f else 0f, tween(600), label = "rotation")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .rotate(rotation)
                .clip(RoundedCornerShape(corner))
                .background(color)
                .clickable { on = !on },
            contentAlignment = Alignment.Center
        ) {
            Text("Tap me", color = Color.White)
        }

        Button(onClick = { on = !on }) { Text(if (on) "Animate back" else "Animate") }
    }
}
