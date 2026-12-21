package com.soft.jetpackcompose.jetpack_compose.animation.basicanimations

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// AnimatedVisibility: show or hide something with an enter and an exit animation.
// Animations can be combined with "+" (for example fadeIn() + expandVertically()).
@Preview(showBackground = true)
@Composable
fun AnimatedVisibilityExample() {
    var visible by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Hide all" else "Show all")
        }

        Text("fade", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        AnimatedVisibility(visible = visible, enter = fadeIn(), exit = fadeOut()) {
            Box(Color(0xFF0A66B0), "Fade")
        }

        Text("fade + expand / shrink", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Box(Color(0xFF43A047), "Fade + expand")
        }

        Text("slide from the side", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        AnimatedVisibility(
            visible = visible,
            enter = slideInHorizontally { fullWidth -> -fullWidth },
            exit = slideOutHorizontally { fullWidth -> fullWidth }
        ) {
            Box(Color(0xFFFFB300), "Slide")
        }

        Text("scale (grow / shrink)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Row {
            AnimatedVisibility(visible = visible, enter = scaleIn(), exit = scaleOut()) {
                Box(Color(0xFFE53935), "Scale", Modifier.size(100.dp))
            }
        }
    }
}

@Composable
private fun Box(color: Color, label: String, modifier: Modifier = Modifier.fillMaxWidth().height(56.dp)) {
    androidx.compose.foundation.layout.Box(
        modifier = modifier.clip(RoundedCornerShape(12.dp)).background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = Color.White)
    }
}
