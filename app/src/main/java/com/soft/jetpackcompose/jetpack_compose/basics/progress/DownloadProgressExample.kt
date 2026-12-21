package com.soft.jetpackcompose.jetpack_compose.basics.progress

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

// A fake download: a coroutine updates the state every 100 ms, animateFloatAsState smooths the bar.
@Preview(showBackground = true)
@Composable
fun DownloadProgressExample() {
    var target by remember { mutableStateOf(0f) }
    var running by remember { mutableStateOf(false) }
    val animated by animateFloatAsState(
        targetValue = target,
        animationSpec = tween(durationMillis = 300),
        label = "download"
    )

    // runs whenever `running` changes; when it becomes true it counts up to 100%
    LaunchedEffect(running) {
        if (running) {
            target = 0f
            while (target < 1f) {
                delay(100)
                target = (target + 0.05f).coerceAtMost(1f)
            }
            running = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = when {
                running -> "Downloading... ${(animated * 100).roundToInt()}%"
                target >= 1f -> "Download complete!"
                else -> "Ready to download"
            },
            style = MaterialTheme.typography.titleLarge
        )

        LinearProgressIndicator(progress = { animated }, modifier = Modifier.fillMaxWidth())

        Button(onClick = { running = true }, enabled = !running) {
            Text(if (target >= 1f) "Download again" else "Start download")
        }
    }
}
