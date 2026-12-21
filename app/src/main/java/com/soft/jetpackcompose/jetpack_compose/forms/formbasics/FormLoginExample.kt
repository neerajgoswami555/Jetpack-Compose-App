package com.soft.jetpackcompose.jetpack_compose.forms.formbasics

import android.util.Patterns
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// The basic form recipe:
//  1) one state per field, 2) a validation function that returns an error message or null,
//  3) show errors only after the user pressed the button (so they are not shouted at while typing),
//  4) keyboard actions: Next moves to the following field, Done submits.
private fun validateEmail(email: String): String? = when {
    email.isBlank() -> "Email is required"
    !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Enter a valid email address"
    else -> null
}

private fun validatePassword(password: String): String? = when {
    password.isEmpty() -> "Password is required"
    password.length < 6 -> "At least 6 characters"
    else -> null
}

@Preview(showBackground = true)
@Composable
fun FormLoginExample() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }
    var loggedIn by remember { mutableStateOf(false) }
    val focus = LocalFocusManager.current

    val emailError = validateEmail(email)
    val passwordError = validatePassword(password)

    fun submit() {
        submitted = true
        loggedIn = emailError == null && passwordError == null
        if (loggedIn) focus.clearFocus()
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Log in", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = email, onValueChange = { email = it; loggedIn = false },
            label = { Text("Email") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
            isError = submitted && emailError != null,
            supportingText = { if (submitted && emailError != null) Text(emailError) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
            keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) })
        )
        OutlinedTextField(
            value = password, onValueChange = { password = it; loggedIn = false },
            label = { Text("Password") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
            isError = submitted && passwordError != null,
            supportingText = { if (submitted && passwordError != null) Text(passwordError) },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (showPassword) "Hide password" else "Show password"
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { submit() })
        )
        Button(onClick = { submit() }, modifier = Modifier.fillMaxWidth()) { Text("Log in") }

        if (loggedIn) Text("Welcome back, ${email.trim()}!", color = MaterialTheme.colorScheme.primary)
    }
}
