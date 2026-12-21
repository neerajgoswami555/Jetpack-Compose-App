package com.soft.jetpackcompose.jetpack_compose.testing.testingbasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// The real tests live in app/src/androidTest/.../ComposeExamplesTest.kt (they run on a device or emulator:
// right-click the file in Android Studio > Run, or ./gradlew connectedAndroidTest).
// This screen just shows the shape of a Compose UI test.
private const val SAMPLE = """@get:Rule
val rule = createComposeRule()

@Test
fun validLogin_showsWelcome() {
    rule.setContent { LoginFormExample() }               // 1. arrange: show the UI

    rule.onNodeWithTag("email")                          // 2. act: find nodes, act on them
        .performTextInput("neeraj@mail.com")
    rule.onNodeWithTag("password")
        .performTextInput("secret1")
    rule.onNodeWithTag("loginButton").performClick()

    rule.onNodeWithTag("message")                        // 3. assert
        .assertTextEquals("Welcome, neeraj@mail.com")
}

@Test
fun counter_incrementsThreeTimes() {
    rule.setContent { CounterTestExample() }
    repeat(3) { rule.onNodeWithTag("increment").performClick() }
    rule.onNodeWithTag("counter").assertTextEquals("Count: 3")
}"""

@Preview(showBackground = true)
@Composable
fun TestCodeExample() {
    Column(modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Anatomy of a Compose UI test", style = MaterialTheme.typography.titleLarge)
        Text("Finders: onNodeWithTag, onNodeWithText, onNodeWithContentDescription")
        Text("Actions: performClick, performTextInput, performScrollToIndex")
        Text("Assertions: assertIsDisplayed, assertTextEquals, assertIsEnabled")
        Text(
            SAMPLE,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            color = Color(0xFFE0E0E0),
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Color(0xFF263238)).padding(12.dp)
        )
    }
}
