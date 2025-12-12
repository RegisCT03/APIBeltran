package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class AtenderPacienteResponse(
    val mensaje: String,
    val paciente: Paciente,
    val pacientes_restantes: Int
)

@Serializable
data class VerColaResponse(
    val total_en_cola: Int,
    val siguiente: Paciente?,
    val cola: List<Paciente>
)