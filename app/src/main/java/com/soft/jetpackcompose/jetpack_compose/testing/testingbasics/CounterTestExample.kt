package com.soft.jetpackcompose.jetpack_compose.testing.testingbasics

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// The simplest testable screen: one number, two buttons. A test taps "increment" three times
// and asserts that the text with tag "counter" says "Count: 3".
@Preview(showBackground = true)
@Composable
fun CounterTestExample() {
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text("Count: $count", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.testTag("counter"))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { count++ }, modifier = Modifier.testTag("increment")) { Text("Increment") }
            OutlinedButton(onClick = { count = 0 }, modifier = Modifier.testTag("reset")) { Text("Reset") }
        }
    }
}
