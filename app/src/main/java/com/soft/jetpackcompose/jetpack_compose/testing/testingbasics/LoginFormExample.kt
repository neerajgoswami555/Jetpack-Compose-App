package com.soft.jetpackcompose.jetpack_compose.testing.testingbasics

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Testing starts with finding things. Modifier.testTag("name") gives a composable a stable id
// that a UI test can look up with onNodeWithTag("name"). See ComposeExamplesTest in the androidTest folder.
@Preview(showBackground = true)
@Composable
fun LoginFormExample() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = email, onValueChange = { email = it }, label = { Text("Email") },
            singleLine = true, modifier = Modifier.fillMaxWidth().testTag("email")
        )
        OutlinedTextField(
            value = password, onValueChange = { password = it }, label = { Text("Password (min 6 characters)") },
            singleLine = true, visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth().testTag("password")
        )
        Button(
            onClick = {
                message = if (email.contains("@") && password.length >= 6) "Welcome, $email" else "Invalid email or password"
            },
            modifier = Modifier.testTag("loginButton")
        ) { Text("Login") }
        Text(message, modifier = Modifier.testTag("message"))
    }
}
