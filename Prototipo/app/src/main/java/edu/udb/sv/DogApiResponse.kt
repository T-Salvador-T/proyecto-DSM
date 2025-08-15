// DogApiResponse.kt
package edu.udb.sv

import com.google.gson.annotations.SerializedName

// Modelo de datos para la respuesta de la Dog API
data class DogApiResponse(
    @SerializedName("message")
    val message: List<String>,
    @SerializedName("status")
    val status: String
)