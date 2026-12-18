package com.macruware.mvvmexample.data

import com.macruware.mvvmexample.data.mapper.toDomain
import com.macruware.mvvmexample.data.network.HoroscopeApiService
import com.macruware.mvvmexample.domain.HoroscopeRepository
import com.macruware.mvvmexample.domain.model.HoroscopeDetailModel
import javax.inject.Inject

class HoroscopeRepositoryImpl @Inject constructor(private val horoscopeApiService: HoroscopeApiService): HoroscopeRepository {
    override suspend fun getHoroscopeDetail(sign: String): HoroscopeDetailModel? {
        runCatching { horoscopeApiService.getHoroscopeDetail(sign) }
            .onSuccess { return it.toDomain() }
            .onFailure { return null }
        return null
    }
}