package com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private enum class Screen { Loading, Empty, Error, Content }

// A real list screen is never just "the list". It has four states and each needs its own UI:
// loading (spinner), empty (explain why + what to do), error (message + retry), content.
// `when` on one state value keeps it simple, and the compiler checks you covered every case.
@Preview(showBackground = true)
@Composable
fun ScreenStatesExample() {
    var state by remember { mutableStateOf(Screen.Content) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Screen.entries.forEach { s ->
                FilterChip(selected = state == s, onClick = { state = s }, label = { Text(s.name) })
            }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            when (state) {
                Screen.Loading -> CircularProgressIndicator()
                Screen.Empty -> Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Nothing here yet", style = MaterialTheme.typography.titleLarge)
                    Text("Add your first item to get started.")
                    Button(onClick = { state = Screen.Content }) { Text("Add item") }
                }
                Screen.Error -> Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Could not load", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.error)
                    Text("Check your connection and try again.")
                    Button(onClick = { state = Screen.Loading }) { Text("Retry") }
                }
                Screen.Content -> Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(3) { i -> Card(modifier = Modifier.fillMaxWidth()) { Text("Item ${i + 1}", modifier = Modifier.padding(20.dp)) } }
                }
            }
        }
    }
}
