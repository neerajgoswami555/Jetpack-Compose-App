package com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val topics = listOf(
    "Compose basics" to "Composable functions describe UI. State changes make them run again.",
    "Layouts" to "Row, Column and Box arrange children. Modifiers change size, spacing and behaviour.",
    "State" to "remember keeps a value across recompositions. rememberSaveable also survives rotation.",
    "Navigation" to "NavHost shows the screen that matches the current route.",
    "Theming" to "MaterialTheme gives colours, typography and shapes to everything inside it."
)

// The classic adaptive pattern: LIST + DETAIL.
// Narrow window (phone): show the list; tapping an item replaces it with the detail, Back returns.
// Wide window (tablet, unfolded): show both panes side by side.
// The selected index lives in rememberSaveable, so folding or rotating keeps the selection.
@Preview(showBackground = true)
@Composable
fun ListDetailExample() {
    val wide = LocalConfiguration.current.screenWidthDp >= 600
    var selected by rememberSaveable { mutableStateOf<Int?>(null) }

    if (wide) {
        Row(modifier = Modifier.fillMaxSize()) {
            TopicList(selected, onSelect = { selected = it }, modifier = Modifier.width(260.dp).fillMaxHeight())
            VerticalDivider()
            TopicDetail(selected ?: 0, modifier = Modifier.weight(1f).fillMaxHeight())
        }
    } else {
        val current = selected
        if (current == null) {
            TopicList(null, onSelect = { selected = it }, modifier = Modifier.fillMaxSize())
        } else {
            BackHandler { selected = null }
            Column(modifier = Modifier.fillMaxSize()) {
                Button(onClick = { selected = null }, modifier = Modifier.padding(16.dp)) { Text("Back to list") }
                TopicDetail(current, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun TopicList(selected: Int?, onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier, contentPadding = androidx.compose.foundation.layout.PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(topics) { index, (title, _) ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onSelect(index) },
                colors = CardDefaults.cardColors(
                    containerColor = if (selected == index) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                )
            ) { Text(title, modifier = Modifier.padding(16.dp)) }
        }
    }
}

@Composable
private fun TopicDetail(index: Int, modifier: Modifier = Modifier) {
    Box(modifier = modifier.padding(24.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(topics[index].first, style = MaterialTheme.typography.headlineMedium)
            Text(topics[index].second, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
