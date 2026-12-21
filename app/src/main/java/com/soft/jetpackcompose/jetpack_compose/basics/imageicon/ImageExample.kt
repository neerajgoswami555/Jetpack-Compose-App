package com.soft.jetpackcompose.jetpack_compose.basics.imageicon

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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


@Preview(showBackground = true)
@Composable
fun ImageExample() {
    // each picture is a vector drawable in res/drawable (img_*.xml)
    val images = listOf(
        "Mountains" to R.drawable.img_mountains,
        "Sunset" to R.drawable.img_sunset,
        "Forest" to R.drawable.img_forest,
        "City at night" to R.drawable.img_city,
        "Beach" to R.drawable.img_beach,
        "Flower" to R.drawable.img_flower
    )

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        images.forEach { (name, res) ->
            Text(text = name, style = MaterialTheme.typography.titleMedium)
            Image(
                painter = painterResource(res),
                contentDescription = name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(shape = RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}
