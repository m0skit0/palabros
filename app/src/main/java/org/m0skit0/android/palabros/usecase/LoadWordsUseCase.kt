package org.m0skit0.android.palabros.usecase

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.withContext
import org.m0skit0.android.palabros.data.LoadWordsRepository
import org.m0skit0.android.palabros.di.NAMED_PLAY_GRID_STATE_FLOW
import org.m0skit0.android.palabros.di.koin
import org.m0skit0.android.palabros.state.PlayGridState
import org.m0skit0.android.palabros.state.updateState

fun interface LoadWordsUseCase : suspend () -> Unit

suspend fun loadWordsUseCase(
    loadWordsRepository: LoadWordsRepository = koin.get(),
    playGridState: MutableStateFlow<PlayGridState> = koin.get(NAMED_PLAY_GRID_STATE_FLOW),
    dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    withContext(dispatcher) {
        playGridState.updateState { copy(isLoading = true) }
        loadWordsRepository()
        playGridState.updateState { copy(isLoading = false) }
    }
}
