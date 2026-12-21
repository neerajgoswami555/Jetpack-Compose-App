package com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// LaunchedEffect runs because of a STATE change. For work started by a USER ACTION (a click),
// use rememberCoroutineScope(): you get a scope and call scope.launch { } inside onClick.
@Preview(showBackground = true)
@Composable
fun CoroutineScopeExample() {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()
    var saving by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Button(
                    enabled = !saving,
                    onClick = {
                        scope.launch {
                            saving = true
                            delay(2000)                                   // pretend to save something
                            saving = false
                            snackbarHostState.showSnackbar("Saved!")      // showSnackbar is a suspend function
                        }
                    }
                ) { Text("Fake save") }
                if (saving) CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 3.dp)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { scope.launch { listState.animateScrollToItem(49) } }) { Text("Scroll to bottom") }
                OutlinedButton(onClick = { scope.launch { listState.animateScrollToItem(0) } }) { Text("Scroll to top") }
            }

            LazyColumn(state = listState, modifier = Modifier.fillMaxWidth()) {
                items((1..50).toList()) { Text("Item $it", modifier = Modifier.padding(vertical = 10.dp)) }
            }
        }

        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp))
    }
}
