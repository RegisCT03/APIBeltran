package com.example.services

import com.example.models.Paciente
import com.example.repositories.PacienteRepository
import com.example.repositories.HistorialRepository

class ActivosService(
    private val pacienteRepository: PacienteRepository,
    private val historialRepository: HistorialRepository
) {

    private val pacientesActivos = mutableSetOf<Int>()

    fun activar(pacienteId: Int): Result<String> {
        val paciente = pacienteRepository.buscarPorId(pacienteId)
            ?: return Result.failure(Exception("Paciente no encontrado"))

        val agregado = pacientesActivos.add(pacienteId)
        if (!agregado) {
            return Result.failure(Exception("El paciente ya está activo"))
        }

        historialRepository.registrar("Paciente ${paciente.nombre} marcado como activo")

        return Result.success("Paciente activado. Total activos: ${pacientesActivos.size}")
    }

    fun desactivar(pacienteId: Int): Result<String> {
        val eliminado = pacientesActivos.remove(pacienteId)
        if (!eliminado) {
            return Result.failure(Exception("El paciente no estaba activo"))
        }

        historialRepository.registrar("Paciente desactivado (ID: $pacienteId)")

        return Result.success("Paciente desactivado. Total activos: ${pacientesActivos.size}")
    }

    fun estaActivo(pacienteId: Int): Boolean {
        return pacienteId in pacientesActivos
    }

    fun obtenerIdsActivos(): Set<Int> {
        return pacientesActivos.toSet()
    }

    fun obtenerPacientesActivos(): List<Paciente> {
        return pacienteRepository.obtenerTodos().filter { it.id in pacientesActivos }
    }

    fun contarActivos(): Int {
        return pacientesActivos.size
    }
}