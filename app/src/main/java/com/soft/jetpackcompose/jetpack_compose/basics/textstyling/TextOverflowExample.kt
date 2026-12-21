package com.soft.jetpackcompose.jetpack_compose.basics.textstyling

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val LONG_TEXT =
    "Jetpack Compose is Android's modern toolkit for building native UI. " +
        "It simplifies and accelerates UI development with less code, powerful tools and intuitive Kotlin APIs."

// Long text: limit the lines, show "..." when it is cut, and align it.
@Preview(showBackground = true)
@Composable
fun TextOverflowExample() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Label("maxLines = 1, overflow = Ellipsis")
        Text(LONG_TEXT, maxLines = 1, overflow = TextOverflow.Ellipsis)

        Label("maxLines = 2, overflow = Ellipsis")
        Text(LONG_TEXT, maxLines = 2, overflow = TextOverflow.Ellipsis)

        Label("TextAlign.Start")
        Text(LONG_TEXT, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start, maxLines = 2)

        Label("TextAlign.Center")
        Text(LONG_TEXT, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, maxLines = 2)

        Label("TextAlign.End")
        Text(LONG_TEXT, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End, maxLines = 2)

        Label("TextAlign.Justify + lineHeight")
        Text(LONG_TEXT, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Justify, lineHeight = 26.sp)
    }
}

@Composable
private fun Label(text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
}
