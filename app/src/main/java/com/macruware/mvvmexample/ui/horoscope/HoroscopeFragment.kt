package com.macruware.mvvmexample.ui.horoscope

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.macruware.mvvmexample.databinding.FragmentHoroscopeBinding
import com.macruware.mvvmexample.domain.model.HoroscopeInfo
import com.macruware.mvvmexample.domain.model.HoroscopeInfo.*
import com.macruware.mvvmexample.domain.model.HoroscopeModel
import com.macruware.mvvmexample.ui.core.extensions.fadeIn
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HoroscopeFragment : Fragment() {

    private var _binding: FragmentHoroscopeBinding? = null
    private val binding get() = _binding!!

    private val horoscopeViewModel by viewModels<HoroscopeViewModel>()

    private lateinit var horoscopeAdapter: HoroscopeAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHoroscopeBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initUi()
    }

    private fun initUi(){
        initHoroscopeList()
        initUiState()
        binding.rvHoroscope.fadeIn()
    }

    private fun initHoroscopeList() {
        horoscopeAdapter = HoroscopeAdapter(onItemSelected = { horoscopeSelected ->
            onItemSelected(horoscopeSelected)
        })
        binding.rvHoroscope.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = horoscopeAdapter
        }
    }

    private fun onItemSelected(itemSelected: HoroscopeInfo){
        // La animación del ítem puede terminar cuando ya se cambió de pantalla
        if (!isAdded) return

        // No se manda el objeto completo, solo se manda un ID o algo con lo que la nueva pantalla pueda realizar una búsqueda y saber qué necesita
        val selectedType = when(itemSelected){
            Aquarius -> HoroscopeModel.Aquarius
            Aries -> HoroscopeModel.Aries
            Cancer -> HoroscopeModel.Cancer
            Capricorn -> HoroscopeModel.Capricorn
            Gemini -> HoroscopeModel.Gemini
            Leo -> HoroscopeModel.Leo
            Libra -> HoroscopeModel.Libra
            Pisces -> HoroscopeModel.Pisces
            Sagittarius -> HoroscopeModel.Sagittarius
            Scorpio -> HoroscopeModel.Scorpio
            Taurus -> HoroscopeModel.Taurus
            Virgo -> HoroscopeModel.Virgo
        }
        findNavController().navigate(
            HoroscopeFragmentDirections.actionHoroscopeFragmentToHoroscopeDetailActivity(selectedType)
        )
    }

    private fun initUiState(){
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                horoscopeViewModel.horoscope.collect { list ->
                    horoscopeAdapter.updateList(list)
                }
            }
        }
    }

}