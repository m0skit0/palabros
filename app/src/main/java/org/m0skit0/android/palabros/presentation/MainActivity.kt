package org.m0skit0.android.palabros.presentation

import android.content.pm.ActivityInfo
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.m0skit0.android.palabros.presentation.playgrid.PlayGrid
import org.m0skit0.android.palabros.theme.PalabrosTheme
import org.m0skit0.android.palabros.usecase.LoadWordsUseCase
import org.m0skit0.android.palabros.usecase.OnKeyClickedUseCase
import org.m0skit0.android.palabros.usecase.RandomWordUseCase
import org.m0skit0.android.palabros.usecase.ResetStateUseCase

@ExperimentalFoundationApi
class MainActivity : ComponentActivity(), KoinComponent {

    private val onKeyClickedUseCase: OnKeyClickedUseCase by inject()
    private val loadWordsUseCase: LoadWordsUseCase by inject()
    private val randomWordUseCase: RandomWordUseCase by inject()
    private val resetStateUseCase: ResetStateUseCase by inject()

    // The game board and keyboard currently require a portrait layout.
    @SuppressLint("SourceLockedOrientationActivity")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        lifecycleScope.launch {
            loadWordsUseCase()
            randomWordUseCase()
        }
        setContent {
            PalabrosTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colors.primary)
                        .safeDrawingPadding()
                ) {
                    PlayGrid(
                        onKeyClick = onKeyClickedUseCase,
                        onReset = resetStateUseCase,
                    )
                }
            }
        }
    }
}
