package org.m0skit0.android.palabros.log

import android.util.Log

fun interface Logger : (String) -> Unit

fun log(message: String) {
    Log.d("PALABROS", message)
}

fun log(exception: Exception) {
    Log.e("PALABROS", "Error", exception)
}
