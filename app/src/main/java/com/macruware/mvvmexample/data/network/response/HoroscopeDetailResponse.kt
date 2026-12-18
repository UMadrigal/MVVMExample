package com.macruware.mvvmexample.data.network.response

import com.google.gson.annotations.SerializedName

data class HoroscopeDetailResponse(
    @SerializedName("date")
    val date: String,
    @SerializedName("horoscope")
    val horoscope: String,
    @SerializedName("sign")
    val sign: String,
    @SerializedName("icon")
    val icon: String
)