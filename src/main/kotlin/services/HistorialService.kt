package com.example.services

import com.example.repositories.HistorialRepository

class HistorialService(
    private val historialRepository: HistorialRepository
) {

    fun obtenerHistorial(): List<String> {
        return historialRepository.obtenerHistorial()
    }

    fun deshacer(): Result<String> {
        val accion = historialRepository.deshacer()
            ?: return Result.failure(Exception("No hay acciones para deshacer"))

        return Result.success(accion)
    }

    fun verUltima(): String? {
        return historialRepository.verUltima()
    }

    fun obtenerEstadisticas(): Map<String, Any> {
        return historialRepository.obtenerEstadisticas()
    }
}