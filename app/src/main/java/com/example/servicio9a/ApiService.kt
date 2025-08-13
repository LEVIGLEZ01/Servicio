package com.example.servicio9a

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
// URL base de tu servidor
private const val BASE_URL = "http://200.57.149.25:8079/"

interface ApiService {
    @GET("pruebas/web_service_usr.php")
    suspend fun getUsers(): List<User>
}

// Objeto singleton para crear una única instancia de Retrofit
object RetrofitInstance {
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}