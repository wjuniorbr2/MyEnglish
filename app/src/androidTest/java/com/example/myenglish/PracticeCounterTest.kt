package com.example.myenglish

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import com.example.myenglish.data.WrittenHomeworkSentence
import com.example.myenglish.screens.PracticeMenu
import com.example.myenglish.screens.WrittenPracticeScreen
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import java.util.UUID

class PracticeCounterTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun endingOneWrittenSessionCountsOnceForMultipleAnswers() {
        assumeTrue("Run UI fixtures with reporting disconnected", BuildConfig.REPORT_URL.isBlank())
        val student = "QA Counter ${UUID.randomUUID()}"
        compose.setContent {
            var practicing by remember { mutableStateOf(false) }
            if (practicing) {
                WrittenPracticeScreen(
                    name = "Lesson 8", studentName = "QA C.", studentIdentity = student,
                    sentences = arrayOf(WrittenHomeworkSentence("Olá", "Hello")),
                    back = { practicing = false }
                )
            } else {
                PracticeMenu("Lesson 8", student, { practicing = true }, {}, {}, {})
            }
        }

        compose.onNodeWithContentDescription("0 completed written practice sessions").assertExists()
        compose.onNodeWithText("Written practice").performClick()
        compose.onNodeWithText("Back").performScrollTo().performClick()
        compose.onNodeWithContentDescription("0 completed written practice sessions").assertExists()

        compose.onNodeWithText("Written practice").performClick()
        compose.onNode(hasSetTextAction()).performTextInput("Hello")
        compose.onNodeWithText("Next sentence").performScrollTo().performClick()
        compose.onNode(hasSetTextAction()).performTextInput("Hello")
        compose.onNodeWithText("Back").performScrollTo().performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodes(SemanticsMatcher.expectValue(
                androidx.compose.ui.semantics.SemanticsProperties.ContentDescription,
                listOf("1 completed written practice sessions")
            )).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithContentDescription("0 completed listening practice sessions").assertExists()
        compose.onNodeWithContentDescription("0 completed spoken practice sessions").assertExists()
    }
}
