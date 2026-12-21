package com.soft.jetpackcompose.jetpack_compose.lists.lazylists

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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

private class Photo(val title: String, val res: Int)

// LazyRow: the same idea as LazyColumn, but it scrolls sideways (carousels, categories, stories).
@Preview(showBackground = true)
@Composable
fun LazyRowExample() {
    val photos = listOf(
        Photo("Mountains", R.drawable.img_mountains),
        Photo("Sunset", R.drawable.img_sunset),
        Photo("Forest", R.drawable.img_forest),
        Photo("City", R.drawable.img_city),
        Photo("Beach", R.drawable.img_beach),
        Photo("Flower", R.drawable.img_flower)
    )

    Column(
        modifier = Modifier.padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Big cards", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 16.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(photos, key = { it.title }) { photo ->
                Column {
                    Image(
                        painter = painterResource(photo.res),
                        contentDescription = photo.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.width(220.dp).height(150.dp).clip(RoundedCornerShape(16.dp))
                    )
                    Text(photo.title, modifier = Modifier.padding(top = 4.dp))
                }
            }
        }

        Text("Small thumbnails", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // repeating the list shows that only the visible items are drawn
            items(photos + photos + photos) { photo ->
                Image(
                    painter = painterResource(photo.res),
                    contentDescription = photo.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.width(80.dp).height(80.dp).clip(RoundedCornerShape(12.dp))
                )
            }
        }
    }
}
