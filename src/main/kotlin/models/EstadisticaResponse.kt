package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class EstadisticasGeneralesResponse(
    val pacientes: EstadisticasPacientes,
    val cola_espera: EstadisticasCola,
    val pacientes_activos: EstadisticasActivos,
    val citas: EstadisticasCitasGeneral,
    val historial: EstadisticasHistorialGeneral,
    val estructuras_implementadas: List<String>
)

@Serializable
data class EstadisticasPacientes(
    val total: Int,
    val estructura: String
)

@Serializable
data class EstadisticasCola(
    val pacientes_en_cola: Int,
    val siguiente: String,
    val estructura: String
)

@Serializable
data class EstadisticasActivos(
    val total: Int,
    val estructura: String
)

@Serializable
data class EstadisticasCitasGeneral(
    val pacientes_con_citas: Int,
    val total_citas: Int,
    val promedio_citas_por_paciente: Double,
    val estructura: String
)

@Serializable
data class EstadisticasHistorialGeneral(
    val total_acciones: Int,
    val acciones_por_deshacer: Int,
    val ultima_accion: String,
    val estructura: String
)