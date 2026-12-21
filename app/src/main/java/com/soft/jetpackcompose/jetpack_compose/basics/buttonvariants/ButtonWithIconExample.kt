package com.soft.jetpackcompose.jetpack_compose.basics.buttonvariants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R

// An icon placed before the label. ButtonDefaults.IconSize and IconSpacing keep it correctly sized.
@Preview(showBackground = true)
@Composable
fun ButtonWithIconExample() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { }) {
            Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
            Text("Send", modifier = Modifier.padding(start = ButtonDefaults.IconSpacing))
        }

        OutlinedButton(onClick = { }) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
            Text("Add item", modifier = Modifier.padding(start = ButtonDefaults.IconSpacing))
        }

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935))
        ) {
            Icon(Icons.Filled.Delete, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
            Text("Delete", modifier = Modifier.padding(start = ButtonDefaults.IconSpacing))
        }

        // our own drawable (res/drawable/ic_heart.xml) on a TextButton
        TextButton(onClick = { }) {
            Icon(
                painter = painterResource(R.drawable.ic_heart),
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize),
                tint = Color(0xFFE53935)
            )
            Text("Like", modifier = Modifier.padding(start = ButtonDefaults.IconSpacing))
        }

        // icon AFTER the label
        Button(onClick = { }) {
            Text("Next")
            Icon(
                Icons.Filled.Send,
                contentDescription = null,
                modifier = Modifier
                    .padding(start = ButtonDefaults.IconSpacing)
                    .size(ButtonDefaults.IconSize)
            )
        }
    }
}
