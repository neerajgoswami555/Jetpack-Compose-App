package com.soft.jetpackcompose.jetpack_compose.theming.themebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// A theme = a ColorScheme (light and dark versions) wrapped around your UI with MaterialTheme(...).
// Everything inside reads its colours from the closest MaterialTheme, so changing the scheme re-colours all of it.
private class Palette(val name: String, val light: ColorScheme, val dark: ColorScheme)

private fun light(primary: Long, container: Long, background: Long) = lightColorScheme(
    primary = Color(primary), onPrimary = Color.White,
    primaryContainer = Color(container), onPrimaryContainer = Color(0xFF111111),
    secondary = Color(primary), secondaryContainer = Color(container),
    background = Color(background), surface = Color(background),
    surfaceContainer = Color(container), surfaceContainerHighest = Color(container)
)

private fun dark(primary: Long, container: Long, background: Long) = darkColorScheme(
    primary = Color(primary), onPrimary = Color(0xFF101010),
    primaryContainer = Color(container), onPrimaryContainer = Color(0xFFF2F2F2),
    secondary = Color(primary), secondaryContainer = Color(container),
    background = Color(background), surface = Color(background),
    surfaceContainer = Color(container), surfaceContainerHighest = Color(container)
)

private val palettes = listOf(
    Palette("Sky", light(0xFF0A66B0, 0xFFBFE0FF, 0xFFF6FAFF), dark(0xFF8FCDFF, 0xFF0F3A5F, 0xFF0B1620)),
    Palette("Forest", light(0xFF2E7D32, 0xFFC8E6C9, 0xFFF5FAF5), dark(0xFF81C784, 0xFF1B4D1F, 0xFF0D1A0E)),
    Palette("Sunset", light(0xFFE65100, 0xFFFFE0B2, 0xFFFFF8F1), dark(0xFFFFB74D, 0xFF5D2A00, 0xFF1F140A)),
    Palette("Berry", light(0xFF8E24AA, 0xFFE9CCF2, 0xFFFCF7FD), dark(0xFFCE93D8, 0xFF48105A, 0xFF1A0F1E))
)

@Preview(showBackground = true)
@Composable
fun ThemeSwitcherExample() {
    var selected by remember { mutableStateOf(0) }
    var darkMode by remember { mutableStateOf(false) }
    val palette = palettes[selected]

    // this MaterialTheme only affects what is inside it, not the rest of the app
    MaterialTheme(colorScheme = if (darkMode) palette.dark else palette.light) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    palettes.forEachIndexed { i, p ->
                        FilterChip(selected = selected == i, onClick = { selected = i }, label = { Text(p.name) })
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Dark mode", color = MaterialTheme.colorScheme.onBackground)
                    Switch(checked = darkMode, onCheckedChange = { darkMode = it })
                }

                // a small sample screen, drawn with theme colours only
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("${palette.name} theme", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                        Text("Every colour here comes from MaterialTheme.colorScheme.", color = MaterialTheme.colorScheme.onSurface)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { }) { Text("Filled") }
                            FilledTonalButton(onClick = { }) { Text("Tonal") }
                            OutlinedButton(onClick = { }) { Text("Outlined") }
                        }
                    }
                }
                FloatingActionButton(onClick = { }) { Icon(Icons.Filled.Add, contentDescription = "Add") }
            }
        }
    }
}
