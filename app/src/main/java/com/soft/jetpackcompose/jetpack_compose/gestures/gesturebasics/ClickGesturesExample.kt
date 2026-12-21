package com.soft.jetpackcompose.jetpack_compose.gestures.gesturebasics

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// clickable = a simple tap. combinedClickable adds long press and double tap.
// pointerInput + detectTapGestures gives full control: press, release and the position of the tap.
@OptIn(ExperimentalFoundationApi::class)
@Preview(showBackground = true)
@Composable
fun ClickGesturesExample() {
    var message by remember { mutableStateOf("Try the boxes below") }
    var pressed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(message, style = MaterialTheme.typography.titleLarge)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF0A66B0))
                .combinedClickable(
                    onClick = { message = "Single tap" },
                    onLongClick = { message = "Long press" },
                    onDoubleClick = { message = "Double tap" }
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("Tap, double tap or long press me", color = Color.White)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (pressed) Color(0xFFE53935) else Color(0xFF43A047))
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            pressed = true          // finger down
                            tryAwaitRelease()       // wait until the finger is lifted
                            pressed = false
                        },
                        onTap = { offset -> message = "Tapped at x=${offset.x.roundToInt()}, y=${offset.y.roundToInt()}" }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(if (pressed) "Finger is down!" else "Press and hold me, or tap anywhere", color = Color.White)
        }
    }
}
