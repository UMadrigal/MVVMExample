package com.macruware.mvvmexample.domain

import com.macruware.mvvmexample.domain.model.HoroscopeDetailModel

interface HoroscopeRepository {
    suspend fun getHoroscopeDetail(sign: String): HoroscopeDetailModel?
}