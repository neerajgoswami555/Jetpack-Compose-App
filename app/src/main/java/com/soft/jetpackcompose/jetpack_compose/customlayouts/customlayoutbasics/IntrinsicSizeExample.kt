package com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Compose measures every child only ONCE, so a child cannot normally know how tall its sibling will be.
// IntrinsicSize lets a parent ask its children "how tall would you like to be?" first.
// Row(Modifier.height(IntrinsicSize.Min)) = as tall as the tallest child needs, so a divider with
// fillMaxHeight() stretches exactly to the taller text instead of filling the whole screen.
@Preview(showBackground = true)
@Composable
fun IntrinsicSizeExample() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Text("Without IntrinsicSize (fixed 80dp guess)", style = MaterialTheme.typography.titleMedium)
        Row(modifier = Modifier.fillMaxWidth().height(80.dp).background(Color(0xFFF5F5F5))) {
            Text("Short", modifier = Modifier.weight(1f).padding(8.dp))
            Box1()
            Text("Much longer text that wraps onto several lines when the row is narrow, so it needs more height.", modifier = Modifier.weight(1f).padding(8.dp))
        }

        Text("With IntrinsicSize.Min", style = MaterialTheme.typography.titleMedium)
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).background(Color(0xFFF5F5F5))) {
            Text("Short", modifier = Modifier.weight(1f).padding(8.dp))
            Box1()
            Text("Much longer text that wraps onto several lines when the row is narrow, so it needs more height.", modifier = Modifier.weight(1f).padding(8.dp))
        }
        Text("The row is exactly as tall as the longer text, and the divider matches it. No magic numbers.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun Box1() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxHeight().width(2.dp).background(Color(0xFF0A66B0))
    )
}
