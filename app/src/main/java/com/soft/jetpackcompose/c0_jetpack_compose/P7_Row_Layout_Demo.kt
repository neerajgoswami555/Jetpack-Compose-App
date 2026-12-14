package com.soft.jetpackcompose.c0_jetpack_compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
public fun RowLayout() {

    Row (
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically

    ){
        Text(text = "Apple", fontSize = 20.sp)
        Text(text = "Orange", fontSize = 20.sp)
        Text(text = "Banana", fontSize = 20.sp)
    }

}


@Preview
@Composable
public fun ColumnLayout() {

    Column (

        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment =  AbsoluteAlignment.Right
    ){
        Text(text = "col_1", fontSize = 20.sp)
        Text(text = "col_2", fontSize = 20.sp)
        Text(text = "col_3", fontSize = 20.sp)

    }

}




@Preview
@Composable
public fun ColumnLayout2() {


    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment =  Alignment.CenterHorizontally
    ){
        Text(
            text = "Login here",
            fontSize = 30.sp,
            modifier = Modifier.padding(0.dp,0.dp,0.dp,10.dp)
        )

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {
                Text(
                    text = "write your name here"
                )
            },
        )

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {
                Text(
                    text = "write your Email id"
                )
            },
        )

    }


}


@Preview
@Composable
private fun BoxLayout() {
    Box (
        modifier = Modifier.fillMaxSize(),
    ){
        Text(text = "box_1", fontSize = 30.sp, modifier = Modifier.align(Alignment.TopStart))
        Text(text = "box_2", fontSize = 30.sp, modifier = Modifier.align(Alignment.TopEnd))
        Text(text = "box_3", fontSize = 30.sp, modifier = Modifier.align(Alignment.CenterStart))
        Text(text = "box_4", fontSize = 30.sp, modifier = Modifier.align(Alignment.BottomStart))
        Text(text = "box_5", fontSize = 30.sp, modifier = Modifier.align(Alignment.BottomEnd))
    }
}



@Preview(showBackground = true)
@Composable
fun VerticalColumnExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Vertical Column",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 32.dp)
        )

        Text(text = "Items are stacked top to bottom", fontSize = 16.sp)

        // Colored boxes stacked vertically
        listOf(
            Color(0xFFEF5350) to "Red",
            Color(0xFFFFA726) to "Orange",
            Color(0xFFFFEE58) to "Yellow",
            Color(0xFF66BB6A) to "Green",
            Color(0xFF42A5F5) to "Blue",
            Color(0xFFAB47BC) to "Purple"
        ).forEach { (color, name) ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(color)
                    .padding(vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = name, fontSize = 20.sp, color = Color.Black)
            }
        }

        Button(onClick = {}) {
            Text(text = "Button at the bottom")
        }
    }
}