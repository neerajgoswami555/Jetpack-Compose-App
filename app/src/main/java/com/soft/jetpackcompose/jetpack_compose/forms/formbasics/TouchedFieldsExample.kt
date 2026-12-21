package com.soft.jetpackcompose.jetpack_compose.forms.formbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// "Touched" validation: show an error only AFTER the user has visited the field and left it.
// Not while they are still typing (too early), and not for fields they have not reached yet (too aggressive).
// onFocusChanged tells us when a field gains or loses focus.
@Composable
private fun TouchedField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    var wasFocused by remember { mutableStateOf(false) }
    var touched by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value, onValueChange = onValueChange, label = { Text(label) }, singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        isError = touched && error != null,
        supportingText = { if (touched && error != null) Text(error) },
        modifier = Modifier
            .fillMaxWidth()
            .onFocusChanged { state ->
                if (wasFocused && !state.isFocused) touched = true   // had focus, lost it: now "touched"
                wasFocused = state.isFocused
            }
    )
}

@Preview(showBackground = true)
@Composable
fun TouchedFieldsExample() {
    var username by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }

    val usernameError = when {
        username.length < 4 -> "At least 4 characters"
        username.any { it.isWhitespace() } -> "No spaces allowed"
        else -> null
    }
    val ageValue = age.toIntOrNull()
    val ageError = if (ageValue == null || ageValue !in 18..99) "Enter an age between 18 and 99" else null

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Errors appear after you leave a field", style = MaterialTheme.typography.titleLarge)
        TouchedField("Username", username, { username = it }, usernameError)
        TouchedField("Age", age, { age = it.filter { c -> c.isDigit() }.take(3) }, ageError, KeyboardType.Number)
        Text(
            if (usernameError == null && ageError == null) "Form is valid" else "Form has errors",
            color = if (usernameError == null && ageError == null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
        Text("Tap Username, type one letter, then tap Age: the error shows only now.", style = MaterialTheme.typography.bodySmall)
    }
}
