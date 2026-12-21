package com.soft.jetpackcompose.jetpack_compose.theming.themebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Shapes = the corner styles of the theme: extraSmall, small, medium, large, extraLarge.
// Cards, text fields, dialogs and sheets pick their shape from here. Buttons are "full" (pill) by default,
// so here the Button is told to use MaterialTheme.shapes.small explicitly.
@Preview(showBackground = true)
@Composable
fun ShapesThemeExample() {
    val options = listOf(
        "Default" to MaterialTheme.shapes,
        "Sharp" to Shapes(
            extraSmall = RoundedCornerShape(0.dp), small = RoundedCornerShape(0.dp), medium = RoundedCornerShape(0.dp),
            large = RoundedCornerShape(0.dp), extraLarge = RoundedCornerShape(0.dp)
        ),
        "Round" to Shapes(
            extraSmall = RoundedCornerShape(12.dp), small = RoundedCornerShape(20.dp), medium = RoundedCornerShape(32.dp),
            large = RoundedCornerShape(40.dp), extraLarge = RoundedCornerShape(48.dp)
        ),
        "Cut" to Shapes(
            extraSmall = CutCornerShape(6.dp), small = CutCornerShape(10.dp), medium = CutCornerShape(16.dp),
            large = CutCornerShape(24.dp), extraLarge = CutCornerShape(32.dp)
        )
    )
    var selected by remember { mutableStateOf(0) }

    MaterialTheme(shapes = options[selected].second) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                options.forEachIndexed { i, (name, _) ->
                    FilterChip(selected = selected == i, onClick = { selected = i }, label = { Text(name) })
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Text("Card: uses shapes.medium", modifier = Modifier.padding(24.dp))
            }
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Text("ElevatedCard: uses shapes.medium", modifier = Modifier.padding(24.dp))
            }
            OutlinedTextField(
                value = "",
                onValueChange = { },
                label = { Text("TextField: uses shapes.extraSmall") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { }, shape = MaterialTheme.shapes.small) {
                Text("Button with shapes.small")
            }
        }
    }
}
