package com.macruware.mvvmexample.ui.horoscope.detail

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.navArgs
import com.macruware.mvvmexample.databinding.ActivityHoroscopeDetailBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HoroscopeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHoroscopeDetailBinding

    // forma recomendada para declarar viewModels
    private val horoscopeDetailViewModel: HoroscopeDetailViewModel by viewModels()

    private val args: HoroscopeDetailActivityArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHoroscopeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initUI()
    }

    private fun initUI(){
        initUIState()
    }

    private fun initUIState(){
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                horoscopeDetailViewModel.state.collect { state ->
                    when(state){
                        HoroscopeDetailState.Loading -> stateLoading()
                        is HoroscopeDetailState.Success -> stateSuccess()
                        is HoroscopeDetailState.Error -> stateError()
                    }
                }
            }
        }
    }

    private fun stateLoading() = with(binding) {
        progressBar.isVisible = true
    }

    private fun stateSuccess() = with(binding) {

    }

    private fun stateError() = with(binding) {

    }

}