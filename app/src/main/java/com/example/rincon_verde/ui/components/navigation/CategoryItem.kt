package com.example.rincon_verde.ui.components.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

data class CategoryConfig(
  val title: String,
  val icon: ImageVector,
  val color: Color,
  val badgeCount: Int = 0
)

@Composable
fun CategoryItem(
  config: CategoryConfig,
  modifier: Modifier = Modifier,
  onClick: () -> Unit
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = modifier
      .clickable { onClick() }
      .padding(4.dp)
  ) {
    if (config.badgeCount > 0) {
      BadgedBox(
        badge = { Badge { Text(config.badgeCount.toString()) } }
      ) {
        CategoryIcon(config = config)
      }
    } else {
      CategoryIcon(config = config)
    }

    Spacer(modifier = Modifier.height(8.dp))

    Text(
      text = config.title,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
      maxLines = 2,
      minLines = 2,
      overflow = TextOverflow.Ellipsis
    )
  }
}

@Composable
private fun CategoryIcon(config: CategoryConfig) {
  Box(
    modifier = Modifier
      .size(72.dp)
      .clip(CircleShape)
      .background(config.color.copy(alpha = 0.8f)),
    contentAlignment = Alignment.Center
  ) {
    Icon(
      imageVector = config.icon,
      contentDescription = config.title,
      tint = Color.White,
      modifier = Modifier.size(32.dp)
    )
  }
}
