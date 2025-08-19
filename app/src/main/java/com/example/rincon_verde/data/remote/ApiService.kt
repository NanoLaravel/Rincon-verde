package com.example.rincon_verde.data.remote

import com.example.rincon_verde.data.model.PlaceResponse
import retrofit2.http.GET

interface ApiService {
  @GET("places")
  suspend fun getPlaces(): PlaceResponse
}
