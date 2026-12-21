package com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

// DisposableEffect: for things you must CLEAN UP (listeners, observers, receivers).
// The code before onDispose runs when entering; onDispose runs when leaving or when the key changes.
@Preview(showBackground = true)
@Composable
fun DisposableEffectExample() {
    val logs = remember { mutableStateListOf<String>() }
    var showChild by remember { mutableStateOf(true) }
    val lifecycleOwner = LocalLifecycleOwner.current

    // Listen to the screen's lifecycle. Press the Home button and come back to see PAUSE / RESUME in the log.
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event -> logs.add("Lifecycle: ${event.name}") }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }   // never forget to remove it
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { showChild = !showChild }) {
            Text(if (showChild) "Remove the child" else "Add the child")
        }

        if (showChild) {
            // this child starts an effect when it appears and cleans up when it disappears
            DisposableEffect(Unit) {
                logs.add("Child entered: effect started")
                onDispose { logs.add("Child left: onDispose ran") }
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Text("I am the child composable", modifier = Modifier.padding(16.dp))
            }
        }

        Text("Log (newest first)", style = MaterialTheme.typography.titleMedium)
        logs.asReversed().take(10).forEach { Text(it, style = MaterialTheme.typography.bodyMedium) }
    }
}
