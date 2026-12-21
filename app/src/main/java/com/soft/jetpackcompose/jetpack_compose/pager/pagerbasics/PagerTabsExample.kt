package com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// Swipe tabs (like WhatsApp or Play Store): a TabRow and a pager that share the same PagerState.
// Tapping a tab scrolls the pager; swiping the pager moves the tab indicator.
@Preview(showBackground = true)
@Composable
fun PagerTabsExample() {
    val titles = listOf("Chats", "Status", "Calls")
    val state = rememberPagerState(pageCount = { titles.size })
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = state.currentPage) {
            titles.forEachIndexed { index, title ->
                Tab(
                    selected = state.currentPage == index,
                    onClick = { scope.launch { state.animateScrollToPage(index) } },
                    text = { Text(title) }
                )
            }
        }
        HorizontalPager(state = state, modifier = Modifier.weight(1f).fillMaxWidth()) { page ->
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(titles[page], style = MaterialTheme.typography.headlineLarge)
                Text("Swipe left or right, or tap a tab", modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}
