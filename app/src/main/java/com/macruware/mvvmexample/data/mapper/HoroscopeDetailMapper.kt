package com.macruware.mvvmexample.data.mapper

import com.macruware.mvvmexample.data.network.response.HoroscopeDetailResponse
import com.macruware.mvvmexample.domain.model.HoroscopeDetailModel

fun HoroscopeDetailResponse.toDomain() = HoroscopeDetailModel(
    sign = sign,
    prediction = horoscope,
    image = icon
)