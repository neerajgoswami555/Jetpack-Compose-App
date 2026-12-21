package com.soft.jetpackcompose.jetpack_compose.basics.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// A group of FilterChips. FlowRow wraps them onto the next line when there is no room.
@OptIn(ExperimentalLayoutApi::class)
@Preview(showBackground = true)
@Composable
fun FilterChipGroupExample() {
    val topics = listOf("Compose", "Kotlin", "Coroutines", "Room", "Navigation", "Material 3", "Testing", "Animation")
    var selected by remember { mutableStateOf(setOf("Compose", "Kotlin")) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Pick topics you want to learn", style = MaterialTheme.typography.titleMedium)

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            topics.forEach { topic ->
                val isSelected = topic in selected
                FilterChip(
                    selected = isSelected,
                    onClick = { selected = if (isSelected) selected - topic else selected + topic },
                    label = { Text(topic) },
                    leadingIcon = if (isSelected) {
                        { Icon(Icons.Filled.Done, contentDescription = null, modifier = Modifier.size(18.dp)) }
                    } else null
                )
            }
        }

        Text(
            text = if (selected.isEmpty()) "Nothing selected" else "Selected (${selected.size}): " + selected.joinToString(", "),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
