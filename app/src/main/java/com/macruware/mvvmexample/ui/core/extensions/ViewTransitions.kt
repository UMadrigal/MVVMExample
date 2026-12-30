package com.macruware.mvvmexample.ui.core.extensions

import android.transition.ChangeBounds
import android.transition.Fade
import android.transition.TransitionManager
import android.transition.TransitionSet
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible

/** Muestra u oculta la vista con un fundido, mientras sus vistas vecinas se acomodan. */
fun View.setVisibleAnimated(visible: Boolean, duration: Long = 250) {
    if (isVisible == visible) return

    (parent as? ViewGroup)?.let { container ->
        val transition = TransitionSet()
            .addTransition(Fade())
            .addTransition(ChangeBounds())
            .setDuration(duration)
        TransitionManager.beginDelayedTransition(container, transition)
    }
    isVisible = visible
}