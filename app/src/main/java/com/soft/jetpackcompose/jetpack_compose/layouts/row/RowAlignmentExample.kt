package com.soft.jetpackcompose.jetpack_compose.layouts.row

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// verticalAlignment decides where children sit ACROSS the row (up/down) when they have different heights.
// A single child can also override it with Modifier.align(...) inside the Row.
@Composable
private fun AlignDemo(title: String, alignment: Alignment.Vertical) {
    Text(title, style = MaterialTheme.typography.labelLarge)
    Row(
        modifier = Modifier.fillMaxWidth().height(110.dp).background(Color(0xFFE8F5E9)).padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = alignment
    ) {
        Tile(30.dp, Color(0xFF0A66B0))
        Tile(60.dp, Color(0xFF2E7D32))
        Tile(90.dp, Color(0xFFE65100))
        Tile(45.dp, Color(0xFF8E24AA))
    }
}

@Composable
private fun Tile(height: androidx.compose.ui.unit.Dp, color: Color) {
    Box(modifier = Modifier.size(width = 50.dp, height = height).clip(RoundedCornerShape(8.dp)).background(color))
}

@Preview(showBackground = true)
@Composable
fun RowAlignmentExample() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AlignDemo("Alignment.Top (default)", Alignment.Top)
        AlignDemo("Alignment.CenterVertically", Alignment.CenterVertically)
        AlignDemo("Alignment.Bottom", Alignment.Bottom)

        Text("One child overrides the row: Modifier.align(Alignment.Bottom)", style = MaterialTheme.typography.labelLarge)
        Row(
            modifier = Modifier.fillMaxWidth().height(110.dp).background(Color(0xFFE8F5E9)).padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Top
        ) {
            Tile(40.dp, Color(0xFF0A66B0))
            Box(modifier = Modifier.align(Alignment.Bottom).size(50.dp, 40.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFC62828)))
            Tile(40.dp, Color(0xFF2E7D32))
        }
    }
}
