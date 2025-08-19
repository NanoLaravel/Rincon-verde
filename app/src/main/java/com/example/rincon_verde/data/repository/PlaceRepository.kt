package com.example.rincon_verde.data.repository

import com.example.rincon_verde.data.model.Place
import com.example.rincon_verde.data.remote.ApiService
import javax.inject.Inject

class PlaceRepository @Inject constructor(
  private val api: ApiService
) {
  suspend fun fetchPlaces(): List<Place> = api.getPlaces().data
}
