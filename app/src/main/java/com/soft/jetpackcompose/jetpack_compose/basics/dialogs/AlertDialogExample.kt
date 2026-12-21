package com.soft.jetpackcompose.jetpack_compose.basics.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// AlertDialog: asks the user to confirm. The dialog is only drawn while showDialog is true.
@Preview(showBackground = true)
@Composable
fun AlertDialogExample() {
    var showDialog by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("No action yet") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { showDialog = true }) { Text("Delete file") }
        Text(result)
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },   // tap outside or press back
            icon = { Icon(Icons.Filled.Delete, contentDescription = null) },
            title = { Text("Delete this file?") },
            text = { Text("The file will be removed permanently. This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = { result = "Deleted"; showDialog = false }) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { result = "Cancelled"; showDialog = false }) { Text("Cancel") }
            }
        )
    }
}
