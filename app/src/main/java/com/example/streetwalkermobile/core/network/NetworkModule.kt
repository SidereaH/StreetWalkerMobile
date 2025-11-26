package com.streetwalkermobile.core.di

import com.streetwalkermobile.core.network.userapi.AuthApi
import com.streetwalkermobile.core.network.userapi.UsersApi
import com.streetwalkermobile.core.config.EnvironmentConfig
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

    private const val BASE_URL = "http://83.136.235.215:8080/"  // adjust if needed

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi =
        retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideUsersApi(retrofit: Retrofit): UsersApi =
        retrofit.create(UsersApi::class.java)

//    @Provides
//    @Singleton
//    fun provideEnvironmentConfig(): EnvironmentConfig =
//        EnvironmentConfig()   // or pass params if needed
}
