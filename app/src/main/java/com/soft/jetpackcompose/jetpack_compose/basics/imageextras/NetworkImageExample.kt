package com.soft.jetpackcompose.jetpack_compose.basics.imageextras

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.SubcomposeAsyncImage
import com.soft.jetpackcompose.R

// Coil's AsyncImage downloads a picture from a URL. Needs the INTERNET permission in AndroidManifest.xml
// and the coil-compose + coil-network-okhttp libraries in build.gradle.kts.
@Preview(showBackground = true)
@Composable
fun NetworkImageExample() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("AsyncImage with placeholder", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        AsyncImage(
            model = "https://picsum.photos/id/237/600/400",
            contentDescription = "A dog from the internet",
            placeholder = painterResource(R.drawable.img_mountains), // shown while loading
            error = painterResource(R.drawable.img_sunset),          // shown if it fails (e.g. no internet)
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Text("SubcomposeAsyncImage with a loading spinner", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        SubcomposeAsyncImage(
            model = "https://picsum.photos/id/1015/600/400",
            contentDescription = "A river from the internet",
            contentScale = ContentScale.Crop,
            loading = {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth()) {
                    CircularProgressIndicator(modifier = Modifier.size(36.dp))
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Text("A wrong URL shows the error picture", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        AsyncImage(
            model = "https://picsum.photos/this-does-not-exist.jpg",
            contentDescription = "Broken link",
            error = painterResource(R.drawable.img_sunset),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(16.dp))
        )
    }
}
