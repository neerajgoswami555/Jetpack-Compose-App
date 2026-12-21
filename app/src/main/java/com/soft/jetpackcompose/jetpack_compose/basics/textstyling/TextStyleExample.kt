package com.soft.jetpackcompose.jetpack_compose.basics.textstyling

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Every visual property of Text: size, weight, colour, style, decoration, spacing, font family.
@Preview(showBackground = true)
@Composable
fun TextStyleExample() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Font size 28sp", fontSize = 28.sp)
        Text("Bold text", fontWeight = FontWeight.Bold)
        Text("Light text", fontWeight = FontWeight.Light)
        Text("Italic text", fontStyle = FontStyle.Italic)
        Text("Coloured text", color = Color(0xFFE53935))
        Text("Underlined text", textDecoration = TextDecoration.Underline)
        Text("Strikethrough text", textDecoration = TextDecoration.LineThrough)
        Text("L E T T E R   S P A C I N G", letterSpacing = 4.sp)
        Text("Monospace font", fontFamily = FontFamily.Monospace)
        Text("Serif font", fontFamily = FontFamily.Serif)
        Text(
            text = "Many styles in one TextStyle",
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0A66B0),
                letterSpacing = 1.sp,
                textDecoration = TextDecoration.Underline
            )
        )
    }
}
