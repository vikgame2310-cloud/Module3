package com.example.modul_3

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private fun waitForTag(tag: String) {
        rule.waitUntil(timeoutMillis = 15_000) {
            rule.onAllNodesWithTag(tag, useUnmergedTree = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun allThreeTasks_areDisplayed() {
        waitForTag("todo_item_3")
        rule.onNodeWithText("Купить молоко", useUnmergedTree = true).assertIsDisplayed()
        rule.onNodeWithText("Позвонить маме", useUnmergedTree = true).assertIsDisplayed()
        rule.onNodeWithText("Сделать ДЗ по Android", useUnmergedTree = true).assertIsDisplayed()
    }

    @Test
    fun checkbox_changesTaskStatus() {
        waitForTag("todo_checkbox_1")
        val checkbox = rule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true)
        checkbox.assertIsOff()
        checkbox.performClick()
        rule.waitUntil(timeoutMillis = 15_000) {
            rule.onAllNodes(hasTestTag("todo_checkbox_1") and isOn(), useUnmergedTree = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        checkbox.assertIsOn()
        rule.onNodeWithText("Выполнено: 2 из 3").assertIsDisplayed()
    }

    @Test
    fun navigation_listToDetailAndBack() {
        waitForTag("todo_item_1")
        rule.onNodeWithTag("todo_item_1").performClick()
        waitForTag("todo_detail_title")
        rule.onNodeWithTag("todo_detail_screen").assertIsDisplayed()
        rule.onNodeWithTag("todo_detail_title").assertTextEquals("Купить молоко")
        rule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        rule.onNodeWithTag("todo_back").performClick()
        waitForTag("todo_item_1")
        rule.onNodeWithTag("todo_list_screen").assertIsDisplayed()
        rule.onNodeWithTag("todo_detail_screen").assertDoesNotExist()
    }
}
