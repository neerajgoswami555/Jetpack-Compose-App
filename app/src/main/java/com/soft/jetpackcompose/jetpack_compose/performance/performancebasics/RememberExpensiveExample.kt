package com.soft.jetpackcompose.jetpack_compose.performance.performancebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private class SortCounter(var count: Int = 0)

// Everything in a composable body can run on EVERY recomposition, even ones unrelated to it.
// Sorting, filtering or formatting a big list there is wasted work. remember(key) { ... } caches the result
// and recalculates only when the key changes.
@Preview(showBackground = true)
@Composable
fun RememberExpensiveExample() {
    var ticks by remember { mutableIntStateOf(0) }       // unrelated state: forces recomposition
    var cached by remember { mutableStateOf(true) }
    val words = remember { List(5000) { i -> "word${(i * 7919) % 5000}" } }
    val counter = remember { SortCounter() }

    val sorted = if (cached) {
        remember(words) { counter.count++; words.sorted() }
    } else {
        counter.count++
        words.sorted()                                   // runs on every recomposition
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = cached, onClick = { cached = !cached; counter.count = 0 }, label = { Text(if (cached) "remember: ON" else "remember: OFF") })
            Button(onClick = { ticks++ }) { Text("Unrelated tap: $ticks") }
        }
        Text("The list of 5000 words was sorted ${counter.count} time(s).")
        Text("First 5: ${sorted.take(5).joinToString()}")
        Text("Tap the button a few times. With remember ON the count stays at 1; OFF it grows with every tap.")
    }
}
