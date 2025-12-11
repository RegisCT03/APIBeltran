package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Cita(
    val id: Int,
    val pacienteId: Int,
    val fecha: String,
    val descripcion: String = "Consulta general"
) {
    init {
        require(fecha.isNotBlank()) { "La fecha no puede estar vacía" }
        require(descripcion.isNotBlank()) { "La descripción no puede estar vacía" }
    }
}