package com.example.repositories

import com.example.datastructures.Pila
import java.sql.Connection
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class HistorialRepository(private val connection: Connection) {

    private val historialArray = mutableListOf<String>()

    private val pilaDeshacer = Pila<String>()

    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    init {
        cargarHistorialDeDB()
    }
    private fun cargarHistorialDeDB() {
        val statement = connection.createStatement()
        val resultSet = statement.executeQuery(
            "SELECT accion FROM historial ORDER BY fecha_hora"
        )

        while (resultSet.next()) {
            val accion = resultSet.getString("accion")
            historialArray.add(accion)
            pilaDeshacer.push(accion)
        }
        resultSet.close()
        statement.close()
    }

    fun registrar(accion: String) {
        val fechaHora = LocalDateTime.now().format(dateFormatter)

        val statement = connection.prepareStatement(
            "INSERT INTO historial (accion, fecha_hora) VALUES (?, ?)"
        )
        statement.setString(1, accion)
        statement.setString(2, fechaHora)
        statement.executeUpdate()
        statement.close()

        historialArray.add(accion)

        pilaDeshacer.push(accion)
    }

    fun obtenerHistorial(): List<String> = historialArray.toList()

    fun deshacer(): String? {
        return pilaDeshacer.pop()
    }

    fun verUltima(): String? {
        return pilaDeshacer.peek()
    }

    fun tamanioPilaDeshacer(): Int {
        return pilaDeshacer.size()
    }

    fun obtenerEstadisticas(): Map<String, Any> {
        return mapOf(
            "total_acciones" to historialArray.size,
            "acciones_por_deshacer" to pilaDeshacer.size(),
            "ultima_accion" to (pilaDeshacer.peek() ?: "Ninguna")
        )
    }
}