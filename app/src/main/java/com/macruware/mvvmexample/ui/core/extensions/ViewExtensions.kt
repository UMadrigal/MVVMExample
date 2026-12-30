package com.macruware.mvvmexample.ui.core.extensions

import android.view.View

fun View.fadeIn(duration: Long = 220) {
    alpha = 0f
    animate().alpha(1f).setDuration(duration).start()
}
