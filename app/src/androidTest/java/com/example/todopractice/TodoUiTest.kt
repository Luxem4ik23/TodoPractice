package com.example.todopractice

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private fun waitForTodo(id: Int) {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("todo_card_$id")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
    }

    @Test
    fun allThreeTodosAreDisplayed() {
        waitForTodo(1)

        for (id in 1..3) {
            composeRule.onNodeWithTag("todo_list")
                .performScrollToNode(hasTestTag("todo_card_$id"))
            composeRule.onNodeWithTag("todo_card_$id").assertIsDisplayed()
        }
    }

    @Test
    fun checkboxChangesStatus() {
        waitForTodo(1)

        composeRule.onNodeWithTag("todo_checkbox_1").assertIsOff()
        composeRule.onNodeWithTag("todo_checkbox_1").performClick()
        composeRule.onNodeWithTag("todo_checkbox_1").assertIsOn()
    }

    @Test
    fun navigationFromListToDetailAndBackWorks() {
        waitForTodo(1)

        composeRule.onNodeWithTag("todo_card_1").performClick()
        composeRule.onNodeWithText("Назад").assertIsDisplayed()
        composeRule.onNodeWithText("Назад").performClick()
        composeRule.onNodeWithText("Список задач").assertIsDisplayed()
    }
}