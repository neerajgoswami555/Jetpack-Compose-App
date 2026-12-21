package com.soft.jetpackcompose

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performTextInput
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.CounterTestExample
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.ListTestExample
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.LoginFormExample
import org.junit.Rule
import org.junit.Test

class ComposeExamplesTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun validLogin_showsWelcome() {
        rule.setContent { LoginFormExample() }
        rule.onNodeWithTag("email").performTextInput("neeraj@mail.com")
        rule.onNodeWithTag("password").performTextInput("secret1")
        rule.onNodeWithTag("loginButton").performClick()
        rule.onNodeWithTag("message").assertTextEquals("Welcome, neeraj@mail.com")
    }

    @Test
    fun invalidLogin_showsError() {
        rule.setContent { LoginFormExample() }
        rule.onNodeWithTag("email").performTextInput("not-an-email")
        rule.onNodeWithTag("password").performTextInput("123")
        rule.onNodeWithTag("loginButton").performClick()
        rule.onNodeWithTag("message").assertTextEquals("Invalid email or password")
    }

    @Test
    fun counter_incrementsThreeTimes() {
        rule.setContent { CounterTestExample() }
        repeat(3) { rule.onNodeWithTag("increment").performClick() }
        rule.onNodeWithTag("counter").assertTextEquals("Count: 3")
    }

    @Test
    fun counter_resetGoesBackToZero() {
        rule.setContent { CounterTestExample() }
        rule.onNodeWithTag("increment").performClick()
        rule.onNodeWithTag("reset").performClick()
        rule.onNodeWithTag("counter").assertTextEquals("Count: 0")
    }

    @Test
    fun list_scrollsToItem40() {
        rule.setContent { ListTestExample() }
        rule.onNodeWithTag("list").performScrollToIndex(40)
        rule.onNodeWithTag("item_40").assertIsDisplayed()
    }
}
