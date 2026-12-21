package com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// FlowRow puts children in a row and wraps to the next line when they do not fit (like text wrapping).
// Perfect for tags, chips and filters. FlowColumn does the same vertically.
@OptIn(ExperimentalLayoutApi::class)
@Preview(showBackground = true)
@Composable
fun FlowRowExample() {
    val tags = listOf("Kotlin", "Compose", "Android", "Material 3", "Navigation", "Coroutines", "Flow", "Room", "Hilt", "Retrofit", "Coil", "Testing", "Gradle")
    val selected = remember { mutableStateListOf("Kotlin", "Compose") }

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Pick your topics", style = MaterialTheme.typography.titleLarge)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tags.forEach { tag ->
                FilterChip(
                    selected = tag in selected,
                    onClick = { if (tag in selected) selected.remove(tag) else selected.add(tag) },
                    label = { Text(tag) }
                )
            }
        }

        Text("Selected: ${if (selected.isEmpty()) "none" else selected.joinToString()}")

        Text("Max 2 lines, with maxItemsInEachRow = 3", style = MaterialTheme.typography.titleMedium)
        FlowRow(
            maxItemsInEachRow = 3,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tags.take(7).forEach { tag -> AssistChip(onClick = { }, label = { Text(tag) }) }
        }
    }
}
