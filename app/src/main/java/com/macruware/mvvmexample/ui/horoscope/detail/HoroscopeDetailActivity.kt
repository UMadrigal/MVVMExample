package com.macruware.mvvmexample.ui.horoscope.detail

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.navArgs
import com.bumptech.glide.Glide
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
        horoscopeDetailViewModel.getHoroscopeDetailWithRepository(args.type.name)
    }

    private fun initUI(){
        initListeners()
        initUIState()
    }

    private fun initListeners() = with(binding) {
        btnBack.setOnClickListener { onBackPressed() }
    }

    private fun initUIState(){
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                horoscopeDetailViewModel.state.collect { state ->
                    when(state){
                        HoroscopeDetailState.Loading -> stateLoading()
                        is HoroscopeDetailState.Success -> stateSuccess(state)
                        is HoroscopeDetailState.Error -> stateError(state)
                    }
                }
            }
        }
    }

    private fun stateLoading() = with(binding) {
        progressBar.isVisible = true
    }

    private fun stateSuccess(state: HoroscopeDetailState.Success) = with(binding) {
        progressBar.isVisible = false
        tvTitle.text = state.sign
        tvBody.text = state.prediction
        Glide.with(this@HoroscopeDetailActivity)
            .load(state.image)
            .into(binding.sivHoroscope)

    }

    private fun stateError(state: HoroscopeDetailState.Error) = with(binding) {
        progressBar.isVisible = false
        tvTitle.text = state.error
        tvBody.text = ""
        sivHoroscope.setImageDrawable(null)
    }

}