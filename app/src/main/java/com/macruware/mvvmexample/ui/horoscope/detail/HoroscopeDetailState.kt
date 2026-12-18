package com.macruware.mvvmexample.ui.horoscope.detail

sealed class HoroscopeDetailState {
    data object Loading: HoroscopeDetailState()
    data class Success(val prediction: String, val sign: String, val image: String): HoroscopeDetailState()
    data class Error(val error: String): HoroscopeDetailState()
}