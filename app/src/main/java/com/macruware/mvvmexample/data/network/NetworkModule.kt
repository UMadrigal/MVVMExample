package com.macruware.mvvmexample.data.network

import com.macruware.mvvmexample.data.HoroscopeRepositoryImpl
import com.macruware.mvvmexample.domain.HoroscopeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit{
        return Retrofit
            .Builder()
            .baseUrl("https://newastro.vercel.app/") // pendiente de mejorar
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    fun provideHoroscopeApiService(retrofit: Retrofit): HoroscopeApiService{
        return retrofit.create(HoroscopeApiService::class.java)
    }

    @Provides
    fun provideHoroscopeRepository(apiService: HoroscopeApiService): HoroscopeRepository{
        return HoroscopeRepositoryImpl(apiService)
    }
}