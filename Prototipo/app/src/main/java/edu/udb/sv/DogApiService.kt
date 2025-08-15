// DogApiService.kt
package edu.udb.sv

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DogApiService {
    @GET("breeds/image/random/10")
    suspend fun getDogs(): Response<DogApiResponse>

    @GET("breed/{raza}/images")
    suspend fun getDogsByBreed(@Path("raza") raza: String): Response<DogApiResponse>
}