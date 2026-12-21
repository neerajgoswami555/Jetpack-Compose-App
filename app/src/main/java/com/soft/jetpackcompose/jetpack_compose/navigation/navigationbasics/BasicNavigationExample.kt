package com.soft.jetpackcompose.jetpack_compose.navigation.navigationbasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Navigation Compose in 3 parts:
//   1. NavController  - remembers where we are and does the navigating (navigate / popBackStack)
//   2. NavHost        - the place on screen where the current screen is drawn
//   3. composable()   - registers a route (a String name) and the screen that goes with it
@Preview(showBackground = true)
@Composable
fun BasicNavigationExample() {
    val navController = rememberNavController()
    val route = navController.currentBackStackEntryAsState().value?.destination?.route

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            ScreenContent("Home screen", "Current route: $route") {
                Button(onClick = { navController.navigate("details") }) { Text("Go to Details") }
                Button(onClick = { navController.navigate("settings") }) { Text("Go to Settings") }
            }
        }
        composable("details") {
            ScreenContent("Details screen", "Current route: $route") {
                Button(onClick = { navController.navigate("settings") }) { Text("Go to Settings") }
                OutlinedButton(onClick = { navController.popBackStack() }) { Text("Back") }
            }
        }
        composable("settings") {
            ScreenContent("Settings screen", "Current route: $route") {
                OutlinedButton(onClick = { navController.popBackStack() }) { Text("Back (one step)") }
                // go straight back to the first screen, removing everything above it
                Button(onClick = { navController.popBackStack("home", inclusive = false) }) { Text("Back to Home") }
            }
        }
    }
}

@Composable
private fun ScreenContent(title: String, subtitle: String, buttons: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Text(subtitle, style = MaterialTheme.typography.bodyMedium)
        buttons()
    }
}
