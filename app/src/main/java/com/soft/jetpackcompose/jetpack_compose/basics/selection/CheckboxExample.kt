package com.soft.jetpackcompose.jetpack_compose.basics.selection

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Checkbox: each option is independent, so you can tick any number of them.
@Preview(showBackground = true)
@Composable
fun CheckboxExample() {
    val hobbies = listOf("Cricket", "Music", "Coding", "Travel")
    // one Boolean state per option
    val checked = remember { hobbies.map { mutableStateOf(false) } }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Pick your hobbies", style = MaterialTheme.typography.titleLarge)

        hobbies.forEachIndexed { i, name ->
            var isChecked by checked[i]
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isChecked = !isChecked },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = isChecked, onCheckedChange = { isChecked = it })
                Text(name)
            }
        }

        val picked = hobbies.filterIndexed { i, _ -> checked[i].value }
        Text(
            text = if (picked.isEmpty()) "Nothing selected" else "Selected: " + picked.joinToString(", "),
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}
