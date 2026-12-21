package com.soft.jetpackcompose.jetpack_compose.basics.textfield

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@Composable
public fun P2_TextFieldExample() {

    var name = remember { mutableStateOf("") }
    TextField(
        value = name.value,
        onValueChange = {name.value = it},
        label = {
            Text(
                text = "write your name here"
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
        shape = RoundedCornerShape(15.dp)


    )
}
