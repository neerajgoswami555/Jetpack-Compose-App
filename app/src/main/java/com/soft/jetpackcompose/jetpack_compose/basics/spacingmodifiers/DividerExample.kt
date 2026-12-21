package com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Divider: a thin line that separates content.
@Preview(showBackground = true)
@Composable
fun DividerExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Default divider", style = MaterialTheme.typography.titleMedium)
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
        Text("Thick, coloured divider")
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 12.dp),
            thickness = 4.dp,
            color = Color(0xFF0A66B0)
        )
        Text("Divider with side padding")
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp, horizontal = 48.dp))

        Text("Vertical divider between items")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Home", modifier = Modifier.weight(1f))
            VerticalDivider(modifier = Modifier.fillMaxHeight())
            Text("Search", modifier = Modifier.weight(1f).padding(start = 16.dp))
            VerticalDivider(modifier = Modifier.fillMaxHeight())
            Text("Profile", modifier = Modifier.weight(1f).padding(start = 16.dp))
        }
    }
}
