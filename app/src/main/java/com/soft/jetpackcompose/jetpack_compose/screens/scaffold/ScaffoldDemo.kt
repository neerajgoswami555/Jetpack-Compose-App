package com.soft.jetpackcompose.jetpack_compose.screens.scaffold

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.ui.theme.BottomBarColor
import com.soft.jetpackcompose.ui.theme.BottomBarSelected
import com.soft.jetpackcompose.ui.theme.BottomBarUnselect
import com.soft.jetpackcompose.ui.theme.CardColors
import com.soft.jetpackcompose.ui.theme.FabColor
import com.soft.jetpackcompose.ui.theme.FabContentColor
import com.soft.jetpackcompose.ui.theme.ScaffoldBackground
import com.soft.jetpackcompose.ui.theme.ScaffoldContent
import com.soft.jetpackcompose.ui.theme.SnackbarAction
import com.soft.jetpackcompose.ui.theme.SnackbarColor
import com.soft.jetpackcompose.ui.theme.SnackbarTextColor
import com.soft.jetpackcompose.ui.theme.TopBarColor
import com.soft.jetpackcompose.ui.theme.TopBarContent
import kotlinx.coroutines.launch


@Preview(showBackground = true)
@Composable
private fun ColorfulScaffoldPreview() {
    P13_Scaffold_Demo()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun P13_Scaffold_Demo() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        // 1. modifier
        modifier = Modifier.fillMaxSize(),

        // 2. topBar
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Colorful Scaffold", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { /* open drawer */ }) {
                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = { /* search */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { /* more */ }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "More")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = TopBarColor,
                    titleContentColor = TopBarContent,
                    navigationIconContentColor = TopBarContent,
                    actionIconContentColor = TopBarContent
                )
            )
        },

        // 3. bottomBar
        bottomBar = {
            NavigationBar(
                containerColor = BottomBarColor,
                contentColor = BottomBarUnselect
            ) {
                val items = listOf(
                    "Home" to Icons.Filled.Home,
                    "Profile" to Icons.Filled.Person,
                    "Settings" to Icons.Filled.Settings
                )
                items.forEachIndexed { index, (label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = BottomBarSelected,
                            indicatorColor = BottomBarSelected,
                            unselectedIconColor = BottomBarUnselect,
                            unselectedTextColor = BottomBarUnselect
                        )
                    )
                }
            }
        },

        // 4. snackbarHost
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = SnackbarColor,
                    contentColor = SnackbarTextColor,
                    actionColor = SnackbarAction,
                    dismissActionContentColor = SnackbarTextColor,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        },

        // 5. floatingActionButton
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "FAB clicked!",
                            actionLabel = "UNDO",
                            withDismissAction = true
                        )
                    }
                },
                containerColor = FabColor,
                contentColor = FabContentColor,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 16.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add")
            }
        },

        // 6. floatingActionButtonPosition
        //    FabPosition.Start / Center / End / EndOverlay
        floatingActionButtonPosition = FabPosition.End,

        // 7. containerColor  (background of the whole Scaffold)
        containerColor = ScaffoldBackground,

        // 8. contentColor  (default color for content inside the Scaffold)
        contentColor = ScaffoldContent,

        // 9. contentWindowInsets  (insets the Scaffold hands to `content` via paddingValues)
        contentWindowInsets = WindowInsets.safeDrawing,

        // 10. content
        content = { innerPadding: PaddingValues ->
            ScaffoldBody(innerPadding, selectedTab)
        }
    )
}

@Composable
private fun ScaffoldBody(innerPadding: PaddingValues, selectedTab: Int) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding) // always apply the Scaffold's padding
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Selected tab: $selectedTab",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            items(CardColors.withIndex().toList()) { (index, color) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = color,
                        contentColor = Color(0xFF212121)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Card ${index + 1}", fontWeight = FontWeight.Bold)
                        Text("Content sits between the colored top and bottom bars.")
                    }
                }
            }
        }
    }
}
