package com.soft.jetpackcompose.jetpack_compose.layouts.modifiers

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@Composable
fun ModifierExample() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color.LightGray,
                shape = RoundedCornerShape(10.dp))
            .padding(all = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ){

        Row(
            Modifier
                .fillMaxWidth()
                .background(
                    color = Color.Yellow,
                    shape = RoundedCornerShape(10.dp))
                .padding(all = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ){
            Text(text = "block_11", fontSize = 20.sp)
            Text(text = "block_12", fontSize = 20.sp)
            Text(text = "block_13", fontSize = 20.sp)
        }

        Box(
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                    color = Color.Yellow,
                    shape = RoundedCornerShape(20.dp),)
                .clickable(onClick = {})
                .border(
                    width = 5.dp,
                    color = Color.Red,
                    shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center,
        ){
            Text(text = "Box", fontSize = 30.sp)
        }



        Row(
            Modifier
                .fillMaxWidth()
                .background(
                    color = Color.Yellow,
                    shape = RoundedCornerShape(10.dp))
                .padding(all = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ){
            Text(text = "block_31", fontSize = 20.sp)
            Text(text = "block_32", fontSize = 20.sp)
            Text(text = "block_33", fontSize = 20.sp)
        }


    }




}
