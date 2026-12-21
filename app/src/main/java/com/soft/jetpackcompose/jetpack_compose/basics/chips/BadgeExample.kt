package com.soft.jetpackcompose.jetpack_compose.basics.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Badge: a small dot or number on top of an icon (unread count, cart items...).
@Preview(showBackground = true)
@Composable
fun BadgeExample() {
    var cart by remember { mutableIntStateOf(2) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("Dot badge and number badges", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(32.dp), verticalAlignment = Alignment.CenterVertically) {
            BadgedBox(badge = { Badge() }) {
                Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
            }
            BadgedBox(badge = { Badge { Text("5") } }) {
                Icon(Icons.Filled.Email, contentDescription = "Mail")
            }
            BadgedBox(badge = { Badge { Text("99+") } }) {
                Icon(Icons.Filled.Email, contentDescription = "Mail")
            }
        }

        Text("A badge that follows a counter", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) {
            BadgedBox(
                badge = {
                    // hide the badge when the cart is empty
                    if (cart > 0) Badge { Text("$cart") }
                }
            ) {
                Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart")
            }
            Button(onClick = { cart++ }) { Text("Add item") }
            Button(onClick = { cart = 0 }) { Text("Empty cart") }
        }
    }
}
