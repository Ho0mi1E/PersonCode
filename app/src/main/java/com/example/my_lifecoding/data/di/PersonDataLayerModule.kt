package com.example.my_lifecoding.data.di

import com.example.my_lifecoding.data.api.ApiService
import com.example.my_lifecoding.data.repository.PersonRepositoryImpl
import com.example.my_lifecoding.domain.repository.PersonRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
abstract class PersonDataLayerModule {
    companion object {
        @Provides
        @Singleton
        fun provideRetrofit(): Retrofit {
            return Retrofit.Builder()
                .baseUrl("https://655395fc5449cfda0f2eedbd.mockapi.io/api/v2/content/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(retrofit: Retrofit): ApiService {
            return retrofit.create(ApiService::class.java)
        }
    }

    @Binds
    @Singleton
    abstract fun bindPersonRepository(impl: PersonRepositoryImpl): PersonRepository
}