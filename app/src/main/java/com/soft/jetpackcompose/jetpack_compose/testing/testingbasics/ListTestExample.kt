package com.soft.jetpackcompose.jetpack_compose.testing.testingbasics

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Lazy lists only compose what is on screen, so a test must scroll first:
// onNodeWithTag("list").performScrollToIndex(40), then assert item_40 is displayed.
@Preview(showBackground = true)
@Composable
fun ListTestExample() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items((0 until 50).toList()) { index ->
            Card(modifier = Modifier.fillMaxWidth().testTag("item_$index")) {
                Text("Item $index", modifier = Modifier.padding(20.dp))
            }
        }
    }
}
