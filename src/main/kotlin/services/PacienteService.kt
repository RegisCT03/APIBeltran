package com.example.services

import com.example.models.Paciente
import com.example.repositories.PacienteRepository
import com.example.repositories.HistorialRepository

class PacienteService(
    private val pacienteRepository: PacienteRepository,
    private val historialRepository: HistorialRepository
) {

    fun registrar(nombre: String, edad: Int, prioridad: Int = 2): Paciente {
        val paciente = pacienteRepository.registrar(nombre, edad, prioridad)
        historialRepository.registrar("Registrado paciente: ${paciente.nombre} (ID: ${paciente.id})")
        return paciente
    }

    fun obtenerTodos(): List<Paciente> {
        return pacienteRepository.obtenerTodos()
    }

    fun buscarPorId(id: Int): Paciente? {
        return pacienteRepository.buscarPorId(id)
    }

    fun buscarPorEdad(edad: Int): List<Paciente> {
        return pacienteRepository.buscarPorEdad(edad)
    }

    fun obtenerOrdenadosPorEdad(): List<Paciente> {
        return pacienteRepository.obtenerOrdenadosPorEdad()
    }

    fun buscarPorRangoEdad(edadMin: Int, edadMax: Int): List<Paciente> {
        return pacienteRepository.buscarPorRangoEdad(edadMin, edadMax)
    }
}