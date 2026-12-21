package com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// A "select" / spinner field: a read-only text field that opens a menu of choices.
// The text field cannot receive taps by itself when readOnly, so a transparent clickable Box covers it.
@Composable
private fun SelectField(label: String, options: List<String>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedTextField(
            value = selected, onValueChange = { }, readOnly = true,
            label = { Text(label) },
            trailingIcon = { Icon(Icons.Filled.ArrowDropDown, contentDescription = "Open $label list") },
            modifier = Modifier.fillMaxWidth()
        )
        Box(modifier = Modifier.matchParentSize().clickable { expanded = true })   // the tap target
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, modifier = Modifier.fillMaxWidth(0.9f)) {
            options.forEach { option ->
                DropdownMenuItem(text = { Text(option) }, onClick = { onSelect(option); expanded = false })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectFieldExample() {
    var country by remember { mutableStateOf("India") }
    var language by remember { mutableStateOf("English") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Your profile", style = MaterialTheme.typography.headlineMedium)
        SelectField("Country", listOf("India", "Nepal", "Sri Lanka", "Bangladesh", "Bhutan"), country) { country = it }
        SelectField("Language", listOf("English", "Hindi", "Kannada", "Tamil", "Bengali"), language) { language = it }
        Text("Selected: $country, $language")
    }
}
