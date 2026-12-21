package com.soft.jetpackcompose.jetpack_compose.performance.performancebasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private class RunCounter(var count: Int = 0)

// Where you READ a state decides what re-runs when it changes.
// Reading it in the composable body (alpha = state.value) re-runs the whole composable on every change.
// Reading it inside a lambda such as graphicsLayer { alpha = state.value } defers the read to the draw phase,
// so nothing recomposes at all. This matters for fast-changing values: scroll offsets, animations, sliders.
@Composable
private fun ReadInBody(alpha: State<Float>) {
    val counter = remember { RunCounter() }
    counter.count++
    val value = alpha.value                                    // read during composition
    Column {
        Box(modifier = Modifier.fillMaxWidth().height(60.dp).graphicsLayer(alpha = value).background(Color(0xFFC62828)))
        Text("Read in the body: composed ${counter.count} time(s)")
    }
}

@Composable
private fun ReadInLambda(alpha: State<Float>) {
    val counter = remember { RunCounter() }
    counter.count++
    Column {
        Box(modifier = Modifier.fillMaxWidth().height(60.dp).graphicsLayer { this.alpha = alpha.value }.background(Color(0xFF2E7D32)))
        Text("Read in a lambda: composed ${counter.count} time(s)")
    }
}

@Preview(showBackground = true)
@Composable
fun DeferredReadExample() {
    val alpha = remember { mutableFloatStateOf(1f) }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Drag the slider and watch both boxes fade. Then compare the counters.")
        Slider(value = alpha.floatValue, onValueChange = { alpha.floatValue = it })
        ReadInBody(alpha)
        ReadInLambda(alpha)
    }
}
