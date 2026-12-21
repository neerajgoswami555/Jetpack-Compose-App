package com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// HorizontalPager = swipeable pages. The PagerState tells you which page is showing (currentPage)
// and lets you move programmatically (animateScrollToPage). pageCount is a lambda so it can change.
@Preview(showBackground = true)
@Composable
fun PagerBasicsExample() {
    val colors = listOf(Color(0xFF0A66B0), Color(0xFF43A047), Color(0xFFE65100), Color(0xFF8E24AA), Color(0xFFE53935))
    val state = rememberPagerState(pageCount = { colors.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(state = state, modifier = Modifier.fillMaxWidth().height(260.dp), pageSpacing = 12.dp) { page ->
            Box(
                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(20.dp)).background(colors[page]),
                contentAlignment = Alignment.Center
            ) {
                Text("Page ${page + 1}", color = Color.White, style = MaterialTheme.typography.headlineLarge)
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                   // page indicator dots
            repeat(colors.size) { i ->
                Box(
                    Modifier.size(if (state.currentPage == i) 14.dp else 10.dp).clip(CircleShape)
                        .background(if (state.currentPage == i) MaterialTheme.colorScheme.primary else Color(0xFFBDBDBD))
                )
            }
        }

        Text("currentPage = ${state.currentPage}")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { scope.launch { state.animateScrollToPage(0) } }) { Text("First") }
            OutlinedButton(onClick = { scope.launch { state.animateScrollToPage(state.pageCount - 1) } }) { Text("Last") }
            Button(onClick = { scope.launch { state.animateScrollToPage((state.currentPage + 1) % state.pageCount) } }) { Text("Next") }
        }
    }
}
