package com.macruware.mvvmexample.domain.usecases

import com.macruware.mvvmexample.domain.HoroscopeRepository
import javax.inject.Inject

class GetHoroscopeDetailUseCase @Inject constructor(private val repository: HoroscopeRepository) {

    suspend operator fun invoke(sign: String) = repository.getHoroscopeDetail(sign)
}