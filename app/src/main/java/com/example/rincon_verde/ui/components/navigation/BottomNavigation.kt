package com.example.rincon_verde.ui.components.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

sealed class BottomNavItem(
  val route: String,
  val title: String,
  val icon: ImageVector
) {
  object Home : BottomNavItem("home", "Inicio", Icons.Default.Home)
  object Search : BottomNavItem("search", "Buscar", Icons.Default.Search)
  object Favorites : BottomNavItem("favorites", "Favoritos", Icons.Default.Favorite)
  object Profile : BottomNavItem("profile", "Perfil", Icons.Default.Person)
}

@Composable
fun BottomNavigationBar(
  currentRoute: String,
  onNavigate: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  NavigationBar(
    modifier = modifier.fillMaxWidth(),
    containerColor = MaterialTheme.colorScheme.surface,
    contentColor = MaterialTheme.colorScheme.onSurface
  ) {
    val items = listOf(
      BottomNavItem.Home,
      BottomNavItem.Search,
      BottomNavItem.Favorites,
      BottomNavItem.Profile
    )

    items.forEach { item ->
      NavigationBarItem(
        selected = currentRoute == item.route,
        onClick = { onNavigate(item.route) },
        icon = {
          Icon(
            imageVector = item.icon,
            contentDescription = item.title
          )
        },
        label = { Text(item.title) },
        colors = NavigationBarItemDefaults.colors(
          selectedIconColor = MaterialTheme.colorScheme.primary,
          selectedTextColor = MaterialTheme.colorScheme.primary,
          unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
          unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
      )
    }
  }
}
