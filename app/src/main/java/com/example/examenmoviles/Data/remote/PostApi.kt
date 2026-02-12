package com.example.examenmoviles.Data.remote

import com.example.examenmoviles.Data.Model.ProductResponse // IMPORTANTE
import retrofit2.http.GET

interface PostApi {
    @GET("products") // Endpoint correcto según pautas [cite: 16, 20]
    suspend fun getProducts(): ProductResponse
}