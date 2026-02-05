package net.iessochoa.christiancamara.ejerciciorepasowow.network

import retrofit2.http.GET

interface WowApiService {
    @GET("gistfile1.txt")
    suspend fun getCharacters(): List<CharacterDto>
}