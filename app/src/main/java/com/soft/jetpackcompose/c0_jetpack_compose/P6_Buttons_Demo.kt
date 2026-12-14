package com.soft.jetpackcompose.c0_jetpack_compose

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreen() {


    val context = LocalContext.current

    var userName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {


        Text(
            text = "Login Here",
            fontSize = 30.sp,
        )

        Spacer(modifier = Modifier.size(30.dp))

        OutlinedTextField(
            value = userName,
            onValueChange = {userName = it},
            label = {Text(text = "Username or Email")},
            placeholder = { Text(text = "write your username or email",) },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(all = 10.dp),
        )

        Spacer(modifier = Modifier.size(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = {Text(text = "Password")},
            placeholder = { Text(text = "write your password",) },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(all = 10.dp),

        )

        Spacer(modifier = Modifier.size(16.dp))


        Button(
            onClick = {
                Toast.makeText(context, "Button Clicked", Toast.LENGTH_LONG).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(all = 10.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(
                pressedElevation = 15.dp,
                defaultElevation = 15.dp,
            ),
            enabled = userName.isNotEmpty() && email.isNotEmpty()
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center

            ) {
                Text(
                    text = "Log in",
                    fontSize = 20.sp,

                )
            }
        }

    }
}


@Composable
private fun TextButtonExample() {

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


//@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun IconButtonExample() {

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
                contentDescription = "Go to home2"
            )
        }

        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Go to home",
            modifier = Modifier.clickable(onClick = {})
        )

        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Go to home",
            modifier = Modifier.clickable(onClick = {})
        )
    }
}