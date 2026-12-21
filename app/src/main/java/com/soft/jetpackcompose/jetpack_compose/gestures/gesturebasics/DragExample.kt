package com.soft.jetpackcompose.jetpack_compose.gestures.gesturebasics

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// draggable: movement in ONE direction (horizontal or vertical).
// detectDragGestures: movement in ANY direction, you get every drag amount and add it to a position state.
@Preview(showBackground = true)
@Composable
fun DragExample() {
    val density = LocalDensity.current
    val knobPx = with(density) { 56.dp.toPx() }
    val ballPx = with(density) { 72.dp.toPx() }

    // horizontal-only knob on a track
    var trackWidth by remember { mutableStateOf(0) }
    var knobX by remember { mutableFloatStateOf(0f) }
    val dragState = rememberDraggableState { delta ->
        knobX = (knobX + delta).coerceIn(0f, (trackWidth - knobPx).coerceAtLeast(0f))
    }

    // free ball inside an area
    var area by remember { mutableStateOf(IntSize.Zero) }
    var ball by remember { mutableStateOf(Offset.Zero) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("draggable (horizontal only)", style = MaterialTheme.typography.titleMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFFE0E0E0))
                .onSizeChanged { trackWidth = it.width }
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(knobX.roundToInt(), 0) }
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0A66B0))
                    .draggable(state = dragState, orientation = Orientation.Horizontal)
            )
        }
        val percent = if (trackWidth > knobPx) (knobX / (trackWidth - knobPx) * 100).roundToInt() else 0
        Text("Value: $percent%")

        Text("detectDragGestures (any direction)", style = MaterialTheme.typography.titleMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .border(2.dp, Color(0xFF9E9E9E), RoundedCornerShape(16.dp))
                .onSizeChanged { area = it }
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(ball.x.roundToInt(), ball.y.roundToInt()) }
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE53935))
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            ball = Offset(
                                (ball.x + dragAmount.x).coerceIn(0f, (area.width - ballPx).coerceAtLeast(0f)),
                                (ball.y + dragAmount.y).coerceIn(0f, (area.height - ballPx).coerceAtLeast(0f))
                            )
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text("Drag", color = Color.White)
            }
        }
    }
}
