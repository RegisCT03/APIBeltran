package com.example.repositories

import com.example.models.Paciente
import com.example.datastructures.ArbolBinarioBusqueda
import java.sql.Connection
import java.sql.Statement

class PacienteRepository(private val connection: Connection) {

    private val pacientesArray = mutableListOf<Paciente>()

    private val arbolPacientes = ArbolBinarioBusqueda()

    private var siguienteId = 1

    init {
        cargarPacientesDeDB()
    }

    private fun cargarPacientesDeDB() {
        val statement = connection.createStatement()
        val resultSet = statement.executeQuery("SELECT * FROM pacientes ORDER BY id")

        while (resultSet.next()) {
            val paciente = Paciente(
                id = resultSet.getInt("id"),
                nombre = resultSet.getString("nombre"),
                edad = resultSet.getInt("edad"),
                prioridad = resultSet.getInt("prioridad")
            )
            pacientesArray.add(paciente)
            arbolPacientes.insertar(paciente)

            if (paciente.id >= siguienteId) {
                siguienteId = paciente.id + 1
            }
        }
        resultSet.close()
        statement.close()
    }

    fun registrar(nombre: String, edad: Int, prioridad: Int): Paciente {
        val paciente = Paciente(siguienteId++, nombre, edad, prioridad)

        val statement = connection.prepareStatement(
            "INSERT INTO pacientes (id, nombre, edad, prioridad) VALUES (?, ?, ?, ?)"
        )
        statement.setInt(1, paciente.id)
        statement.setString(2, paciente.nombre)
        statement.setInt(3, paciente.edad)
        statement.setInt(4, paciente.prioridad)
        statement.executeUpdate()
        statement.close()

        pacientesArray.add(paciente)

        arbolPacientes.insertar(paciente)

        return paciente
    }

    fun obtenerTodos(): List<Paciente> = pacientesArray.toList()

    fun buscarPorId(id: Int): Paciente? {
        return pacientesArray.find { it.id == id }
    }

    fun buscarPorEdad(edad: Int): List<Paciente> {
        return arbolPacientes.buscarPorEdad(edad)
    }

    fun obtenerOrdenadosPorEdad(): List<Paciente> {
        return arbolPacientes.recorridoInOrden()
    }

    fun buscarPorRangoEdad(edadMin: Int, edadMax: Int): List<Paciente> {
        return arbolPacientes.buscarPorRango(edadMin, edadMax)
    }

    fun obtenerArreglo(): List<Paciente> = pacientesArray

    fun obtenerArbol(): ArbolBinarioBusqueda = arbolPacientes
}