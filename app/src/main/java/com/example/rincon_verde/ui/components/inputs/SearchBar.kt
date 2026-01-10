package com.example.rincon_verde.ui.components.inputs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun SearchBar(
  modifier: Modifier = Modifier,
  placeholder: String = "Buscar",
  backgroundColor: Color = Color.White.copy(alpha = 0.4f),
  textColor: Color = Color.White,
  onSearch: (String) -> Unit = {},
  onFocus: () -> Unit = {}
) {
  val searchText = remember { mutableStateOf("") }

  Box(
    modifier = modifier
      .height(44.dp)
      .clip(RoundedCornerShape(12.dp))
      .background(backgroundColor)
      .padding(horizontal = 24.dp),
    contentAlignment = Alignment.CenterStart
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Icon(
        imageVector = Icons.Default.Search,
        contentDescription = "Buscar",
        tint = textColor,
        modifier = Modifier.size(20.dp)
      )

      BasicTextField(
        value = searchText.value,
        onValueChange = {
          searchText.value = it
          onSearch(it)
        },
        modifier = Modifier.weight(1f),
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = textColor),
        visualTransformation = VisualTransformation.None,
        decorationBox = { innerTextField ->
          if (searchText.value.isEmpty()) {
            Text(
              text = placeholder,
              style = MaterialTheme.typography.bodyMedium,
              color = textColor.copy(alpha = 0.8f)
            )
          }
          innerTextField()
        }
      )
    }
  }
}
