package com.soft.jetpackcompose.jetpack_compose.performance.performancebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Without a key, a lazy list identifies items by POSITION. Remove the first item and every row keeps the
// state (here: the checkbox) of the row that used to be at its position, so ticks jump to the wrong item.
// With key = { it }, state stays attached to the right item and Compose can also reuse rows efficiently.
@Preview(showBackground = true)
@Composable
fun KeyedListExample() {
    val items = remember { mutableStateListOf("Apple", "Banana", "Cherry", "Date", "Elderberry", "Fig") }
    var useKey by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            FilterChip(selected = useKey, onClick = { useKey = !useKey }, label = { Text(if (useKey) "key = ON" else "key = OFF") })
            Button(onClick = { if (items.isNotEmpty()) items.removeAt(0) }) { Text("Remove first") }
            Button(onClick = { items.shuffle() }) { Text("Shuffle") }
        }
        Text("Tick \"Apple\", then press Remove first. With key OFF the tick moves to Banana.")

        LazyColumn {
            items(items, key = if (useKey) ({ it }) else null) { name ->
                var checked by remember { mutableStateOf(false) }   // state belongs to this row
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Text(name)
                }
            }
        }
    }
}
