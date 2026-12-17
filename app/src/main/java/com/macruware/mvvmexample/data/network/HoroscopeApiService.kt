package com.macruware.mvvmexample.data.network

import com.macruware.mvvmexample.data.network.response.HoroscopeDetailResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface HoroscopeApiService {

    @GET("/{sign}")
    suspend fun getHoroscopeDetail(@Path("sign") horoscope: String): HoroscopeDetailResponse
}