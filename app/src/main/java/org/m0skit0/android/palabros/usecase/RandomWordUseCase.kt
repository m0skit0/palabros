package org.m0skit0.android.palabros.usecase

import kotlinx.coroutines.flow.MutableStateFlow
import org.m0skit0.android.palabros.di.NAMED_PLAY_GRID_STATE_FLOW
import org.m0skit0.android.palabros.di.koin
import org.m0skit0.android.palabros.log.log
import org.m0skit0.android.palabros.state.PlayGridState
import org.m0skit0.android.palabros.state.updateState

fun interface RandomWordUseCase : () -> Unit

fun randomWordUseCase(
    playGridState: MutableStateFlow<PlayGridState> = koin.get(NAMED_PLAY_GRID_STATE_FLOW),
) {
    playGridState.value.wordDictionary.random().also { randomWord ->
        playGridState.updateState { copy(secretWord = randomWord, isLoading = false) }
        log("Palabra secreta: $randomWord")
    }
}
