package com.soft.jetpackcompose.jetpack_compose.basics.buttons

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R


//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun IconButtonExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        IconButton(
            onClick = { }
        ) {
//            Icon(
//                imageVector = Icons.Default.Home,
//                contentDescription = "Go to home"
//            )
        }

        IconButton(
            onClick = { }
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Go to home"
            )
        }

        // icon buttons using our own drawables
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            IconButton(onClick = { }) {
                Icon(painterResource(R.drawable.ic_heart), "Like", Modifier.size(32.dp), tint = Color(0xFFE53935))
            }
            IconButton(onClick = { }) {
                Icon(painterResource(R.drawable.ic_star), "Favourite", Modifier.size(32.dp), tint = Color(0xFFFFB300))
            }
            IconButton(onClick = { }) {
                Icon(painterResource(R.drawable.ic_leaf), "Eco", Modifier.size(32.dp), tint = Color(0xFF43A047))
            }
        }

        Icon(
            painter = painterResource(R.drawable.ic_cloud),
            contentDescription = "Clickable cloud",
            modifier = Modifier
                .size(48.dp)
                .clickable(onClick = {}),
            tint = Color(0xFF039BE5)
        )
    }
}
