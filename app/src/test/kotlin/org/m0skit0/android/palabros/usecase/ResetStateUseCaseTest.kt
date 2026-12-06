package org.m0skit0.android.palabros.usecase

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.flow.MutableStateFlow
import org.m0skit0.android.palabros.state.PlayGridState

class ResetStateUseCaseTest : StringSpec({
    "resets game state, preserves dictionary, and selects a new word afterwards" {
        val words = listOf("perro", "gatos")
        val state = MutableStateFlow(
            PlayGridState(
                isLoading = false,
                isFinished = true,
                isWon = true,
                secretWord = "perro",
                grid = listOf(listOf('p')),
                greenLetters = listOf('p'),
                wordDictionary = words
            )
        )
        var calls = 0

        resetStateUseCase(
            randomWordUseCase = {
                calls++
                state.value.wordDictionary shouldBe words
                state.value.isLoading shouldBe true
                state.value.isFinished shouldBe false
                state.value.isWon shouldBe false
                state.value.secretWord shouldBe ""
                state.value.grid shouldBe listOf(emptyList())
                state.value.greenLetters shouldBe emptyList()
                state.value = state.value.copy(secretWord = "gatos", isLoading = false)
            },
            playGridState = state
        )

        calls shouldBe 1
        state.value.secretWord shouldBe "gatos"
        state.value.isLoading shouldBe false
        state.value.wordDictionary shouldBe words
    }
})
