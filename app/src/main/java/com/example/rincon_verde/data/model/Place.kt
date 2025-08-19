package com.example.rincon_verde.data.model

data class Place(
  val id: Int,
  val name: String,
  val description: String,
  val address: String,
  val latitude: String,
  val longitude: String,
  val phone: String?,
  val website: String?,
  val type: String?,
  val rating: Double?,
  val facilities: String?,
  //val categories: List<Category> = emptyList(),
  val images: List<Image> = emptyList(),
  //val reviews: List<Review> = emptyList()

)

data class Image(
  val id: Int,
  val place_id: Int,
  val path: String,
  val description: String?
)

