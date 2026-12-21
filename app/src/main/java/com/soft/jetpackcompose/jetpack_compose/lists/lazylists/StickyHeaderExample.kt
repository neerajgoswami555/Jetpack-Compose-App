package com.soft.jetpackcompose.jetpack_compose.lists.lazylists

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// A grouped list: each letter is a header that sticks to the top while its group scrolls under it.
@OptIn(ExperimentalFoundationApi::class)
@Preview(showBackground = true)
@Composable
fun StickyHeaderExample() {
    val contacts = listOf(
        "Aarav", "Aditi", "Amit", "Anaya", "Bhavna", "Chetan", "Deepak", "Diya", "Divya",
        "Esha", "Farhan", "Gauri", "Harsh", "Isha", "Ishaan", "Kabir", "Kiara", "Meera",
        "Neha", "Nikhil", "Rohan", "Saanvi", "Sameer", "Tanvi", "Vihaan", "Yash", "Zoya"
    )
    val grouped = contacts.groupBy { it.first() }

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        grouped.forEach { (letter, names) ->
            stickyHeader(key = "header_$letter") {
                Surface(color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = letter.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
            items(names, key = { it }) { name ->
                Text(name, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp))
                HorizontalDivider()
            }
        }
    }
}
