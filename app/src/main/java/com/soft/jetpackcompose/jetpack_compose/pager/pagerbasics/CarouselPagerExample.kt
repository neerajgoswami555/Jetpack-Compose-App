package com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.soft.jetpackcompose.R
import kotlin.math.absoluteValue

// A carousel: contentPadding lets the neighbours peek in from the sides, and the distance of each page
// from the centre (currentPageOffsetFraction) drives its scale and fade while you swipe.
@Preview(showBackground = true)
@Composable
fun CarouselPagerExample() {
    val images = listOf(
        R.drawable.img_mountains, R.drawable.img_sunset, R.drawable.img_forest,
        R.drawable.img_city, R.drawable.img_beach, R.drawable.img_flower
    )
    val state = rememberPagerState(pageCount = { images.size })

    Column(modifier = Modifier.fillMaxSize().padding(vertical = 24.dp)) {
        Text("Swipe the cards", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(start = 16.dp, bottom = 16.dp))
        HorizontalPager(
            state = state,
            contentPadding = PaddingValues(horizontal = 56.dp),
            pageSpacing = 16.dp,
            modifier = Modifier.fillMaxWidth().height(380.dp)
        ) { page ->
            val distance = ((state.currentPage - page) + state.currentPageOffsetFraction).absoluteValue.coerceIn(0f, 1f)
            Image(
                painter = painterResource(images[page]),
                contentDescription = "Picture ${page + 1}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        val s = lerp(0.85f, 1f, 1f - distance)
                        scaleX = s
                        scaleY = s
                        alpha = lerp(0.5f, 1f, 1f - distance)
                    }
                    .clip(RoundedCornerShape(24.dp))
            )
        }
        Text("Picture ${state.currentPage + 1} of ${images.size}", modifier = Modifier.padding(16.dp))
    }
}
