package com.soft.jetpackcompose.jetpack_compose.basics.textfield

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp


@Preview
@Composable
public fun TextFieldExample2() {

    var name by remember { mutableStateOf("") }
    TextField(
        value = name,
        onValueChange = {name = it},
        placeholder = {
            Text(
                text = "write your name here",
                color = Color.Blue,
            )
        },
        leadingIcon = {
            Text(
                text = "*",
                fontSize = 10.sp
            )
        },
        trailingIcon = {
            Text(
                text = "#",
                fontSize = 10.sp
            )
        },
        singleLine = true,
        shape = CircleShape,
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Blue,
            unfocusedTextColor = Color.Gray,
            errorTextColor = Color.Red,
            unfocusedContainerColor = Color.LightGray
        )



    )
}
