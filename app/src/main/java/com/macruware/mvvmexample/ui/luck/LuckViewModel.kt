package com.macruware.mvvmexample.ui.luck

import androidx.lifecycle.ViewModel
import com.macruware.mvvmexample.ui.luck.providers.RandomCardProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class LuckViewModel @Inject constructor(
    private val randomCardProvider: RandomCardProvider
) : ViewModel() {

    private val _state = MutableStateFlow<LuckState>(LuckState.Roulette(randomCardProvider.getLucky()))
    val state: StateFlow<LuckState> = _state

    fun showPrediction() {
        _state.value = LuckState.Prediction(_state.value.card)
    }

    fun backToRoulette() {
        _state.value = LuckState.Roulette(randomCardProvider.getLucky())
    }
}