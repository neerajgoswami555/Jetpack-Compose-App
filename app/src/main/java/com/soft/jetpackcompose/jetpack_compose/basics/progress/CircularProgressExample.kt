package com.soft.jetpackcompose.jetpack_compose.basics.progress

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// Circular progress: spinning (indeterminate) when you don't know how long, or filled to a value (determinate).
@Preview(showBackground = true)
@Composable
fun CircularProgressExample() {
    var progress by remember { mutableFloatStateOf(0.6f) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Indeterminate (spinning)", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) {
            CircularProgressIndicator()
            CircularProgressIndicator(color = Color(0xFFE53935), strokeWidth = 6.dp, modifier = Modifier.size(64.dp))
            CircularProgressIndicator(color = Color(0xFF43A047), strokeWidth = 2.dp, modifier = Modifier.size(24.dp))
        }

        Text("Determinate (drag the slider)", style = MaterialTheme.typography.titleMedium)
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.size(96.dp),
                strokeWidth = 8.dp
            )
            Text("${(progress * 100).roundToInt()}%", style = MaterialTheme.typography.titleLarge)
        }
        Slider(value = progress, onValueChange = { progress = it })
    }
}
