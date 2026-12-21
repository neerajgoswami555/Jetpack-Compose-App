package com.soft.jetpackcompose.jetpack_compose.basics.imageextras

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R

// ContentScale: how the picture is fitted inside its box. The red border is the box.
@Preview(showBackground = true)
@Composable
fun ContentScaleExample() {
    val options = listOf(
        "Crop (fills the box, cuts the edges)" to ContentScale.Crop,
        "Fit (whole picture, keeps ratio)" to ContentScale.Fit,
        "FillBounds (stretches to the box)" to ContentScale.FillBounds,
        "FillWidth" to ContentScale.FillWidth,
        "FillHeight" to ContentScale.FillHeight,
        "Inside (only shrinks if too big)" to ContentScale.Inside,
        "None (original size)" to ContentScale.None
    )

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach { (label, scale) ->
            Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Image(
                painter = painterResource(R.drawable.img_mountains),
                contentDescription = label,
                contentScale = scale,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .border(2.dp, Color(0xFFE53935))
            )
        }
    }
}
