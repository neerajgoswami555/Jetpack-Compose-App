package com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// Layout { measurables, constraints -> ... } is how Row, Column and Box are built.
// 1) measure every child, 2) decide your own size, 3) place each child.
// Here: a "staircase" where every child is shifted right by a step.
@Composable
private fun Staircase(modifier: Modifier = Modifier, step: Dp = 32.dp, gap: Dp = 8.dp, content: @Composable () -> Unit) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val stepPx = step.roundToPx()
        val gapPx = gap.roundToPx()
        val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }

        val width = (placeables.mapIndexed { i, p -> p.width + i * stepPx }.maxOrNull() ?: 0)
            .coerceIn(constraints.minWidth, constraints.maxWidth)
        val height = (placeables.sumOf { it.height } + gapPx * (placeables.size - 1).coerceAtLeast(0))
            .coerceIn(constraints.minHeight, constraints.maxHeight)

        layout(width, height) {
            var y = 0
            placeables.forEachIndexed { i, p ->
                p.placeRelative(x = i * stepPx, y = y)
                y += p.height + gapPx
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CustomLayoutExample() {
    val colors = listOf(Color(0xFF0A66B0), Color(0xFF2E7D32), Color(0xFFE65100), Color(0xFF8E24AA), Color(0xFFC62828))

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("A custom Staircase layout", style = MaterialTheme.typography.titleLarge)
        Staircase(step = 36.dp) {
            colors.forEachIndexed { i, c ->
                Text(
                    "Step ${i + 1}",
                    color = Color.White,
                    modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(c).padding(horizontal = 24.dp, vertical = 12.dp)
                )
            }
        }
        Text("Staircase measures each child, adds up its own size, then places child i at x = i * step.", style = MaterialTheme.typography.bodySmall)
    }
}
