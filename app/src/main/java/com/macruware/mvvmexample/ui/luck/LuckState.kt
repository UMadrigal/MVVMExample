package com.macruware.mvvmexample.ui.luck

import com.macruware.mvvmexample.ui.luck.model.LuckyModel

sealed class LuckState {
    abstract val card: LuckyModel?

    data class Roulette(override val card: LuckyModel?) : LuckState()
    data class Prediction(override val card: LuckyModel?) : LuckState()
}