package com.soft.jetpackcompose.jetpack_compose.basics.text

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
import androidx.compose.ui.unit.sp


@Preview(showBackground = true, showSystemUi = true)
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
