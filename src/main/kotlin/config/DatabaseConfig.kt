package com.example.config

import java.sql.Connection
import java.sql.DriverManager

object DatabaseConfig {

    private const val JDBC_DRIVER = "org.postgresql.Driver"
    private const val DB_URL = "jdbc:postgresql://localhost:5432/physiotime_db"
    private const val USER = "postgres"
    private const val PASSWORD = "postgres"

    fun getConnection(): Connection {
        Class.forName(JDBC_DRIVER)
        return DriverManager.getConnection(DB_URL, USER, PASSWORD)
    }

    fun inicializarTablas(connection: Connection) {
        val statement = connection.createStatement()

        statement.executeUpdate("""
            CREATE TABLE IF NOT EXISTS pacientes (
                id INT PRIMARY KEY,
                nombre VARCHAR(200) NOT NULL,
                edad INT NOT NULL,
                prioridad INT NOT NULL DEFAULT 2,
                fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        """)

        statement.executeUpdate("""
            CREATE TABLE IF NOT EXISTS citas (
                id INT PRIMARY KEY,
                paciente_id INT NOT NULL,
                fecha VARCHAR(50) NOT NULL,
                descripcion TEXT NOT NULL,
                fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (paciente_id) REFERENCES pacientes(id)
            )
        """)

        statement.executeUpdate("""
            CREATE TABLE IF NOT EXISTS historial (
                id SERIAL PRIMARY KEY,
                accion TEXT NOT NULL,
                fecha_hora VARCHAR(50) NOT NULL
            )
        """)

        statement.close()
        println("✅ Tablas inicializadas correctamente")
    }
}