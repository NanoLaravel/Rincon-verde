package com.example.rincon_verde.ui.features.home

//import com.example.rincon_verde.domain.model.Event
//import com.example.rincon_verde.domain.model.Place
//import com.example.rincon_verde.domain.usecase.GetTopRatedPlacesUseCase
//import com.example.rincon_verde.domain.usecase.GetUpcomingEventsUseCase
//import com.example.rincon_verde.domain.usecase.GetFavoritesCountUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
//import com.example.rincon_verde.domain.model.PlaceCategory
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class HomeEvent {
  data class NavigateToCategory(val category: PlaceCategory) : HomeEvent()
  data class NavigateToPlaceDetail(val placeId: String) : HomeEvent()
  data class NavigateToEventDetail(val eventId: String) : HomeEvent()
  object NavigateToFavorites : HomeEvent()
  object NavigateToSearch : HomeEvent()
}

data class HomeUiState(
  val topRatedPlaces: List<Place> = emptyList(),
  val upcomingEvents: List<Event> = emptyList(),
  val favoritesCount: Int = 0,
  val isLoading: Boolean = true,
  val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
 // private val getTopRatedPlacesUseCase: GetTopRatedPlacesUseCase,
 // private val getUpcomingEventsUseCase: GetUpcomingEventsUseCase,
 // private val getFavoritesCountUseCase: GetFavoritesCountUseCase
) : ViewModel() {

  private val _uiState = MutableStateFlow(HomeUiState())
  val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

  init {
    loadHomeData()
  }

  private fun loadHomeData() {
    viewModelScope.launch {
      try {
        //val topRatedPlaces = getTopRatedPlacesUseCase(limit = 6)
        //val upcomingEvents = getUpcomingEventsUseCase(limit = 3)
        //val favoritesCount = getFavoritesCountUseCase()

        _uiState.update {
          it.copy(
           // topRatedPlaces = topRatedPlaces,
           // upcomingEvents = upcomingEvents,
           // favoritesCount = favoritesCount,
            isLoading = false,
            error = null
          )
        }
      } catch (e: Exception) {
        _uiState.update {
          it.copy(
            isLoading = false,
            error = e.message ?: "Error al cargar datos"
          )
        }
      }
    }
  }

  fun onEvent(event: HomeEvent) {
    // Manejar eventos de navegación
    // Normalmente aquí se enviarían a un coordinador de navegación
  }
}
