package com.soft.jetpackcompose.jetpack_compose.basics.buttonvariants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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

// The five Material 3 button types, from most to least emphasis.
@Preview(showBackground = true)
@Composable
fun ButtonTypesExample() {
    var last by remember { mutableStateOf("Nothing tapped yet") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { last = "Button" }) { Text("Button (filled)") }
        FilledTonalButton(onClick = { last = "FilledTonalButton" }) { Text("FilledTonalButton") }
        ElevatedButton(onClick = { last = "ElevatedButton" }) { Text("ElevatedButton") }
        OutlinedButton(onClick = { last = "OutlinedButton" }) { Text("OutlinedButton") }
        TextButton(onClick = { last = "TextButton" }) { Text("TextButton") }

        Text("Last tapped: $last", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 16.dp))
    }
}
