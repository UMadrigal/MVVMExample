package com.macruware.mvvmexample.ui.horoscope.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.macruware.mvvmexample.domain.HoroscopeRepository
import com.macruware.mvvmexample.domain.model.HoroscopeModel
import com.macruware.mvvmexample.domain.usecases.GetHoroscopeDetailUseCase
import com.macruware.mvvmexample.ui.horoscope.detail.HoroscopeDetailState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class HoroscopeDetailViewModel @Inject constructor(
    private val getHoroscopeDetailUseCase: GetHoroscopeDetailUseCase,
    private val repository: HoroscopeRepository
): ViewModel() {

    private var _state = MutableStateFlow<HoroscopeDetailState>(Loading)
    val state: StateFlow<HoroscopeDetailState> = _state

    fun getHoroscopeDetailWithUseCase(sign: String){
        viewModelScope.launch {
            _state.value = Loading
            val result = withContext(Dispatchers.IO) {
                getHoroscopeDetailUseCase(sign)
            }
            if (result != null){
                _state.value = Success(result.prediction, result.sign, result.image)
            } else {
                _state.value = Error("Ha ocurrido un error")
            }
        }
    }

    fun getHoroscopeDetailWithRepository(sign: String){
        viewModelScope.launch {
            _state.value = Loading
            val result = withContext(Dispatchers.IO) {
                repository.getHoroscopeDetail(sign)
            }
            if (result != null){
                _state.value = Success(result.prediction, result.sign, result.image)
            } else {
                _state.value = Error("Ha ocurrido un error")
            }
        }
    }

}