package com.soft.jetpackcompose.jetpack_compose.basics.textstyling

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// AnnotatedString: different styles inside ONE Text.
@Preview(showBackground = true)
@Composable
fun AnnotatedStringExample() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = buildAnnotatedString {
                append("Hello ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color(0xFF0A66B0))) {
                    append("Jetpack")
                }
                append(" ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color(0xFF43A047))) {
                    append("Compose")
                }
                append("!")
            },
            fontSize = 24.sp
        )

        Text(
            text = buildAnnotatedString {
                append("Price: ")
                withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough, color = Color.Gray)) {
                    append("\u20B9999")
                }
                append("  ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color(0xFFE53935), fontSize = 26.sp)) {
                    append("\u20B9499")
                }
            },
            fontSize = 18.sp
        )

        Text(
            text = buildAnnotatedString {
                append("E = mc")
                withStyle(SpanStyle(fontSize = 12.sp, baselineShift = androidx.compose.ui.text.style.BaselineShift.Superscript)) {
                    append("2")
                }
                append("   H")
                withStyle(SpanStyle(fontSize = 12.sp, baselineShift = androidx.compose.ui.text.style.BaselineShift.Subscript)) {
                    append("2")
                }
                append("O")
            },
            fontSize = 24.sp
        )
    }
}
