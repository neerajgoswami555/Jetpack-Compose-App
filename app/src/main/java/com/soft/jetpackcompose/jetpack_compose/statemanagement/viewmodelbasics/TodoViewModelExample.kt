package com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Todo(val id: Int, val text: String, val done: Boolean = false)

// The list and the logic (add, toggle, remove) live in the ViewModel.
// The screen only shows the list and sends events up: it contains no logic.
class TodoViewModel : ViewModel() {
    private val _todos = MutableStateFlow(
        listOf(Todo(1, "Learn state"), Todo(2, "Learn ViewModel", done = true), Todo(3, "Build an app"))
    )
    val todos: StateFlow<List<Todo>> = _todos.asStateFlow()
    private var nextId = 4

    fun add(text: String) {
        if (text.isBlank()) return
        _todos.update { it + Todo(nextId++, text.trim()) }
    }

    // StateFlow needs a NEW list to notice the change, so we copy instead of editing in place
    fun toggle(id: Int) = _todos.update { list -> list.map { if (it.id == id) it.copy(done = !it.done) else it } }

    fun remove(id: Int) = _todos.update { list -> list.filterNot { it.id == id } }
}

@Preview(showBackground = true)
@Composable
fun TodoViewModelExample(viewModel: TodoViewModel = viewModel()) {
    val todos by viewModel.todos.collectAsStateWithLifecycle()
    // text being typed is UI state, it stays in the screen (rememberSaveable survives rotation)
    var newText by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = newText,
                onValueChange = { newText = it },
                label = { Text("New task") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = { viewModel.add(newText); newText = "" }) { Text("Add") }
        }

        Text("${todos.count { !it.done }} left, ${todos.count { it.done }} done", style = MaterialTheme.typography.labelLarge)

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(todos, key = { it.id }) { todo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = todo.done, onCheckedChange = { viewModel.toggle(todo.id) })
                    Text(
                        text = todo.text,
                        textDecoration = if (todo.done) TextDecoration.LineThrough else null,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { viewModel.remove(todo.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete ${todo.text}")
                    }
                }
            }
        }
    }
}
