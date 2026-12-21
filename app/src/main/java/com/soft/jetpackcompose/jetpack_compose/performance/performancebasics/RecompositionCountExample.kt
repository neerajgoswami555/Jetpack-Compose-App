package com.soft.jetpackcompose.jetpack_compose.performance.performancebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private class Counter(var count: Int = 0)

// Recomposition = Compose running a composable function again because state it READ has changed.
// Compose SKIPS a composable when all its parameters are equal to last time.
// The counter below is bumped inside the function body, so it shows how many times the function really ran.
// (Counting in the body is only OK for demos like this one, never in real code.)
@Composable
private fun CountedCard(title: String, body: @Composable () -> Unit) {
    val counter = remember { Counter() }
    counter.count++
    Card(modifier = Modifier.padding(vertical = 4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text("ran ${counter.count} time(s)")
            body()
        }
    }
}

@Composable
private fun StaticChild() = CountedCard("StaticChild()") { Text("No parameters, so Compose skips it.") }

@Composable
private fun ChildWithParam(value: Int) = CountedCard("ChildWithParam($value)") { Text("Parameter changed, so it must run again.") }

@Composable
private fun ChildWithSameParam(label: String) = CountedCard("ChildWithSameParam(\"$label\")") { Text("Same value every time, so it is skipped.") }

@Preview(showBackground = true)
@Composable
fun RecompositionCountExample() {
    var counter by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { counter++ }) { Text("Tap me: $counter") }
        StaticChild()
        ChildWithSameParam("hello")
        ChildWithParam(counter)
    }
}
