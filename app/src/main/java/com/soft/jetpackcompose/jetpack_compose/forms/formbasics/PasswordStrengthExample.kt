package com.soft.jetpackcompose.jetpack_compose.forms.formbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private class Rule(val label: String, val test: (String) -> Boolean)

private val rules = listOf(
    Rule("At least 8 characters") { it.length >= 8 },
    Rule("An uppercase letter") { pw -> pw.any { it.isUpperCase() } },
    Rule("A number") { pw -> pw.any { it.isDigit() } },
    Rule("A symbol such as ! @ #") { pw -> pw.any { !it.isLetterOrDigit() } }
)

// Live validation: the checklist and strength bar are DERIVED from the password text on every keystroke.
// No extra state is needed. The "confirm" field compares against the first one.
@Preview(showBackground = true)
@Composable
fun PasswordStrengthExample() {
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }

    val passed = rules.count { it.test(password) }
    val strength = passed / rules.size.toFloat()
    val (label, color) = when (passed) {
        0, 1 -> "Weak" to Color(0xFFC62828)
        2 -> "Fair" to Color(0xFFE65100)
        3 -> "Good" to Color(0xFF9E9D24)
        else -> "Strong" to Color(0xFF2E7D32)
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Choose a password", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = password, onValueChange = { password = it }, label = { Text("Password") },
            singleLine = true, modifier = Modifier.fillMaxWidth(), visualTransformation = PasswordVisualTransformation()
        )
        if (password.isNotEmpty()) {
            LinearProgressIndicator(progress = { strength }, color = color, modifier = Modifier.fillMaxWidth())
            Text("Strength: $label", color = color)
        }
        rules.forEach { rule ->
            val ok = rule.test(password)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(
                    if (ok) Icons.Filled.Check else Icons.Filled.Close,
                    contentDescription = if (ok) "Done" else "Not done",
                    tint = if (ok) Color(0xFF2E7D32) else MaterialTheme.colorScheme.outline
                )
                Text(rule.label)
            }
        }
        OutlinedTextField(
            value = confirm, onValueChange = { confirm = it }, label = { Text("Confirm password") },
            singleLine = true, modifier = Modifier.fillMaxWidth(), visualTransformation = PasswordVisualTransformation(),
            isError = confirm.isNotEmpty() && confirm != password,
            supportingText = {
                when {
                    confirm.isEmpty() -> {}
                    confirm != password -> Text("Passwords do not match")
                    else -> Text("Passwords match")
                }
            }
        )
    }
}
