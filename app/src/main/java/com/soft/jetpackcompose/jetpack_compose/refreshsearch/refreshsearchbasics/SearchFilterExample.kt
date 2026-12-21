package com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val countries = listOf(
    "Argentina", "Australia", "Brazil", "Canada", "China", "Denmark", "Egypt", "France", "Germany", "Ghana",
    "India", "Indonesia", "Italy", "Japan", "Kenya", "Mexico", "Nepal", "Norway", "Peru", "Spain", "Sweden", "Thailand"
)

// Search = a text state + a filtered list built from it.
// remember(query) recalculates the filtered list only when the query changes.
@Preview(showBackground = true)
@Composable
fun SearchFilterExample() {
    var query by remember { mutableStateOf("") }
    val results = remember(query) { countries.filter { it.contains(query.trim(), ignoreCase = true) } }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("Search countries") },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) { Icon(Icons.Filled.Clear, contentDescription = "Clear search") }
                }
            }
        )
        Text("${results.size} result(s)")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            items(results) { name -> Text(name, modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) }
        }
    }
}
