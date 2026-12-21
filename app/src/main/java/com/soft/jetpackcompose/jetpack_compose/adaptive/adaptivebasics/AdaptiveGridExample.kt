package com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// GridCells.Adaptive(minSize) fits as many columns as it can, each at least minSize wide.
// On a phone this gives 2 columns, on a tablet or unfolded foldable it grows by itself. No width checks needed.
@Preview(showBackground = true)
@Composable
fun AdaptiveGridExample() {
    val colors = listOf(Color(0xFF0A66B0), Color(0xFF2E7D32), Color(0xFFE65100), Color(0xFF8E24AA), Color(0xFFC62828), Color(0xFF00838F))

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 150.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items((1..24).toList()) { n ->
            Box(
                modifier = Modifier
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(colors[n % colors.size])
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) { Text("Item $n", color = Color.White) }
        }
    }
}
