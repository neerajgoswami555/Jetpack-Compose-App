package com.soft.jetpackcompose.jetpack_compose.forms.formbasics

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Extra form skills:
//  - onValueChange can FILTER input (the phone field only accepts digits, max 10).
//  - FocusRequester lets you jump to the first field with an error when the form is submitted.
@Preview(showBackground = true)
@Composable
fun FormRegistrationExample() {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<String?>(null) }
    val focus = LocalFocusManager.current

    val nameFocus = remember { FocusRequester() }
    val phoneFocus = remember { FocusRequester() }
    val emailFocus = remember { FocusRequester() }

    val nameError = if (name.trim().length < 2) "Enter your full name" else null
    val phoneError = if (phone.length != 10) "Phone number must have 10 digits" else null
    val emailError = if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) "Enter a valid email" else null

    fun submit() {
        submitted = true
        when {
            nameError != null -> nameFocus.requestFocus()
            phoneError != null -> phoneFocus.requestFocus()
            emailError != null -> emailFocus.requestFocus()
            else -> { focus.clearFocus(); result = "Registered ${name.trim()} ($phone, ${email.trim()})" }
        }
    }

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Create account", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = name, onValueChange = { name = it; result = null },
            label = { Text("Full name") }, singleLine = true,
            modifier = Modifier.fillMaxWidth().focusRequester(nameFocus),
            isError = submitted && nameError != null,
            supportingText = { if (submitted && nameError != null) Text(nameError) },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) })
        )
        OutlinedTextField(
            value = phone, onValueChange = { input -> phone = input.filter { it.isDigit() }.take(10); result = null },
            label = { Text("Phone") }, singleLine = true,
            modifier = Modifier.fillMaxWidth().focusRequester(phoneFocus),
            isError = submitted && phoneError != null,
            supportingText = { Text(if (submitted && phoneError != null) phoneError else "${phone.length}/10") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
            keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) })
        )
        OutlinedTextField(
            value = email, onValueChange = { email = it; result = null },
            label = { Text("Email") }, singleLine = true,
            modifier = Modifier.fillMaxWidth().focusRequester(emailFocus),
            isError = submitted && emailError != null,
            supportingText = { if (submitted && emailError != null) Text(emailError) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { submit() })
        )
        Button(onClick = { submit() }, modifier = Modifier.fillMaxWidth()) { Text("Register") }
        result?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
        Text("Press Register with empty fields: the cursor jumps to the first field with an error.", style = MaterialTheme.typography.bodySmall)
    }
}
