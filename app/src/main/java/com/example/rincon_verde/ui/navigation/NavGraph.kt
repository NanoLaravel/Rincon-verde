package com.example.rincon_verde.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rincon_verde.ui.components.navigation.BottomNavigationBar
import com.example.rincon_verde.ui.features.favorites.FavoritesScreen
//import com.example.rincon_verde.ui.features.home.HomeScreen
import com.example.rincon_verde.ui.features.home.HomeViewModel
//mport com.example.rincon_verde.ui.features.placelist.PlaceListScreen
import com.example.rincon_verde.ui.features.profile.ProfileScreen
import com.example.rincon_verde.ui.features.search.SearchScreen

@Composable
fun AppNavigation(
  navController: NavHostController = rememberNavController()
) {
  val currentRoute = navController.currentDestination?.route ?: "home"

  Scaffold(
    bottomBar = {
      BottomNavigationBar(
        currentRoute = currentRoute,
        onNavigate = { route ->
          navController.navigate(route) {
            popUpTo("home") { saveState = true }
            launchSingleTop = true
            restoreState = true
          }
        }
      )
    }
  ) { paddingValues ->
    NavHost(
      navController = navController,
      startDestination = "home",
      modifier = Modifier.padding(paddingValues)
    ) {
      composable("home") {
        val viewModel: HomeViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

      /*  HomeScreen(
          state = state,
          onEvent = viewModel::onEvent

        )*/
      }

      composable("search") {
        SearchScreen()
      }

      composable("favorites") {
        FavoritesScreen()
      }

      composable("profile") {
        ProfileScreen()
      }

      // Otras pantallas
      composable("que_hacer") {
        //PlaceListScreen()
      }
    }
  }
}
