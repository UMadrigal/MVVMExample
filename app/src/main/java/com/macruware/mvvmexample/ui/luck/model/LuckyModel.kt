package com.macruware.mvvmexample.ui.luck.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

// Las anotaciones obligan a que el valor corresponda a una resource
data class LuckyModel(
    @DrawableRes val image:Int,
    @StringRes val text:Int
)