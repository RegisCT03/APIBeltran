package com.example.routes

import com.example.models.Response
import com.example.services.PacienteService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

fun Route.pacienteRoutes(pacienteService: PacienteService) {

    route("/pacientes") {

        post {
            val parametros = call.receiveParameters()
            val nombre = parametros["nombre"]
            val edad = parametros["edad"]?.toIntOrNull()
            val prioridad = parametros["prioridad"]?.toIntOrNull() ?: 2

            if (nombre.isNullOrBlank()) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Falta el parámetro 'nombre'")
                )
            }

            if (edad == null || edad <= 0) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("El parámetro 'edad' debe ser un número mayor a 0")
                )
            }

            if (prioridad !in 1..3) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("La prioridad debe ser 1, 2 o 3")
                )
            }

            val paciente = pacienteService.registrar(nombre, edad, prioridad)

            call.respond(
                HttpStatusCode.Created,
                Response(
                    "Paciente registrado exitosamente",
                    Json.encodeToString(
                        com.example.models.Paciente.serializer(),
                        paciente
                    )
                )
            )
        }

        get {
            val pacientes = pacienteService.obtenerTodos()
            call.respond(pacientes)
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("ID inválido")
                )
            }

            val paciente = pacienteService.buscarPorId(id)
            if (paciente == null) {
                return@get call.respond(
                    HttpStatusCode.NotFound,
                    Response("Paciente no encontrado")
                )
            }

            call.respond(paciente)
        }
    }
}