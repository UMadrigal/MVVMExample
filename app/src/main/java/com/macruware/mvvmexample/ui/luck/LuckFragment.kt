package com.macruware.mvvmexample.ui.luck

import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.view.animation.DecelerateInterpolator
import androidx.activity.OnBackPressedCallback
import androidx.core.animation.doOnEnd
import androidx.core.view.isInvisible
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.macruware.mvvmexample.R
import com.macruware.mvvmexample.databinding.FragmentLuckBinding
import com.macruware.mvvmexample.ui.core.extensions.fadeIn
import com.macruware.mvvmexample.ui.core.extensions.setVisibleAnimated
import com.macruware.mvvmexample.ui.core.listeners.OnSwipeTouchListener
import com.macruware.mvvmexample.ui.luck.model.LuckyModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Random

@AndroidEntryPoint
class LuckFragment : Fragment() {

    private var _binding: FragmentLuckBinding? = null
    private val binding get() = _binding!!
    private var rouletteAnimator: ObjectAnimator? = null

    private val luckViewModel by viewModels<LuckViewModel>()
    private val backCallback = object : OnBackPressedCallback(false) {
        override fun handleOnBackPressed() = backToRoulette()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLuckBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initUI()
    }

    private fun initUI() {
        binding.sivRoulette.isEnabled = true
        initListeners()
        initUIState()
        binding.containerPreview.fadeIn()
    }

    private fun initUIState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                luckViewModel.state.collect { state -> render(state) }
            }
        }
    }

    private fun render(state: LuckState) = with(binding) {
        val isPrediction = state is LuckState.Prediction
        containerPreview.isVisible = !isPrediction
        // INVISIBLE y no GONE: su fundido empieza antes del cambio de estado y ya debe tener tamaño
        containerPrediction.isInvisible = !isPrediction
        toolbar.btnBack.setVisibleAnimated(isPrediction)
        backCallback.isEnabled = isPrediction
        state.card?.let { card -> bindCard(card) }
    }

    private fun bindCard(card: LuckyModel) = with(binding) {
        val prediction = getString(card.text)
        tvLucky.text = prediction
        sivLuckyCard.setImageResource(card.image)
        tvShare.setOnClickListener { shareResult(prediction) }
    }

    private fun backToRoulette() = with(binding) {
        containerPrediction.clearAnimation()
        sivReverse.isInvisible = true
        sivRoulette.rotation = 0f
        sivRoulette.isEnabled = true
        luckViewModel.backToRoulette()
        containerPreview.fadeIn()
    }

    private fun shareResult(prediction:String) {
        val sendIntent: Intent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, prediction)
            type = "text/plain"
        }

        val shareIntent = Intent.createChooser(sendIntent, null)
        startActivity(shareIntent)
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun initListeners() = with(binding) {
        sivRoulette.setOnTouchListener(object : OnSwipeTouchListener(requireContext()) {
            override fun onSwipeRight() = spinRoulette()
            override fun onSwipeLeft() = spinRoulette()
        })
        toolbar.btnBack.setOnClickListener { backToRoulette() }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, backCallback)
    }

    private fun spinRoulette() {
        binding.sivRoulette.isEnabled = false
        val random = Random()
        val degrees = random.nextInt(1440) + 360

        rouletteAnimator =
            ObjectAnimator.ofFloat(binding.sivRoulette, View.ROTATION, 0f, degrees.toFloat())
        rouletteAnimator?.duration = 2000
        rouletteAnimator?.interpolator = DecelerateInterpolator()
        rouletteAnimator?.doOnEnd { slideCard() }
        rouletteAnimator?.start()
    }

    private fun slideCard() {
        val slideUpAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_up)

        slideUpAnimation.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(p0: Animation?) {
                binding.sivReverse.isVisible = true
            }

            override fun onAnimationEnd(p0: Animation?) {
                growCard()
            }

            override fun onAnimationRepeat(p0: Animation?) {}

        })

        binding.sivReverse.startAnimation(slideUpAnimation)
    }

    private fun growCard() {
        val growAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.grow)

        growAnimation.setAnimationListener(object : Animation.AnimationListener{
            override fun onAnimationStart(p0: Animation?) {}

            override fun onAnimationEnd(p0: Animation?) {
                binding.sivReverse.isVisible = false
                showPremonitionView()
            }

            override fun onAnimationRepeat(p0: Animation?) {}

        })

        binding.sivReverse.startAnimation(growAnimation)
    }

    private fun showPremonitionView() {
        val disappearAnimation = AlphaAnimation(1.0f, 0.0f)
        disappearAnimation.duration = 200

        val appearAnimation = AlphaAnimation(0.0f, 1.0f)
        appearAnimation.duration = 1000

        disappearAnimation.setAnimationListener(object : Animation.AnimationListener{
            override fun onAnimationStart(p0: Animation?) {}

            override fun onAnimationEnd(p0: Animation?) {
                luckViewModel.showPrediction()
            }

            override fun onAnimationRepeat(p0: Animation?) {}

        })

        binding.containerPreview.startAnimation(disappearAnimation)
        binding.containerPrediction.startAnimation(appearAnimation)

    }

    override fun onDestroyView() {
        rouletteAnimator?.removeAllListeners()
        rouletteAnimator?.cancel()
        rouletteAnimator = null
        super.onDestroyView()
    }

}