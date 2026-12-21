package com.soft.jetpackcompose.jetpack_compose.basics.buttonvariants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Floating Action Button: the main action of a screen. Four sizes/styles.
@Preview(showBackground = true)
@Composable
fun FabExample() {
    var count by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Taps: $count", style = MaterialTheme.typography.headlineMedium)

            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SmallFloatingActionButton(onClick = { count++ }) {
                    Icon(Icons.Filled.Edit, contentDescription = "Small")
                }
                FloatingActionButton(onClick = { count++ }) {
                    Icon(Icons.Filled.Favorite, contentDescription = "Normal")
                }
                LargeFloatingActionButton(onClick = { count++ }) {
                    Icon(Icons.Filled.Add, contentDescription = "Large")
                }
            }

            Text("Small, normal and large FABs", style = MaterialTheme.typography.labelLarge)
        }

        // the usual place: bottom-right corner, with a label
        ExtendedFloatingActionButton(
            onClick = { count = 0 },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            icon = { Icon(Icons.Filled.Add, contentDescription = null) },
            text = { Text("Reset") }
        )
    }
}
