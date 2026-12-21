package com.soft.jetpackcompose.jetpack_compose.basics.buttons

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun TextButtonExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        TextButton(
            onClick = { }
        ) {
            Text(
                text = "forgot Password",
            )
        }

        TextButton(
            onClick = { }
        ) {
            Text(
                text = "forgot Password",
            )
        }


        Text(
            text = "forgot Password",
            modifier = Modifier.clickable(onClick = {})
        )
        Text(
            text = "forgot Password",
            modifier = Modifier.clickable(onClick = {})
        )


    }
}
