package com.example.rincon_verde.domain.usecase


import com.example.rincon_verde.data.model.Place
import com.example.rincon_verde.data.repository.PlaceRepository
import javax.inject.Inject

class GetPlacesUseCase @Inject constructor(
  private val repository: PlaceRepository
) {
  suspend operator fun invoke(): List<Place> {
    return repository.fetchPlaces()
  }
}
