package com.soft.jetpackcompose.jetpack_compose.layouts.row

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material3.AssistChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// A Row is as wide as its parent. If the content is wider, it is cut off, unless you add Modifier.horizontalScroll.
// (For long or dynamic lists use LazyRow instead: it only creates the visible items.)
@Preview(showBackground = true)
@Composable
fun RowScrollExample() {
    val colors = listOf(Color(0xFF0A66B0), Color(0xFF2E7D32), Color(0xFFE65100), Color(0xFF8E24AA), Color(0xFFC62828), Color(0xFF00838F))
    val topics = listOf("Kotlin", "Compose", "Material 3", "Navigation", "Coroutines", "Flow", "Room", "Testing")

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Without scroll: the last boxes are cut off", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 16.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            colors.forEach { Box(modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)).background(it)) }
        }

        Text("With horizontalScroll: swipe sideways", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 16.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            colors.forEach { Box(modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)).background(it)) }
        }

        Text("A scrolling row of chips", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 16.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            topics.forEach { AssistChip(onClick = { }, label = { Text(it) }) }
        }

        Text("Long text in a row: give it a weight so it wraps or ends with an ellipsis", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 16.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "A very long title that does not fit on a single line of the screen at all",
                modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis
            )
            Text("12:30", modifier = Modifier.padding(start = 12.dp))
        }
    }
}
