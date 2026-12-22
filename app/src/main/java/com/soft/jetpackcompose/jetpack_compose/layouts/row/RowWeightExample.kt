package com.soft.jetpackcompose.jetpack_compose.layouts.row

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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

// Modifier.weight(w) (only available inside a Row) shares the REMAINING width in proportion to the weights.
// Fixed-size children are measured first, then the weighted ones split what is left.
@Composable
private fun WeightBox(text: String, color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.height(56.dp).clip(RoundedCornerShape(8.dp)).background(color),
        contentAlignment = Alignment.Center
    ) { Text(text, color = Color.White) }
}

@Preview(showBackground = true)
@Composable
fun RowWeightExample() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("weight(1) x 3: three equal parts", style = MaterialTheme.typography.labelLarge)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            WeightBox("1", Color(0xFF0A66B0), Modifier.weight(1f))
            WeightBox("1", Color(0xFF2E7D32), Modifier.weight(1f))
            WeightBox("1", Color(0xFFE65100), Modifier.weight(1f))
        }

        Text("weights 1 : 2 : 1 (middle gets half)", style = MaterialTheme.typography.labelLarge)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            WeightBox("1", Color(0xFF0A66B0), Modifier.weight(1f))
            WeightBox("2", Color(0xFF2E7D32), Modifier.weight(2f))
            WeightBox("1", Color(0xFFE65100), Modifier.weight(1f))
        }

        Text("fixed 80.dp + weight(1): the rest fills", style = MaterialTheme.typography.labelLarge)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            WeightBox("80dp", Color(0xFF8E24AA), Modifier.width(80.dp))
            WeightBox("weight(1) fills the rest", Color(0xFF0A66B0), Modifier.weight(1f))
        }

        Text("weight 3 : 1 (a 75% / 25% split bar)", style = MaterialTheme.typography.labelLarge)
        Row(modifier = Modifier.fillMaxWidth()) {
            WeightBox("75%", Color(0xFF2E7D32), Modifier.weight(3f))
            WeightBox("25%", Color(0xFFC62828), Modifier.weight(1f))
        }
    }
}
