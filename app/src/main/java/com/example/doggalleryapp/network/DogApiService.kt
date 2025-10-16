package com.example.doggalleryapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


data class DogResponse(
    val message: List<String>,
    val status: String
)


interface DogApiService {
    @GET("breeds/image/random/10")
    suspend fun getPhotos(): DogResponse
}


object DogApi {
    private const val BASE_URL = "https://dog.ceo/api/"

    val retrofitService: DogApiService by lazy {
        Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .build()
            .create(DogApiService::class.java)
    }
}