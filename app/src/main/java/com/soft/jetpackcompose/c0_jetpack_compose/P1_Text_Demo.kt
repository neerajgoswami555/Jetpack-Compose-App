package com.soft.jetpackcompose.c0_jetpack_compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.soft.jetpackcompose.ui.theme.MyAppTheme


@Preview(showBackground = true, showSystemUi = true)
@Composable
public fun P1_TextExample() {

    Text(
        text = "Hii, i am here",
        color = Color.Blue,
        textAlign = TextAlign.Center,
        fontSize = 30.sp,
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        letterSpacing = 5.sp,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier
            .padding(5.dp, 5.dp, 5.dp, 5.dp)
            .clickable{}
    )
}


@Composable
public fun TextExampleParameter(name: String, modifier: Modifier = Modifier) {

    Text(
        text = "hii! my name is $name",
        color = Color.Blue,
        textAlign = TextAlign.Center,
        fontSize = 30.sp,
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        letterSpacing = 5.sp,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
    )
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyAppTheme {
        Greeting("Android")
    }
}