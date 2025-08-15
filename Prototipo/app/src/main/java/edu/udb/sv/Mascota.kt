package edu.udb.sv

import java.io.Serializable

data class Mascota(
    val id: String,
    val nombre: String,
    val especie: String, // "perro" o "gato"
    val raza: String,
    val edad: Int,
    val genero: String,
    val descripcion: String,
    val imagenUrl: String
): Serializable