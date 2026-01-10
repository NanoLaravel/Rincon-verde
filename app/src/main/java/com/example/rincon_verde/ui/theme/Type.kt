package com.example.rincon_verde.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with
val Typography = Typography(

  // TÍTULO PRINCIPAL (Home, pantallas clave)
  headlineLarge = TextStyle(
    fontSize = 26.sp,
    fontWeight = FontWeight.Bold
  ),

  // SUBTÍTULOS
  titleMedium = TextStyle(
    fontSize = 18.sp,
    fontWeight = FontWeight.SemiBold
  ),

  // TEXTO NORMAL / PÁRRAFOS
  bodyMedium = TextStyle(
    fontSize = 14.sp,
    fontWeight = FontWeight.Normal
  ),

  // TEXTO PEQUEÑO / DESCRIPTIVO
  labelSmall = TextStyle(
    fontSize = 12.sp,
    fontWeight = FontWeight.Medium
  )
)
