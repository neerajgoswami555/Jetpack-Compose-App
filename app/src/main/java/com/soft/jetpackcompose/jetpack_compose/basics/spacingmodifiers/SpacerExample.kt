package com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Spacer: empty space between items. Fixed size, or weight(1f) to push items apart.
@Preview(showBackground = true)
@Composable
fun SpacerExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Fixed height Spacer (8dp)")
        Spacer(modifier = Modifier.height(8.dp))
        Box(Color(0xFF0A66B0))
        Spacer(modifier = Modifier.height(32.dp))
        Text("Bigger Spacer (32dp) above this text")

        Spacer(modifier = Modifier.height(24.dp))
        Text("Fixed width Spacer between boxes")
        Spacer(modifier = Modifier.height(8.dp))
        Row {
            Box(Color(0xFFE53935))
            Spacer(modifier = Modifier.width(24.dp))
            Box(Color(0xFF43A047))
            Spacer(modifier = Modifier.width(24.dp))
            Box(Color(0xFFFFB300))
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Spacer with weight(1f) pushes items to the edges")
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(Color(0xFF0A66B0))
            Spacer(modifier = Modifier.weight(1f))
            Box(Color(0xFF0A66B0))
        }
    }
}

@Composable
private fun Box(color: Color) {
    Spacer(modifier = Modifier.size(48.dp).background(color))
}
