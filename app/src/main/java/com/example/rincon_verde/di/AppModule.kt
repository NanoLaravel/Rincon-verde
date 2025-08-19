package com.example.rincon_verde.di

import com.example.rincon_verde.data.remote.ApiService
import com.example.rincon_verde.data.repository.PlaceRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

  @Provides
  @Singleton
  fun provideRetrofit(): Retrofit {
    val logging = HttpLoggingInterceptor().apply {
      level = HttpLoggingInterceptor.Level.BODY
    }

    val client = OkHttpClient.Builder()
      .addInterceptor(logging)
      .build()

   return  Retrofit.Builder()
      .baseUrl("http://192.168.1.10:80/api/") // Cambia por tu backend real
      .addConverterFactory(GsonConverterFactory.create())
      .client(client)
      .build()
  }

  @Provides
  @Singleton
  fun provideApiService(retrofit: Retrofit): ApiService =
    retrofit.create(ApiService::class.java)

  @Provides
  @Singleton
  fun providePlaceRepository(api: ApiService): PlaceRepository =
    PlaceRepository(api)
}
