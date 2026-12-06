package org.m0skit0.android.palabros.usecase

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import org.m0skit0.android.palabros.di.koin

typealias DefinitionUseCase = (String) -> Unit

fun definition(
    context: Context = koin.get(),
    word: String
) {
    val url = "https://dle.rae.es/${word}"
    url.toUri().let { webpage ->
        Intent(Intent.ACTION_VIEW, webpage).let {
            it.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(it)
        }
    }
}
