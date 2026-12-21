package com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// weight: share the free space in a Row or Column in proportions.
@Preview(showBackground = true)
@Composable
fun WeightExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Row: weights 1 : 2 : 1")
        Row(modifier = Modifier.fillMaxWidth().height(60.dp)) {
            Cell("1", Color(0xFFE53935), Modifier.weight(1f))
            Cell("2", Color(0xFF43A047), Modifier.weight(2f))
            Cell("1", Color(0xFF0A66B0), Modifier.weight(1f))
        }

        Text("Row: fixed label + weight(1f) bar fills the rest")
        Row(
            modifier = Modifier.fillMaxWidth().height(48.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Name:", modifier = Modifier.padding(end = 12.dp))
            Cell("takes the remaining space", Color(0xFFFFB300), Modifier.weight(1f))
        }

        Text("Column: header 1, body 3, footer 1 (fills the screen)")
        Column(modifier = Modifier.weight(1f).fillMaxWidth()) {
            Cell("Header", Color(0xFF0A66B0), Modifier.weight(1f).fillMaxWidth())
            Cell("Body", Color(0xFF43A047), Modifier.weight(3f).fillMaxWidth())
            Cell("Footer", Color(0xFFE53935), Modifier.weight(1f).fillMaxWidth())
        }
    }
}

@Composable
private fun Cell(label: String, color: Color, modifier: Modifier) {
    Box(modifier = modifier.background(color), contentAlignment = Alignment.Center) {
        Text(label, color = Color.White)
    }
}
