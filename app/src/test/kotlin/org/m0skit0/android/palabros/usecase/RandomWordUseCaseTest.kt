package org.m0skit0.android.palabros.usecase

import android.util.Log
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.collections.shouldContain
import io.kotest.assertions.throwables.shouldThrow
import io.mockk.every
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import kotlinx.coroutines.flow.MutableStateFlow
import org.m0skit0.android.palabros.state.PlayGridState

class RandomWordUseCaseTest : StringSpec({
    beforeEach {
        mockkStatic(Log::class)
        every { Log.d(any(), any()) } returns 0
    }

    afterEach {
        unmockkStatic(Log::class)
    }

    "selects a dictionary word and stops loading without changing other state" {
        val words = listOf("perro", "gatos")
        val state = MutableStateFlow(
            PlayGridState(wordDictionary = words, isLoading = true, grid = listOf(listOf('a')))
        )

        randomWordUseCase(state)

        words shouldContain state.value.secretWord
        state.value.isLoading shouldBe false
        state.value.wordDictionary shouldBe words
        state.value.grid shouldBe listOf(listOf('a'))
    }

    "empty dictionary throws without changing state" {
        val initial = PlayGridState(secretWord = "perro")
        val state = MutableStateFlow(initial)

        shouldThrow<NoSuchElementException> { randomWordUseCase(state) }

        (state.value === initial) shouldBe true
    }
})
