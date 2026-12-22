package com.gchaos.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.gchaos.app.ui.FirstPageScreen
import com.gchaos.app.ui.theme.GChaosTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class FirstPageScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displaysRedFaceAndChalChalHaveButton() {
        var clicked = false

        composeTestRule.setContent {
            GChaosTheme {
                FirstPageScreen(onChalChalHaveClick = { clicked = true })
            }
        }

        composeTestRule
            .onNodeWithContentDescription("Red 2D cartoon face of Jethalal")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("chal chal have")
            .assertIsDisplayed()
            .performClick()

        assertTrue(clicked)
    }
}
