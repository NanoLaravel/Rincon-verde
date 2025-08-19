package com.example.rincon_verde.ui.features.placelist


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rincon_verde.data.model.Place
import com.example.rincon_verde.domain.usecase.GetPlacesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaceListViewModel @Inject constructor(
  private val getPlacesUseCase: GetPlacesUseCase
) : ViewModel() {

  private val _places = MutableStateFlow<List<Place>>(emptyList())
  val places: StateFlow<List<Place>> = _places

  init {
    loadPlaces()
  }

//  private fun loadPlaces() {
//    viewModelScope.launch {
//      _places.value = getPlacesUseCase()
//    }
//  }

  private fun loadPlaces() {
    viewModelScope.launch(Dispatchers.IO) {
      try {
        val result = getPlacesUseCase()
        Log.d("PlaceListViewModel", "Lugares recibidos: ${result.size}")
        _places.value = result
      } catch (e: Exception) {
        // Manejar error, por ejemplo log o mostrar mensaje en UI
       // Log.e("PlaceListViewModel", "Error cargando lugares", e)
        Log.e("PlaceListViewModel", "Error cargando lugares: ${e.message}", e)
      }
    }
  }

}
