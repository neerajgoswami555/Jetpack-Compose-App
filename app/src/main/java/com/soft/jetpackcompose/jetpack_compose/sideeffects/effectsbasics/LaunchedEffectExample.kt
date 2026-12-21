package com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

// A side effect = work that is NOT just drawing UI: timers, loading data, collecting flows...
// Never do it directly inside a composable (it would run again on every recomposition).
// LaunchedEffect(key) starts a coroutine when it enters the screen, and RESTARTS it whenever the key changes.
@Preview(showBackground = true)
@Composable
fun LaunchedEffectExample() {
    var round by remember { mutableIntStateOf(1) }
    var secondsLeft by remember { mutableIntStateOf(10) }
    var showWelcome by remember { mutableStateOf(true) }

    // 1. key = round: starts again every time "round" changes
    LaunchedEffect(round) {
        secondsLeft = 10
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft--
        }
    }

    // 2. key = Unit: runs ONCE, when the composable first appears
    LaunchedEffect(Unit) {
        delay(4000)
        showWelcome = false
    }

    // 3. produceState: turns a suspending call into a State (loading something and showing the result)
    val loaded by produceState(initialValue = "Loading...", key1 = round) {
        value = "Loading..."
        delay(1500)
        value = "Data for round $round"
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (showWelcome) {
            Card { Text("Welcome! (this hides itself after 4 seconds)", modifier = Modifier.padding(16.dp)) }
        }

        Text("Round $round", style = MaterialTheme.typography.titleMedium)
        Text(if (secondsLeft > 0) "$secondsLeft" else "Time is up!", style = MaterialTheme.typography.displayLarge)
        Text(loaded, style = MaterialTheme.typography.titleMedium)

        Button(onClick = { round++ }) { Text("Restart (changes the key)") }
    }
}
