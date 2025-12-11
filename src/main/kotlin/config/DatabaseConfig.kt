package com.example.config

import io.github.cdimascio.dotenv.dotenv
import java.sql.Connection
import java.sql.DriverManager

object DatabaseConfig {

    private val dotenv = dotenv {
        ignoreIfMissing = true
    }

    private const val JDBC_DRIVER = "org.postgresql.Driver"

    private val DB_HOST = dotenv["DB_HOST"] ?: "localhost"
    private val DB_PORT = dotenv["DB_PORT"] ?: "5432"
    private val DB_NAME = dotenv["DB_NAME"] ?: "physiotime_db"
    private val DB_USER = dotenv["DB_USER"] ?: "postgres"
    private val DB_PASSWORD = dotenv["DB_PASSWORD"] ?: "postgres"

    private val DB_URL = "jdbc:postgresql://$DB_HOST:$DB_PORT/$DB_NAME"

    fun getConnection(): Connection {
        try {
            Class.forName(JDBC_DRIVER)
            val connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)
            println("✅ Conexión exitosa a PostgreSQL")
            println("   📍 Host: $DB_HOST:$DB_PORT")
            println("   📊 Base de datos: $DB_NAME")
            return connection
        } catch (e: Exception) {
            println("❌ Error al conectar a PostgreSQL:")
            println("   URL: $DB_URL")
            println("   Usuario: $DB_USER")
            println("   Error: ${e.message}")
            throw e
        }
    }

    fun inicializarTablas(connection: Connection) {
        val statement = connection.createStatement()

        try {
            // Crear tabla pacientes
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS pacientes (
                    id INT PRIMARY KEY,
                    nombre VARCHAR(200) NOT NULL,
                    edad INT NOT NULL,
                    prioridad INT NOT NULL DEFAULT 2,
                    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
            """)

            // Crear tabla citas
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

            // Crear tabla historial
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS historial (
                    id SERIAL PRIMARY KEY,
                    accion TEXT NOT NULL,
                    fecha_hora VARCHAR(50) NOT NULL
                )
            """)

            println("✅ Tablas inicializadas correctamente")

        } catch (e: Exception) {
            println("❌ Error al crear tablas: ${e.message}")
            throw e
        } finally {
            statement.close()
        }
    }

    fun imprimirConfiguracion() {
        println("\n═══════════════════════════════════════")
        println("⚙️  CONFIGURACIÓN DE BASE DE DATOS")
        println("═══════════════════════════════════════")
        println("Host:     $DB_HOST")
        println("Puerto:   $DB_PORT")
        println("Database: $DB_NAME")
        println("Usuario:  $DB_USER")
        println("Password: ${"*".repeat(DB_PASSWORD.length)}")
        println("URL:      $DB_URL")
        println("═══════════════════════════════════════\n")
    }
}