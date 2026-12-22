package com.soft.jetpackcompose.jetpack_compose.layouts.row

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// horizontalArrangement decides how the children share the SPARE width of a Row.
@Composable
private fun ArrangementDemo(title: String, arrangement: Arrangement.Horizontal) {
    Text(title, style = MaterialTheme.typography.labelLarge)
    Row(
        modifier = Modifier.fillMaxWidth().background(Color(0xFFE3F2FD)).padding(8.dp),
        horizontalArrangement = arrangement
    ) {
        listOf(Color(0xFF0A66B0), Color(0xFF2E7D32), Color(0xFFE65100)).forEach { c ->
            Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(8.dp)).background(c))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RowArrangementExample() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ArrangementDemo("Arrangement.Start (default)", Arrangement.Start)
        ArrangementDemo("Arrangement.Center", Arrangement.Center)
        ArrangementDemo("Arrangement.End", Arrangement.End)
        ArrangementDemo("Arrangement.SpaceBetween (first and last touch the edges)", Arrangement.SpaceBetween)
        ArrangementDemo("Arrangement.SpaceAround (half space at the edges)", Arrangement.SpaceAround)
        ArrangementDemo("Arrangement.SpaceEvenly (equal space everywhere)", Arrangement.SpaceEvenly)
        ArrangementDemo("Arrangement.spacedBy(16.dp) (fixed gap)", Arrangement.spacedBy(16.dp))
    }
}
