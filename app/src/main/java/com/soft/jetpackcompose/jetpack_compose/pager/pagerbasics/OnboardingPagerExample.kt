package com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics

import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R
import kotlinx.coroutines.launch

private class OnboardingPage(val image: Int, val title: String, val text: String)

// The classic onboarding flow: pages + dots + Skip / Next / Get started.
@Preview(showBackground = true)
@Composable
fun OnboardingPagerExample() {
    val pages = listOf(
        OnboardingPage(R.drawable.img_mountains, "Explore", "Find new places and ideas every day."),
        OnboardingPage(R.drawable.img_beach, "Relax", "Save your favourites and come back anytime."),
        OnboardingPage(R.drawable.img_flower, "Grow", "Track your progress and keep improving.")
    )
    val state = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()
    val last = state.currentPage == pages.size - 1
    var finished by remember { mutableStateOf(false) }

    if (finished) {
        Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Welcome! Onboarding finished.", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = { finished = false; scope.launch { state.scrollToPage(0) } }) { Text("Show again") }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(state = state, modifier = Modifier.weight(1f)) { page ->
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(pages[page].image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(260.dp).clip(RoundedCornerShape(24.dp))
                )
                Text(pages[page].title, style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(top = 24.dp))
                Text(pages[page].text, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp, start = 24.dp, end = 24.dp))
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 16.dp)) {
            repeat(pages.size) { i ->
                Box(
                    Modifier.size(if (state.currentPage == i) 24.dp else 10.dp, 10.dp).clip(CircleShape)
                        .background(if (state.currentPage == i) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
                )
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = { finished = true }, enabled = !last) { Text(if (last) "" else "Skip") }
            Button(onClick = {
                if (last) finished = true else scope.launch { state.animateScrollToPage(state.currentPage + 1) }
            }) { Text(if (last) "Get started" else "Next") }
        }
    }
}
