package com.soft.jetpackcompose.jetpack_compose.basics.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Event
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// The four Material 3 chips: small tappable pills for actions, filters, input and suggestions.
@OptIn(ExperimentalLayoutApi::class)
@Preview(showBackground = true)
@Composable
fun ChipTypesExample() {
    var filterSelected by remember { mutableStateOf(false) }
    var inputSelected by remember { mutableStateOf(true) }
    var last by remember { mutableStateOf("-") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("AssistChip: a smart action", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        AssistChip(
            onClick = { last = "Add to calendar" },
            label = { Text("Add to calendar") },
            leadingIcon = { Icon(Icons.Filled.Event, contentDescription = null, modifier = Modifier.size(AssistChipDefaults.IconSize)) }
        )

        Text("FilterChip: on / off", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        FilterChip(
            selected = filterSelected,
            onClick = { filterSelected = !filterSelected },
            label = { Text("Free delivery") },
            leadingIcon = if (filterSelected) {
                { Icon(Icons.Filled.Done, contentDescription = null, modifier = Modifier.size(18.dp)) }
            } else null
        )

        Text("InputChip: a value the user entered", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        if (inputSelected) {
            InputChip(
                selected = true,
                onClick = { },
                label = { Text("neeraj@example.com") },
                trailingIcon = {
                    Icon(
                        Icons.Filled.Close,
                        contentDescription = "Remove",
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (!inputSelected) {
                SuggestionChip(onClick = { inputSelected = true }, label = { Text("Bring back the chip") })
            }
            SuggestionChip(onClick = { inputSelected = false }, label = { Text("Remove it") })
        }

        Text("SuggestionChip: quick replies", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Sounds good", "Call me", "Thanks!").forEach {
                SuggestionChip(onClick = { last = it }, label = { Text(it) })
            }
        }

        Text("Last tapped: $last")
    }
}
