//package com.example.rincon_verde.ui.features.placelist
//
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.unit.dp
//import androidx.hilt.navigation.compose.hiltViewModel
//import coil.compose.AsyncImage
//import coil.compose.rememberAsyncImagePainter
//import com.example.rincon_verde.data.model.Place
//
//private const val IMAGE_BASE_URL = "http://192.168.1.10:80/storage/"
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun PlaceListScreen(
//  viewModel: PlaceListViewModel = hiltViewModel()
//) {
// Tu VM expone: val places: StateFlow<List<Place>>
//val places by viewModel.places.collectAsState(initial = emptyList())
//  val state = viewModel.state
//  when {
//    state.isLoading -> {
//      Text("Cargando lugares...")
//    }
//    state.error != null -> {
//      Text("Error: ${state.error}")
//    }
//    else -> {
//      LazyColumn(
//        modifier = Modifier.fillMaxSize(),
//        contentPadding = PaddingValues(16.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//      ) {
//        items(state.places) { place ->
//          PlaceItem(place)
//        }
//      }
//    }
//  }
//
//  val places by viewModel.places.collectAsState()
//
//  Scaffold(
//    topBar = {
//      TopAppBar(title = { Text("Lugares") })
//    }
//  ) { padding ->
//    LazyColumn(contentPadding = padding) {
//      items(places) { place ->
//        PlaceItem(place)
//      }
//    }
//  }
//}
//
//@Composable
//fun PlaceItem(place: Place) {
//  Card(
//    modifier = Modifier.fillMaxWidth(),
//    elevation = CardDefaults.cardElevation(6.dp)
//  ) {
//    Column(modifier = Modifier.padding(12.dp)) {
//
//      // Imagen principal (si existe al menos una imagen)
//      if (place.images.isNotEmpty()) {
//        AsyncImage(
//          model = place.images[0].path, // primera imagen
//          contentDescription = place.images[0].description ?: place.name,
//          modifier = Modifier
//            .fillMaxWidth()
//            .height(180.dp)
//        )
//      }
//
//      Spacer(modifier = Modifier.height(8.dp))
//
//      // Nombre del lugar
//      Text(text = place.name)
//
//      // Descripción breve
//      Text(text = place.description)
//    }
//  }
//}


//package com.example.rincon_verde.ui.features.placelist
//
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment // Necesario para centrar contenido
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.semantics.error
//import androidx.compose.ui.unit.dp
//import androidx.hilt.navigation.compose.hiltViewModel
//import coil.compose.AsyncImage
//import com.example.rincon_verde.data.model.Place
//import androidx.compose.runtime.collectAsState
//import kotlinx.coroutines.flow.collectLatest
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun PlaceListScreen(
//  viewModel: PlaceListViewModel = hiltViewModel()
//) {
//  val state = viewModel.state // Tu estado del ViewModel
//
//  Scaffold(
//    topBar = {
//      TopAppBar(title = { Text("Lugares") })
//    }
//  ) { paddingValues -> // paddingValues proporcionado por Scaffold
//    when {
//      state.isLoading -> {
//        Column(
//          modifier = Modifier
//            .fillMaxSize()
//            .padding(paddingValues) // Aplicar padding del Scaffold
//            .padding(16.dp), // Padding adicional si es necesario
//          verticalArrangement = Arrangement.Center,
//          horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//          Text("Cargando lugares...")
//          // Aquí podrías añadir un CircularProgressIndicator
//        }
//      }
//      state.error != null -> {
//        Column(
//          modifier = Modifier
//            .fillMaxSize()
//            .padding(paddingValues) // Aplicar padding del Scaffold
//            .padding(16.dp), // Padding adicional si es necesario
//          verticalArrangement = Arrangement.Center,
//          horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//          Text("Error: ${state.error}")
//          // Aquí podrías añadir un botón para reintentar
//        }
//      }
//      else -> {
//        // Esta es la LazyColumn principal, donde estaba tu línea 39
//        LazyColumn(
//          modifier = Modifier
//            .fillMaxSize()
//            // Aplicar el padding del Scaffold aquí para que la lista no se oculte detrás del TopAppBar
//            .padding(paddingValues),
//          contentPadding = PaddingValues(16.dp), // Padding para los ítems dentro de la LazyColumn
//          verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//          items(state.places) { place -> // Esta era tu línea 39
//            PlaceItem(place)
//          }
//        }
//      }
//    }
//  }
//  // La siguiente línea y el segundo LazyColumn/Scaffold deben eliminarse,
//  // ya que ahora están integrados en la estructura de arriba.
//  // val places by viewModel.places.collectAsState() NO es necesario si usas viewModel.state
//}
//
//@Composable
//fun PlaceItem(place: Place) {
//  Card(
//    modifier = Modifier.fillMaxWidth(),
//    elevation = CardDefaults.cardElevation(6.dp)
//  ) {
//    Column(modifier = Modifier.padding(12.dp)) {
//      if (place.images.isNotEmpty()) {
//        AsyncImage(
//          model = place.images[0].path,
//          contentDescription = place.images[0].description ?: place.name,
//          modifier = Modifier
//            .fillMaxWidth()
//            .height(180.dp)
//        )
//      }
//      Spacer(modifier = Modifier.height(8.dp))
//      Text(text = place.name)
//      Text(text = place.description)
//    }
//  }
//}

package com.example.rincon_verde.ui.features.placelist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.rincon_verde.data.model.Place

// ⚠️ Ajusta esto a tu servidor real (igual que el host que usas para la API, pero sin /api)
private const val IMAGE_BASE_URL = "http://192.168.1.10:80/storage/"

@Composable
fun PlaceListScreen(
  viewModel: PlaceListViewModel = hiltViewModel()
) {
  // Tu VM expone: val places: StateFlow<List<Place>>
  val places by viewModel.places.collectAsState(initial = emptyList())

  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    items(items = places, key = { it.id }) { place ->
      PlaceItem(place)
    }
  }
}

@Composable
private fun PlaceItem(place: Place) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    elevation = CardDefaults.cardElevation(6.dp)
  ) {
    Column(modifier = Modifier.padding(12.dp)) {

      // Carga la primera imagen si existe
      val firstPath = place.images.firstOrNull()?.path
      if (!firstPath.isNullOrBlank()) {
        AsyncImage(
          model = IMAGE_BASE_URL + firstPath,
          contentDescription = place.name,
          modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(12.dp)),
          contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))
      }

      Text(text = place.name)
      if (place.description.isNotBlank()) {
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = place.description)
      }
    }
  }
}





