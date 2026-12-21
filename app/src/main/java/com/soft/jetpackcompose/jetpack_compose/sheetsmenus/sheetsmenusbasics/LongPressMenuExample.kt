package com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Context menu: long-press a row to open a menu for THAT row.
// `menuFor` holds which item has its menu open (or null), so only one menu is ever open.
@OptIn(ExperimentalFoundationApi::class)
@Preview(showBackground = true)
@Composable
fun LongPressMenuExample() {
    val notes = remember { mutableStateListOf("Buy milk", "Call the bank", "Finish Compose demo", "Book tickets", "Water plants") }
    var menuFor by remember { mutableStateOf<String?>(null) }
    var pinned by remember { mutableStateOf<String?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Long-press a note for options. Pinned: ${pinned ?: "none"}")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(notes, key = { it }) { note ->
                Box {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .combinedClickable(onClick = { }, onLongClick = { menuFor = note })
                    ) { Text(note, modifier = Modifier.padding(20.dp)) }

                    DropdownMenu(expanded = menuFor == note, onDismissRequest = { menuFor = null }) {
                        DropdownMenuItem(text = { Text("Pin") }, onClick = { pinned = note; menuFor = null })
                        DropdownMenuItem(text = { Text("Delete") }, onClick = {
                            notes.remove(note)
                            if (pinned == note) pinned = null
                            menuFor = null
                        })
                    }
                }
            }
        }
    }
}
