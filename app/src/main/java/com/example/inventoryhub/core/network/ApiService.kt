package com.example.inventoryhub.core.network

import retrofit2.http.GET

interface ApiService {
    @GET("placeholder")
    suspend fun getPlaceholderData(): String // Placeholder for actual API calls
}