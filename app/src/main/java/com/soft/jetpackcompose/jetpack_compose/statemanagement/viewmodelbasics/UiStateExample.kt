package com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// One UiState type describes every situation the screen can be in. The screen just draws the current one.
sealed interface UiState {
    data object Loading : UiState
    data class Success(val items: List<String>) : UiState
    data class Error(val message: String) : UiState
}

class UiStateViewModel : ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()
    private var attempts = 0

    init { load() }

    fun load() {
        // viewModelScope: coroutines started here are cancelled automatically when the ViewModel is cleared
        viewModelScope.launch {
            _state.value = UiState.Loading
            delay(1500)                       // pretend this is a network call
            attempts++
            _state.value = if (attempts % 2 == 1) {
                UiState.Error("No internet connection (fake error, press Retry)")
            } else {
                UiState.Success(listOf("Compose", "Kotlin", "Coroutines", "StateFlow", "ViewModel"))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UiStateExample(viewModel: UiStateViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // the screen is just a "when" over the state
        when (val s = state) {
            UiState.Loading -> {
                CircularProgressIndicator()
                Text("Loading...")
            }
            is UiState.Error -> {
                Text(s.message, color = MaterialTheme.colorScheme.error)
                Button(onClick = viewModel::load) { Text("Retry") }
            }
            is UiState.Success -> {
                Text("Loaded ${s.items.size} items", style = MaterialTheme.typography.titleMedium)
                s.items.forEach { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(item, modifier = Modifier.padding(16.dp))
                    }
                }
                Button(onClick = viewModel::load) { Text("Reload (will fail once)") }
            }
        }
    }
}
