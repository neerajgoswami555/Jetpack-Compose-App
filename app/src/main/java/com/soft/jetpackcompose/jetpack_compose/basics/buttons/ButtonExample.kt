package com.soft.jetpackcompose.jetpack_compose.basics.buttons

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@Composable
private fun ButtonDemo() {
    Button(
        onClick = {

        }
    ) {
        Text(
            text = "Click me"
        )
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ButtonExample() {

    val context = LocalContext.current



    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Button(
            onClick = {
                Toast.makeText(context, "Button Clicked", Toast.LENGTH_LONG).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(all = 10.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Blue,
                containerColor = Color.Yellow
            ),
            elevation = ButtonDefaults.buttonElevation(
                hoveredElevation = 20.dp,
                pressedElevation = 15.dp,
                defaultElevation = 15.dp,
                focusedElevation = 15.dp,
                disabledElevation = 15.dp
            ),
            enabled = true,
            border = BorderStroke(2.dp, Color.Blue)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center

            ) {
//                Icon(
//                    imageVector = Icons.Default.Person,
//                    contentDescription = "",
//                    modifier = Modifier.size(60.dp)
//                )
                Text(
                    text = "Log in",
                    fontSize = 30.sp,
                    modifier = Modifier
                        .padding(10.dp,0.dp,0.dp,0.dp)
                )
            }
        }
    }


}
