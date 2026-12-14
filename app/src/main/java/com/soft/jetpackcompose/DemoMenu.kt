package com.soft.jetpackcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.BorderColor
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.SmartButton
import androidx.compose.material.icons.filled.TableRows
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.soft.jetpackcompose.c0_jetpack_compose.*

private const val MENU_ROUTE = "menu"

/**
 * One card in the menu.
 * Set [hasOwnScaffold] for demos that draw their own Scaffold, so they get the whole screen.
 */
private class Demo(
    val route: String,
    val section: String,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val hasOwnScaffold: Boolean = false,
    val content: @Composable () -> Unit
)

private const val BASICS = "Basics"
private const val LAYOUTS = "Layouts"
private const val COMPONENTS = "Components"
private const val SCREENS = "Screens and feedback"

// To add a new practice screen, add one entry here.
private val demos = listOf(
    Demo("text", BASICS, "Text", "P1 - Styles and fonts", Icons.Filled.TextFields) { P1_TextExample() },
    Demo("textfield", BASICS, "TextField", "P2 - Text input", Icons.Filled.Edit) { P2_TextFieldExample() },
    Demo("textfield2", BASICS, "TextField 2", "P2 - More text input", Icons.Filled.Edit) { TextFieldExample2() },
    Demo("outlined_textfield", BASICS, "Outlined TextField", "P3 - Bordered input", Icons.Filled.BorderColor) { P3_TextFieldOutLineExample() },
    Demo("image", BASICS, "Image", "P4 - Clip and scale", Icons.Filled.Image) { ImageExample() },
    Demo("icon", BASICS, "Icon", "P4 - Material icons", Icons.Filled.Face) { IConExample() },
    Demo("buttons", BASICS, "Buttons", "P6 - Button styles", Icons.Filled.SmartButton) { ButtonExample() },
    Demo("row", LAYOUTS, "Row", "P7 - Side by side", Icons.Filled.ViewColumn) { RowLayout() },
    Demo("column", LAYOUTS, "Column", "P8 - Top to bottom", Icons.Filled.TableRows) { ColumnLayout1() },
    Demo("box", LAYOUTS, "Box", "P9 - Stacked content", Icons.Filled.Layers) { BoxLayout2() },
    Demo("modifiers", LAYOUTS, "Modifiers", "P10 - Layout modifiers", Icons.Filled.Tune) { ModifierExample() },
    Demo("card", COMPONENTS, "Card", "P11 - Card UI", Icons.Filled.CreditCard) { CardExample() },
    Demo("card2", COMPONENTS, "Card 2", "P11 - Another card", Icons.Filled.CreditCard) { CardExample2() },
    Demo("login", SCREENS, "Login screen", "P6 - Sign-in form", Icons.Filled.Lock) { LoginScreen() },
    Demo("scaffold", SCREENS, "Scaffold", "P13 - Bars, FAB and list", Icons.Filled.Dashboard, hasOwnScaffold = true) { P13_Scaffold_Demo() },
    Demo("scaffold2", SCREENS, "Scaffold 2", "P14 - FAB and content", Icons.Filled.Dashboard, hasOwnScaffold = true) { P14_Scaffold_Demo2() },
    Demo("toast", SCREENS, "Toast", "P15 - Short pop-up message", Icons.Filled.ChatBubble) { Icon_Click_Toast_Demo() },
    Demo("snackbar", SCREENS, "SnackBar", "P15 - Message with action", Icons.Filled.Notifications, hasOwnScaffold = true) { SnackBar_Demo() }
)

@Composable
fun DemoApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = MENU_ROUTE) {
        composable(MENU_ROUTE) {
            DemoMenuScreen(
                onDemoClick = { route ->
                    navController.navigate(route) { launchSingleTop = true }
                }
            )
        }

        demos.forEach { demo ->
            composable(demo.route) {
                if (demo.hasOwnScaffold) {
                    demo.content()
                } else {
                    DemoScreen(
                        title = demo.title,
                        onBack = { navController.popBackStack(MENU_ROUTE, inclusive = false) },
                        content = demo.content
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DemoMenuScreen(onDemoClick: (String) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeTopAppBar(
                title = { Text("Compose practice", fontWeight = FontWeight.Bold) },
                scrollBehavior = scrollBehavior,
                modifier = Modifier.headerShadow(),
                colors = headerColors()
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            demos.groupBy { it.section }.forEach { (section, sectionDemos) ->
                item(key = section) {
                    Text(
                        text = section,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 4.dp, top = 16.dp, bottom = 4.dp)
                    )
                }
                items(sectionDemos, key = { it.route }) { demo ->
                    DemoCard(demo = demo, onClick = { onDemoClick(demo.route) })
                }
            }
        }
    }
}

@Composable
private fun DemoCard(demo: Demo, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(
                    imageVector = demo.icon,
                    contentDescription = null,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(demo.title, style = MaterialTheme.typography.titleMedium)
                Text(
                    demo.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DemoScreen(title: String, onBack: () -> Unit, content: @Composable () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.headerShadow(),
                colors = headerColors(),
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            content()
        }
    }
}

/** Header background and text colours. Change them here. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun headerColors() = TopAppBarDefaults.topAppBarColors(
    containerColor = MaterialTheme.colorScheme.primaryContainer,
    scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer,
    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
)

/** Coloured shadow under the header. Change the colour or elevation here. */
@Composable
private fun Modifier.headerShadow(): Modifier {
    val shadowColor = MaterialTheme.colorScheme.primary
    return shadow(
        elevation = 12.dp,
        ambientColor = shadowColor,
        spotColor = shadowColor
    )
}
