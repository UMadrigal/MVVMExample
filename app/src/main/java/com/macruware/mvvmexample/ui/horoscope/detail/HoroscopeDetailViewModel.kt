package com.macruware.mvvmexample.ui.horoscope.detail

import androidx.lifecycle.ViewModel
import com.macruware.mvvmexample.ui.horoscope.detail.HoroscopeDetailState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class HoroscopeDetailViewModel @Inject constructor(): ViewModel() {

    private var _state = MutableStateFlow<HoroscopeDetailState>(Loading)
    val state: StateFlow<HoroscopeDetailState> = _state

}