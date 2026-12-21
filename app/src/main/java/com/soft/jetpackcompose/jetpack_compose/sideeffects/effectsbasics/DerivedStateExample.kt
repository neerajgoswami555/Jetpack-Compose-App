package com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// derivedStateOf: a value calculated from other state. It only notifies the UI when the RESULT changes.
// Here the scroll position changes constantly, but "showButton" only flips between true and false.
// snapshotFlow: turns Compose state into a Flow that you can collect.
@Preview(showBackground = true)
@Composable
fun DerivedStateExample() {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var firstVisible by remember { mutableIntStateOf(0) }

    val showButton by remember { derivedStateOf { listState.firstVisibleItemIndex > 3 } }

    LaunchedEffect(listState) {
        snapshotFlow { listState.firstVisibleItemIndex }.collect { firstVisible = it }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                "First visible item: $firstVisible",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )
            LazyColumn(state = listState, modifier = Modifier.fillMaxWidth()) {
                items((1..80).toList()) { Text("Item $it", modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) }
            }
        }

        AnimatedVisibility(visible = showButton, modifier = Modifier.align(Alignment.BottomEnd).padding(24.dp)) {
            FloatingActionButton(onClick = { scope.launch { listState.animateScrollToItem(0) } }) {
                Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "Back to top")
            }
        }
    }
}
