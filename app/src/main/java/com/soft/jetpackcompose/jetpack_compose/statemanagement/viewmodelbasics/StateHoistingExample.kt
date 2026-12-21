package com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// State hoisting: move the state UP to the parent, so the child composables become stateless.
// A stateless composable only gets (value, onValueChange): it is easy to reuse, preview and test.
// This is also the first step before using a ViewModel.
@Preview(showBackground = true)
@Composable
fun StateHoistingExample() {
    // the state lives here, in the parent
    var name by remember { mutableStateOf("") }
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Two composables share one state", style = MaterialTheme.typography.titleMedium)
        NameInput(name = name, onNameChange = { name = it })
        GreetingText(name = name)

        Text("One stateless composable, used twice", style = MaterialTheme.typography.titleMedium)
        CounterButton(label = "Apples", count = count, onClick = { count++ })
        CounterButton(label = "Same counter again", count = count, onClick = { count++ })
    }
}

@Composable
private fun NameInput(name: String, onNameChange: (String) -> Unit) {
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label = { Text("Your name") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun GreetingText(name: String) {
    Text(
        text = if (name.isBlank()) "Hello, stranger!" else "Hello, $name!",
        style = MaterialTheme.typography.headlineSmall
    )
}

@Composable
private fun CounterButton(label: String, count: Int, onClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = onClick) { Text("+1") }
        Text("$label: $count")
    }
}
