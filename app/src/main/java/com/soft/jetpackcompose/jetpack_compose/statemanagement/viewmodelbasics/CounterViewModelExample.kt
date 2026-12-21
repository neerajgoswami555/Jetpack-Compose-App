package com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// ViewModel: holds the state outside the composable, so it survives screen rotation.
// StateFlow is the observable value; the UI collects it and redraws when it changes.
class CounterViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)          // private and changeable, only the ViewModel writes it
    val count: StateFlow<Int> = _count.asStateFlow()   // public and read-only, the UI reads it

    fun increment() = _count.update { it + 1 }
    fun decrement() = _count.update { it - 1 }
    fun reset() { _count.value = 0 }
}

@Preview(showBackground = true)
@Composable
fun CounterViewModelExample(counterViewModel: CounterViewModel = viewModel()) {
    val count by counterViewModel.count.collectAsStateWithLifecycle()
    // for comparison: plain remember is LOST when the phone is rotated
    var rememberedCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("ViewModel counter: $count", style = MaterialTheme.typography.headlineMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = counterViewModel::decrement) { Text("-1") }
            Button(onClick = counterViewModel::increment) { Text("+1") }
            OutlinedButton(onClick = counterViewModel::reset) { Text("Reset") }
        }

        Text("remember counter: $rememberedCount", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { rememberedCount++ }) { Text("+1") }

        Text("Rotate the phone: the ViewModel counter stays, the remember counter goes back to 0.")
    }
}
