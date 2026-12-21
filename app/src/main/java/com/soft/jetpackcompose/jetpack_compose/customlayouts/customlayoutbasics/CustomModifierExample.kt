package com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// You can write your own Modifier as an extension function.
// 1) layout { }: change how a single element is measured and placed.
//    This one is the famous "first baseline to top": padding counted from the text baseline, not the text box.
private fun Modifier.firstBaselineToTop(firstBaselineToTop: Dp) = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val baseline = placeable[FirstBaseline]
    val y = firstBaselineToTop.roundToPx() - baseline
    layout(placeable.width, placeable.height + y) { placeable.placeRelative(0, y) }
}

// 2) drawBehind { }: draw something under the content, here a wavy-free simple underline.
private fun Modifier.underline(color: Color, thickness: Dp = 3.dp) = drawBehind {
    val strokeWidth = thickness.toPx()
    val y = size.height - strokeWidth / 2
    drawLine(color, Offset(0f, y), Offset(size.width, y), strokeWidth)
}

@Preview(showBackground = true)
@Composable
fun CustomModifierExample() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Text("firstBaselineToTop", style = MaterialTheme.typography.titleMedium)
        Text("Normal padding(top = 32.dp)", modifier = Modifier.background(Color(0xFFE3F2FD)).padding(top = 32.dp))
        Text("firstBaselineToTop(32.dp)", modifier = Modifier.background(Color(0xFFE8F5E9)).firstBaselineToTop(32.dp))
        Text("The second box puts the TEXT BASELINE exactly 32dp from the top, which is what designers measure.", style = MaterialTheme.typography.bodySmall)

        Text("underline modifier", style = MaterialTheme.typography.titleMedium)
        Text("Underlined with drawBehind", modifier = Modifier.underline(Color(0xFF0A66B0)).padding(bottom = 6.dp))
        Text("Thicker and red", modifier = Modifier.underline(Color(0xFFC62828), 6.dp).padding(bottom = 10.dp))
    }
}
