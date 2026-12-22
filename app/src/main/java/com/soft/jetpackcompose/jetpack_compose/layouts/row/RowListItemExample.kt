package com.soft.jetpackcompose.jetpack_compose.layouts.row

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R

// The most common real use of Row: a list item = leading image + Column of texts (weight 1) + trailing action.
// The weighted Column takes all free width, which pushes the trailing widget to the far right edge.
@Preview(showBackground = true)
@Composable
fun RowListItemExample() {
    var notifications by remember { mutableStateOf(true) }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.img_profile), contentDescription = "Profile photo",
                    contentScale = ContentScale.Crop, modifier = Modifier.size(56.dp).clip(CircleShape)
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Neeraj Goswami", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Lead Launcher Developer, working on a very long job title here", maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                IconButton(onClick = { }) { Icon(Icons.Filled.Call, contentDescription = "Call") }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFF9A825))
                    Spacer(Modifier.width(16.dp))
                    Text("Favourites", modifier = Modifier.weight(1f))
                    Text("12", color = MaterialTheme.colorScheme.outline)
                }
                HorizontalDivider()
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Notifications", modifier = Modifier.weight(1f))
                    Switch(checked = notifications, onCheckedChange = { notifications = it })
                }
            }
        }
        Text("Both rows use weight(1f) on the text, so the trailing widget stays at the right edge.")
    }
}
