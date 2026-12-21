package com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// BoxWithConstraints tells you how much space the PARENT gives this part of the UI (not the whole screen).
// That makes a component adapt to wherever it is placed. Drag the slider to shrink the area and see it switch.
@Preview(showBackground = true)
@Composable
fun BoxWithConstraintsExample() {
    var fraction by remember { mutableFloatStateOf(1f) }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Available width: ${(fraction * 100).toInt()}% of the screen")
        Slider(value = fraction, onValueChange = { fraction = it }, valueRange = 0.3f..1f)

        BoxWithConstraints(modifier = Modifier.fillMaxWidth(fraction)) {
            if (maxWidth < 360.dp) {
                // narrow: stack vertically
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Panel("Picture", Color(0xFF0A66B0))
                    Panel("Details", Color(0xFF2E7D32))
                }
            } else {
                // wide: side by side
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Panel("Picture", Color(0xFF0A66B0), Modifier.weight(1f))
                    Panel("Details", Color(0xFF2E7D32), Modifier.weight(1f))
                }
            }
        }
        Text("Below 360dp the panels stack, otherwise they sit side by side.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun Panel(label: String, color: Color, modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .fillMaxWidth()
            .height(90.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(color),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) { Text(label, color = Color.White) }
}
