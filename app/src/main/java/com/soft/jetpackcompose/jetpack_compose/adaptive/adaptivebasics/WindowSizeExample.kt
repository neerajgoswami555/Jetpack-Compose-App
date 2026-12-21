package com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Adaptive UI starts with knowing how much room you have. Google groups widths into three classes:
// Compact (< 600dp, phones), Medium (600-839dp, small tablets, unfolded foldables), Expanded (840dp+, tablets).
// LocalConfiguration updates when the window changes: rotate the phone or fold/unfold it and watch.
private enum class WidthClass(val label: String, val hint: String) {
    Compact("Compact", "One column, bottom navigation bar"),
    Medium("Medium", "Two columns, navigation rail on the side"),
    Expanded("Expanded", "Three columns or list + detail, permanent drawer")
}

private fun widthClassOf(widthDp: Int) = when {
    widthDp < 600 -> WidthClass.Compact
    widthDp < 840 -> WidthClass.Medium
    else -> WidthClass.Expanded
}

@Preview(showBackground = true)
@Composable
fun WindowSizeExample() {
    val config = LocalConfiguration.current
    val widthClass = widthClassOf(config.screenWidthDp)

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Window: ${config.screenWidthDp}dp x ${config.screenHeightDp}dp", style = MaterialTheme.typography.titleLarge)
        Card {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Width class: ${widthClass.label}", style = MaterialTheme.typography.titleMedium)
                Text("Suggested layout: ${widthClass.hint}")
            }
        }
        Text("Rotate the phone, or unfold it, and this updates by itself.")
        Text("Tip: in a real app, use the material3-window-size-class library, which gives these classes for you.")
    }
}
