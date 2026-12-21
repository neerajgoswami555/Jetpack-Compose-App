package com.soft.jetpackcompose.jetpack_compose.lists.lazylists

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R

// LazyVerticalGrid: rows AND columns. GridCells.Adaptive fits as many columns as the width allows.
@Preview(showBackground = true)
@Composable
fun LazyGridExample() {
    val pictures = listOf(
        R.drawable.img_mountains, R.drawable.img_sunset, R.drawable.img_forest,
        R.drawable.img_city, R.drawable.img_beach, R.drawable.img_flower
    )
    val all = (1..24).map { it to pictures[it % pictures.size] }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 110.dp),   // try GridCells.Fixed(3) for exactly 3 columns
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // an item that spans the full width, like a header
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text("Gallery (${all.size} photos)", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 4.dp))
        }
        items(all, key = { it.first }) { (number, res) ->
            Column {
                Image(
                    painter = painterResource(res),
                    contentDescription = "Photo $number",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(12.dp))
                )
                Text("Photo $number", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
