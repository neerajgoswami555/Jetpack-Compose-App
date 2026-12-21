package com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Modifiers are applied in order, top to bottom. Change the order and the result changes.
@Preview(showBackground = true)
@Composable
fun ClickableBorderExample() {
    var taps by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Tap me ($taps)",
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))          // 1. cut the corners
                .background(Color(0xFFE3F2FD))            // 2. fill the shape
                .border(2.dp, Color(0xFF0A66B0), RoundedCornerShape(12.dp)) // 3. outline
                .clickable { taps++ }                     // 4. make it tappable (ripple stays inside the corners)
                .padding(horizontal = 24.dp, vertical = 16.dp) // 5. space inside
        )

        Text(
            text = "padding BEFORE background (space outside)",
            modifier = Modifier
                .padding(8.dp)
                .background(Color(0xFFFFE0B2))
                .padding(16.dp)
        )

        Text(
            text = "padding AFTER background only (no outer space)",
            modifier = Modifier
                .background(Color(0xFFC8E6C9))
                .padding(16.dp)
        )

        Text(
            text = "Dashed look using a thick border",
            modifier = Modifier
                .border(BorderStroke(3.dp, Color(0xFFE53935)), RoundedCornerShape(50))
                .padding(horizontal = 20.dp, vertical = 10.dp)
        )
    }
}
