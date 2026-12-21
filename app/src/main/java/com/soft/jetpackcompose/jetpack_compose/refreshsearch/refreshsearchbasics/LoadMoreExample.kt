package com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

// "Infinite scroll": when the user gets close to the end, load the next page.
// derivedStateOf turns "which item is last visible" into one Boolean, so we only react when it flips.
@Preview(showBackground = true)
@Composable
fun LoadMoreExample() {
    val items = remember { mutableStateListOf<String>().apply { addAll((1..20).map { "Post $it" }) } }
    val listState = rememberLazyListState()
    var loading by remember { mutableStateOf(false) }

    val nearEnd by remember {
        derivedStateOf {
            val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisible >= items.size - 3
        }
    }

    LaunchedEffect(nearEnd) {
        if (nearEnd && !loading && items.size < 100) {
            loading = true
            delay(1200)                                  // pretend network call
            val start = items.size
            items.addAll((start + 1..start + 20).map { "Post $it" })
            loading = false
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(items) { _, item ->
            Card(modifier = Modifier.fillMaxWidth()) { Text(item, modifier = Modifier.padding(20.dp)) }
        }
        if (loading) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}
