package com.soft.jetpackcompose.jetpack_compose.animation.basicanimations

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.Image
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R

// Crossfade and AnimatedContent: animate when the CONTENT is replaced by different content.
@Preview(showBackground = true)
@Composable
fun CrossfadeExample() {
    val pictures = listOf("Sunset" to R.drawable.img_sunset, "Forest" to R.drawable.img_forest, "Beach" to R.drawable.img_beach)
    var selected by remember { mutableIntStateOf(0) }
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Crossfade: pictures fade into each other", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pictures.forEachIndexed { i, (name, _) ->
                FilterChip(selected = selected == i, onClick = { selected = i }, label = { Text(name) })
            }
        }
        Crossfade(targetState = selected, label = "picture") { index ->
            Image(
                painter = painterResource(pictures[index].second),
                contentDescription = pictures[index].first,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
        }

        Text("AnimatedContent: the number slides up", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 8.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { count++ }) { Text("+1") }
            AnimatedContent(
                targetState = count,
                transitionSpec = {
                    (slideInVertically { height -> height } + fadeIn()) togetherWith
                        (slideOutVertically { height -> -height } + fadeOut())
                },
                label = "counter"
            ) { value ->
                Text("$value", style = MaterialTheme.typography.displayMedium)
            }
        }
    }
}
