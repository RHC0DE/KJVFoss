package com.kjvfoss.app.ui.main

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/** UI tests for [com.kjvfoss.app.ui.main.MainScreen]. */
class MainScreenTest {

  @get:Rule val composeTestRule = createAndroidComposeRule<ComponentActivity>()

  @Before
  fun setup() {
    composeTestRule.setContent { MainScreen() }
  }

  @Test
  fun localBibleIsLoaded() {
    waitForBibleLoaded()
    composeTestRule.onNodeWithText("Genesis").assertExists()
  }

  @Test
  fun loadingAnimationFinishesWhenBibleIsLoaded() {
    composeTestRule.waitUntil(timeoutMillis = 10_000) {
      composeTestRule.onAllNodesWithText("Loading the KJV…").fetchSemanticsNodes().isNotEmpty()
    }
    composeTestRule.onNodeWithText("Loading the KJV…").assertExists()

    waitForBibleLoaded()
    composeTestRule.onNodeWithText("Loading the KJV…").assertDoesNotExist()
  }

  @Test
  fun insightTabIsRemoved() {
    waitForBibleLoaded()
    composeTestRule.onNodeWithText("Insight").assertDoesNotExist()
  }

  @Test
  fun referenceSearchFiltersVersesAndCanBeCleared() {
    waitForBibleLoaded()
    composeTestRule.onNodeWithText("Book chapter:verse").performTextInput("Genesis 1:1")
    composeTestRule.onAllNodesWithText(
      "In the beginning God created the heaven and the earth.",
    ).assertCountEquals(2)
    composeTestRule.onNodeWithText(
      "And the earth was without form, and void; and darkness [was] upon the face of the deep. " +
        "And the Spirit of God moved upon the face of the waters.",
    ).assertDoesNotExist()

    composeTestRule.onNodeWithContentDescription("Clear reference search").performClick()
    composeTestRule.onNodeWithText(
      "And the earth was without form, and void; and darkness [was] upon the face of the deep. " +
        "And the Spirit of God moved upon the face of the waters.",
    ).assertExists()
  }

  @Test
  fun partialBookSearchShowsChapterPreviews() {
    waitForBibleLoaded()
    composeTestRule.onNodeWithText("Book chapter:verse").performTextInput("Joh")
    composeTestRule.onNodeWithText("John").performClick()
    composeTestRule.onNodeWithText("John 1", substring = true).assertExists()
    composeTestRule.onNodeWithText("In the beginning was the Word", substring = true).assertExists()
  }

  private fun waitForBibleLoaded() {
    composeTestRule.waitUntil(timeoutMillis = 10_000) {
      composeTestRule.mainClock.advanceTimeBy(16)
      composeTestRule.onAllNodesWithText("Genesis", substring = true).fetchSemanticsNodes().isNotEmpty()
    }
  }
}
