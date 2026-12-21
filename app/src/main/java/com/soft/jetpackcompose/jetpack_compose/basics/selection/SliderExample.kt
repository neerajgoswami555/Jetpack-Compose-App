package com.soft.jetpackcompose.jetpack_compose.basics.selection

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// Slider: pick a number from a range. "steps" makes it jump between fixed values.
@Preview(showBackground = true)
@Composable
fun SliderExample() {
    var volume by remember { mutableFloatStateOf(40f) }
    var rating by remember { mutableFloatStateOf(3f) }

    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)) {
        Text("Volume: ${volume.roundToInt()}", style = MaterialTheme.typography.titleMedium)
        Slider(
            value = volume,
            onValueChange = { volume = it },
            valueRange = 0f..100f
        )

        Text("Rating: ${rating.roundToInt()} / 5", style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 24.dp))
        Slider(
            value = rating,
            onValueChange = { rating = it },
            valueRange = 1f..5f,
            steps = 3 // 1, 2, 3, 4, 5
        )
    }
}
