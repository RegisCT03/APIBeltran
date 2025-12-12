package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class BusquedaEdadResponse(
    val edad_buscada: Int,
    val cantidad_encontrados: Int,
    val pacientes: List<Paciente>
)

@Serializable
data class PacientesOrdenadosResponse(
    val mensaje: String,
    val cantidad: Int,
    val pacientes: List<Paciente>
)

@Serializable
data class BusquedaRangoResponse(
    val rango: RangoEdad,
    val cantidad: Int,
    val pacientes: List<Paciente>
)

@Serializable
data class RangoEdad(
    val min: Int,
    val max: Int
)