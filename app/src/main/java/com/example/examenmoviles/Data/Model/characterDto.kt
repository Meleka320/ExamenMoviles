package com.example.examenmoviles.Data.Model

import com.squareup.moshi.Json

data class CharacterDto(
    @Json(name = "_id") val id: String, // La API usa String para el ID
val name: String,
val description: String,
val price: Double,
val category: String,
val active: Boolean
)

data class ProductResponse(
    val results: List<CharacterDto> // Este campo es OBLIGATORIO para leer el JSON [cite: 21, 28]
)