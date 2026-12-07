package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MainActivityStartupTest {

  @get:Rule
  val composeRule = createAndroidComposeRule<MainActivity>()

  @Test
  fun `main activity launches onboarding and navigates through core journey`() {
    composeRule.waitUntil(timeoutMillis = 5000L) {
      composeRule.onAllNodes(hasTestTag("welcome_start_button")).fetchSemanticsNodes().isNotEmpty()
    }

    composeRule.onNodeWithTag("welcome_start_button").performScrollTo().assertIsDisplayed().performClick()
    composeRule.waitForIdle()

    composeRule.onNodeWithTag("parental_consent_checkbox").performScrollTo().performClick()
    composeRule.onNodeWithTag("onboarding_step1_next").performScrollTo().performClick()
    composeRule.waitForIdle()

    composeRule.onNodeWithTag("onboarding_step2_next").performScrollTo().performClick()
    composeRule.waitForIdle()

    // Complete 6 assessment questions
    repeat(6) {
      composeRule.onNodeWithTag("assessment_option_1").performScrollTo().performClick()
      composeRule.onNodeWithTag("assessment_next_button").performScrollTo().performClick()
      composeRule.waitForIdle()
    }

    composeRule.onNodeWithTag("enter_finpath_button").performScrollTo().assertIsDisplayed().performClick()
    composeRule.waitUntil(timeoutMillis = 5000L) {
      composeRule.onAllNodes(hasTestTag("home_recommended_card")).fetchSemanticsNodes().isNotEmpty()
    }
    composeRule.onNodeWithTag("home_recommended_card").assertIsDisplayed()

    // Navigate to Profile and switch Voice Language to Hindi
    composeRule.onNodeWithTag("nav_profile").performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("voice_lang_hindi").performScrollTo().performClick()
    composeRule.waitUntil(timeoutMillis = 5000L) {
      try {
        composeRule.onNodeWithText("Play Hindi Voice Sample").assertExists()
        true
      } catch (_: AssertionError) {
        false
      }
    }
    composeRule.onNodeWithText("Play Hindi Voice Sample").performScrollTo().assertIsDisplayed()

    // Navigate to Practice and verify tools render
    composeRule.onNodeWithTag("nav_practice").performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("practice_tab_savings_goal").performScrollTo().performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithText("Savings Goal Calculator").assertIsDisplayed()
  }
}
