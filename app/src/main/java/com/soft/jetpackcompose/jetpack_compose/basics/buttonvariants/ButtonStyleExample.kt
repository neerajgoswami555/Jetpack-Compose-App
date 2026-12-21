package com.soft.jetpackcompose.jetpack_compose.basics.buttonvariants

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

// Customising a button: shape, colours, border, elevation, enabled and a loading state.
@Preview(showBackground = true)
@Composable
fun ButtonStyleExample() {
    var loading by remember { mutableStateOf(false) }

    // when loading becomes true, wait 2 seconds and turn it off again
    androidx.compose.runtime.LaunchedEffect(loading) {
        if (loading) { delay(2000); loading = false }
    }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { }, shape = RoundedCornerShape(4.dp)) { Text("Square-ish corners") }
        Button(onClick = { }, shape = CircleShape) { Text("Fully rounded (pill)") }

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF43A047),
                contentColor = Color.White
            )
        ) { Text("Custom colours") }

        OutlinedButton(
            onClick = { },
            border = BorderStroke(2.dp, Color(0xFFE53935)),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFE53935))
        ) { Text("Custom border") }

        Button(
            onClick = { },
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp, pressedElevation = 2.dp)
        ) { Text("Bigger elevation") }

        Button(onClick = { }, enabled = false) { Text("Disabled button") }

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) { Text("Full width, taller") }

        Button(onClick = { loading = true }, enabled = !loading) {
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = Color.White
                )
                Text("  Loading...")
            } else {
                Text("Tap to load")
            }
        }
    }
}
