package com.example.repositories

import com.example.models.Cita
import java.sql.Connection

class CitaRepository(private val connection: Connection) {

    private val citasPorPaciente = mutableMapOf<Int, MutableList<Cita>>()

    private var siguienteId = 1

    init {
        cargarCitasDeDB()
    }

    private fun cargarCitasDeDB() {
        val statement = connection.createStatement()
        val resultSet = statement.executeQuery("SELECT * FROM citas ORDER BY id")

        while (resultSet.next()) {
            val cita = Cita(
                id = resultSet.getInt("id"),
                pacienteId = resultSet.getInt("paciente_id"),
                fecha = resultSet.getString("fecha"),
                descripcion = resultSet.getString("descripcion")
            )

            if (!citasPorPaciente.containsKey(cita.pacienteId)) {
                citasPorPaciente[cita.pacienteId] = mutableListOf()
            }
            citasPorPaciente[cita.pacienteId]?.add(cita)

            if (cita.id >= siguienteId) {
                siguienteId = cita.id + 1
            }
        }
        resultSet.close()
        statement.close()
    }

    fun crear(pacienteId: Int, fecha: String, descripcion: String): Cita {
        val cita = Cita(siguienteId++, pacienteId, fecha, descripcion)

        val statement = connection.prepareStatement(
            "INSERT INTO citas (id, paciente_id, fecha, descripcion) VALUES (?, ?, ?, ?)"
        )
        statement.setInt(1, cita.id)
        statement.setInt(2, cita.pacienteId)
        statement.setString(3, cita.fecha)
        statement.setString(4, cita.descripcion)
        statement.executeUpdate()
        statement.close()

        if (!citasPorPaciente.containsKey(pacienteId)) {
            citasPorPaciente[pacienteId] = mutableListOf()
        }
        citasPorPaciente[pacienteId]?.add(cita)

        return cita
    }

    fun obtenerPorPaciente(pacienteId: Int): List<Cita> {
        return citasPorPaciente[pacienteId]?.toList() ?: emptyList()
    }

    fun obtenerTodas(): List<Cita> {
        return citasPorPaciente.values.flatten()
    }

    fun contarPacientesConCitas(): Int {
        return citasPorPaciente.size
    }

    fun obtenerEstadisticas(): Map<String, Any> {
        val totalCitas = citasPorPaciente.values.sumOf { it.size }
        val promedioCitasPorPaciente = if (citasPorPaciente.isNotEmpty()) {
            totalCitas.toDouble() / citasPorPaciente.size
        } else {
            0.0
        }

        return mapOf(
            "pacientes_con_citas" to citasPorPaciente.size,
            "total_citas" to totalCitas,
            "promedio_citas_por_paciente" to promedioCitasPorPaciente
        )
    }
}