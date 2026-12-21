package com.soft.jetpackcompose.jetpack_compose.basics.imageicon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R


@Preview(showBackground = true)
@Composable
fun IConExample() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // built-in Material icon
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "person icon",
            modifier = Modifier.size(100.dp),
            tint = Color.Blue
        )

        // our own icons from res/drawable (ic_*.xml), tinted with different colours
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Icon(painterResource(R.drawable.ic_heart), "heart", Modifier.size(56.dp), tint = Color(0xFFE53935))
            Icon(painterResource(R.drawable.ic_star), "star", Modifier.size(56.dp), tint = Color(0xFFFFB300))
            Icon(painterResource(R.drawable.ic_leaf), "leaf", Modifier.size(56.dp), tint = Color(0xFF43A047))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Icon(painterResource(R.drawable.ic_sun), "sun", Modifier.size(56.dp), tint = Color(0xFFFB8C00))
            Icon(painterResource(R.drawable.ic_moon), "moon", Modifier.size(56.dp), tint = Color(0xFF5C6BC0))
            Icon(painterResource(R.drawable.ic_cloud), "cloud", Modifier.size(56.dp), tint = Color(0xFF039BE5))
        }
    }
}
