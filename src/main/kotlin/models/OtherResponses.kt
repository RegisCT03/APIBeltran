package com.example.models

import kotlinx.serialization.Serializable

//CITAS

@Serializable
data class CitasPacienteResponse(
    val paciente_id: Int,
    val cantidad_citas: Int,
    val citas: List<Cita>
)

@Serializable
data class TodasCitasResponse(
    val estadisticas: EstadisticasCitas,
    val citas: List<Cita>
)

@Serializable
data class EstadisticasCitas(
    val pacientes_con_citas: Int,
    val total_citas: Int,
    val promedio_citas_por_paciente: Double
)

//ACTIVOS

@Serializable
data class ActivosResponse(
    val total_activos: Int,
    val ids_activos: List<Int>,
    val pacientes: List<Paciente>
)

@Serializable
data class VerificarActivoResponse(
    val paciente_id: Int,
    val esta_activo: Boolean
)

//Historial

@Serializable
data class HistorialResponse(
    val estadisticas: EstadisticasHistorial,
    val historial: List<String>
)

@Serializable
data class EstadisticasHistorial(
    val total_acciones: Int,
    val acciones_por_deshacer: Int,
    val ultima_accion: String
)

@Serializable
data class UltimaAccionResponse(
    val ultima_accion: String
)