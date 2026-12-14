package com.soft.jetpackcompose.c0_jetpack_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R


@Preview
@Composable
fun ImageExample() {

    Image(
        painter = painterResource(R.drawable.ic_launcher_background),
        contentDescription = "image of elephat",
        modifier = Modifier
            .padding(all = 16.dp)
            .clip(shape = RoundedCornerShape(20.dp))
            .size(300.dp),
        contentScale = ContentScale.Crop

    )

}


@Preview
@Composable
fun IConExample() {


    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "file icon",
            modifier = Modifier.size(100.dp),
            tint = Color.Blue

        )
    }
}