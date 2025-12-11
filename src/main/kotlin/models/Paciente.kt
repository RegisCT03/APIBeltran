package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Paciente(
    val id: Int,
    val nombre: String,
    val edad: Int,
    val prioridad: Int = 2
) {
    init {
        require(nombre.isNotBlank()) { "El nombre no puede estar vacío" }
        require(edad > 0) { "La edad debe ser mayor a 0" }
        require(prioridad in 1..3) { "La prioridad debe ser 1, 2 o 3" }
    }
}