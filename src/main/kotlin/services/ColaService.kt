package com.example.services

import com.example.models.Paciente
import com.example.datastructures.Cola
import com.example.repositories.PacienteRepository
import com.example.repositories.HistorialRepository

class ColaService(
    private val pacienteRepository: PacienteRepository,
    private val historialRepository: HistorialRepository
) {

    private val colaEspera = Cola<Paciente>()

    fun agregarACola(pacienteId: Int): Result<String> {
        val paciente = pacienteRepository.buscarPorId(pacienteId)
            ?: return Result.failure(Exception("Paciente no encontrado"))

        if (colaEspera.getAll().any { it.id == pacienteId }) {
            return Result.failure(Exception("El paciente ya está en la cola de espera"))
        }

        colaEspera.encolar(paciente)
        historialRepository.registrar(
            "Paciente ${paciente.nombre} agregado a cola de espera (Posición: ${colaEspera.size()})"
        )

        return Result.success("Paciente agregado. Posición en cola: ${colaEspera.size()}")
    }

    fun atenderSiguiente(): Result<Paciente> {
        val paciente = colaEspera.desencolar()
            ?: return Result.failure(Exception("No hay pacientes en la cola de espera"))

        historialRepository.registrar("Atendido paciente: ${paciente.nombre} (ID: ${paciente.id})")

        return Result.success(paciente)
    }

    fun verSiguiente(): Paciente? {
        return colaEspera.frente()
    }

    fun verCola(): List<Paciente> {
        return colaEspera.getAll()
    }

    fun tamanio(): Int {
        return colaEspera.size()
    }

    fun estaVacia(): Boolean {
        return colaEspera.isEmpty()
    }

    fun limpiarCola() {
        colaEspera.clear()
        historialRepository.registrar("Cola de espera limpiada")
    }
}