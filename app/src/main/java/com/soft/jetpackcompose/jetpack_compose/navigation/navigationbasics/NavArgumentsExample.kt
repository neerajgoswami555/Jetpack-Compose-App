package com.soft.jetpackcompose.jetpack_compose.navigation.navigationbasics

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

private class Product(val id: Int, val name: String, val price: Int)

// Passing data to the next screen: put it in the route ("product/{id}/{name}") and read it back from the entry.
// Pass only small values (ids, names), not whole objects. The next screen can load the rest by id.
@Preview(showBackground = true)
@Composable
fun NavArgumentsExample() {
    val products = listOf(Product(1, "Laptop", 55000), Product(2, "Headphones", 3500), Product(3, "Smart watch", 8000), Product(4, "Keyboard", 1800))
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "products") {
        composable("products") {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Tap a product", style = MaterialTheme.typography.titleLarge)
                products.forEach { product ->
                    Card(modifier = Modifier.fillMaxWidth().clickable {
                        // Uri.encode makes names with spaces or slashes safe inside a route
                        navController.navigate("product/${product.id}/${Uri.encode(product.name)}?price=${product.price}")
                    }) {
                        Text(product.name, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }

        composable(
            route = "product/{id}/{name}?price={price}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                navArgument("name") { type = NavType.StringType },
                navArgument("price") { type = NavType.IntType; defaultValue = 0 }   // optional argument
            )
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: -1
            val name = entry.arguments?.getString("name").orEmpty()
            val price = entry.arguments?.getInt("price") ?: 0

            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(name, style = MaterialTheme.typography.headlineMedium)
                Text("Product id: $id")
                Text("Price: \u20B9$price")
                Button(onClick = { navController.popBackStack() }) { Text("Back") }
            }
        }
    }
}
