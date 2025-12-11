package com.example.services

import com.example.models.Cita
import com.example.repositories.CitaRepository
import com.example.repositories.PacienteRepository
import com.example.repositories.HistorialRepository

class CitaService(
    private val citaRepository: CitaRepository,
    private val pacienteRepository: PacienteRepository,
    private val historialRepository: HistorialRepository
) {

    fun crear(pacienteId: Int, fecha: String, descripcion: String): Result<Cita> {
        val paciente = pacienteRepository.buscarPorId(pacienteId)
            ?: return Result.failure(Exception("Paciente no encontrado"))

        val cita = citaRepository.crear(pacienteId, fecha, descripcion)
        historialRepository.registrar(
            "Cita creada para ${paciente.nombre} - Fecha: $fecha"
        )

        return Result.success(cita)
    }

    fun obtenerPorPaciente(pacienteId: Int): List<Cita> {
        return citaRepository.obtenerPorPaciente(pacienteId)
    }

    fun obtenerTodas(): List<Cita> {
        return citaRepository.obtenerTodas()
    }

    fun obtenerEstadisticas(): Map<String, Any> {
        return citaRepository.obtenerEstadisticas()
    }
}