package com.soft.jetpackcompose.jetpack_compose.basics.outlinedtextfield

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp


@Preview
@Composable
public fun P3_TextFieldOutLineExample() {

    var name = remember { mutableStateOf("") }
    OutlinedTextField(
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
                fontSize = 30.sp
            )
        },
        trailingIcon = {
            Text(
                text = "#",
                fontSize = 20.sp
            )
        },
        singleLine = true,
        shape = CircleShape,
        //shape = RoundedCornerShape(15.dp)


    )
}
