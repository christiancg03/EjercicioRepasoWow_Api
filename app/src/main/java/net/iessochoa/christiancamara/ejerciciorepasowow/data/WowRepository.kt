package net.iessochoa.christiancamara.ejerciciorepasowow.data

import kotlinx.serialization.json.Json
import net.iessochoa.christiancamara.ejerciciorepasowow.network.WowApiService
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object WowRepository {
    private const val BASE_URL = "https://gist.githubusercontent.com/christiancg03/67c217051ddac9f4705f421329b802a7/raw/9430f2a4cc4126c34a1c24d8fce5f1eec7e2e44f/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val apiService: WowApiService by lazy {
        retrofit.create(WowApiService::class.java)
    }

}