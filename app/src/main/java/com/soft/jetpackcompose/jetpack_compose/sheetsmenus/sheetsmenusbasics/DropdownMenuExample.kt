package com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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

// The classic "three dots" overflow menu. DropdownMenu must sit in the SAME Box as the button that opens it,
// because it appears anchored to that parent. `expanded` is plain state: true shows it, false hides it.
@Preview(showBackground = true)
@Composable
fun DropdownMenuExample() {
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Nothing selected") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Holiday photos", style = MaterialTheme.typography.titleLarge)
            Box {
                IconButton(onClick = { expanded = true }) { Icon(Icons.Filled.MoreVert, contentDescription = "More options") }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    DropdownMenuItem(
                        text = { Text("Edit") }, leadingIcon = { Icon(Icons.Filled.Edit, contentDescription = null) },
                        onClick = { selected = "Edit"; expanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Share") }, leadingIcon = { Icon(Icons.Filled.Share, contentDescription = null) },
                        onClick = { selected = "Share"; expanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Settings") }, leadingIcon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                        onClick = { selected = "Settings"; expanded = false }
                    )
                    HorizontalDivider()
                    DropdownMenuItem(
                        text = { Text("Delete", color = MaterialTheme.colorScheme.error) },
                        leadingIcon = { Icon(Icons.Filled.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error) },
                        onClick = { selected = "Delete"; expanded = false }
                    )
                }
            }
        }
        Text("Chosen: $selected")
    }
}
