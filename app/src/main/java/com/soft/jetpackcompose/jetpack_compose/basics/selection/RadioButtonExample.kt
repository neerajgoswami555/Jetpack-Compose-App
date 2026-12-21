package com.soft.jetpackcompose.jetpack_compose.basics.selection

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// RadioButton: only ONE option of the group can be selected at a time.
@Preview(showBackground = true)
@Composable
fun RadioButtonExample() {
    val sizes = listOf("Small", "Medium", "Large")
    var selected by remember { mutableStateOf(sizes[1]) }

    Column(modifier = Modifier
        .padding(16.dp)
        .selectableGroup()) {
        Text("Choose a size", style = MaterialTheme.typography.titleLarge)

        sizes.forEach { size ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = size == selected,
                        onClick = { selected = size },
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = size == selected, onClick = null)
                Text(text = size, modifier = Modifier.padding(start = 8.dp, top = 12.dp, bottom = 12.dp))
            }
        }

        Text("You chose: $selected", modifier = Modifier.padding(top = 16.dp))
    }
}
