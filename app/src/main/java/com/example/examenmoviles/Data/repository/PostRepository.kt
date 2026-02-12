package com.example.examenmoviles.Data.repository

import com.example.examenmoviles.Data.Model.CharacterDto
import com.example.examenmoviles.Data.remote.RetrofitInstance

class PostRepository {
    private val api = RetrofitInstance.api

    suspend fun getCharacters(): List<CharacterDto> {
        return try {
            val response = api.getProducts()
            response.results // Extraemos solo el array de resultados [cite: 21]
        } catch (e: Exception) {
            emptyList() // Si hay error, devuelve lista vacía para que pare de cargar
        }
    }
}