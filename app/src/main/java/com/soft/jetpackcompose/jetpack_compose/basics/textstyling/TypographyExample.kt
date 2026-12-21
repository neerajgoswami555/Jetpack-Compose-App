package com.soft.jetpackcompose.jetpack_compose.basics.textstyling

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// MaterialTheme.typography: the ready-made text sizes. Use these instead of hard-coding fontSize.
@Preview(showBackground = true)
@Composable
fun TypographyExample() {
    val t = MaterialTheme.typography
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("displayMedium", style = t.displayMedium)
        Text("headlineLarge", style = t.headlineLarge)
        Text("headlineMedium", style = t.headlineMedium)
        Text("titleLarge", style = t.titleLarge)
        Text("titleMedium", style = t.titleMedium)
        Text("bodyLarge", style = t.bodyLarge)
        Text("bodyMedium", style = t.bodyMedium)
        Text("bodySmall", style = t.bodySmall)
        Text("labelLarge", style = t.labelLarge)
        Text("labelSmall", style = t.labelSmall)
    }
}
