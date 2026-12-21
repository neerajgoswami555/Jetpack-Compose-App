package com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// ModalBottomSheet slides up from the bottom and dims the screen behind it.
// It is only in the composition while `showSheet` is true. To close it WITH the slide-down animation,
// call sheetState.hide() first, then flip the flag when the animation has finished.
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun BottomSheetExample() {
    var showSheet by remember { mutableStateOf(false) }
    var skipPartial by remember { mutableStateOf(true) }
    var lastAction by remember { mutableStateOf("Nothing chosen yet") }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = skipPartial)
    val scope = rememberCoroutineScope()

    fun choose(action: String) {
        lastAction = action
        scope.launch { sheetState.hide() }.invokeOnCompletion { if (!sheetState.isVisible) showSheet = false }
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Button(onClick = { showSheet = true }) { Text("Open bottom sheet") }
        FilterChip(
            selected = skipPartial, onClick = { skipPartial = !skipPartial },
            label = { Text(if (skipPartial) "skipPartiallyExpanded = true" else "skipPartiallyExpanded = false") }
        )
        Text("Last action: $lastAction", style = MaterialTheme.typography.titleMedium)
        Text("Swipe the sheet down, tap outside it, or pick an action to close it.")
    }

    if (showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }, sheetState = sheetState) {
            Column(modifier = Modifier.padding(bottom = 32.dp)) {
                Text("Photo options", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
                SheetAction(Icons.Filled.Share, "Share") { choose("Share") }
                SheetAction(Icons.Filled.ContentCopy, "Copy link") { choose("Copy link") }
                SheetAction(Icons.Filled.Delete, "Delete") { choose("Delete") }
            }
        }
    }
}

@Composable
private fun SheetAction(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(icon, contentDescription = null)
        Text(label)
    }
}
