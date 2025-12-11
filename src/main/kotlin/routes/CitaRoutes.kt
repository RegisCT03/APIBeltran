package com.example.routes

import com.example.models.Response
import com.example.services.CitaService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.builtins.serializer

fun Route.citaRoutes(citaService: CitaService) {

    route("/citas") {

        post {
            val parametros = call.receiveParameters()
            val pacienteId = parametros["pacienteId"]?.toIntOrNull()
            val fecha = parametros["fecha"]
            val descripcion = parametros["descripcion"] ?: "Consulta general"

            if (pacienteId == null) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Falta el parámetro 'pacienteId'")
                )
            }

            if (fecha.isNullOrBlank()) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Falta el parámetro 'fecha'")
                )
            }

            citaService.crear(pacienteId, fecha, descripcion)
                .onSuccess { cita ->
                    call.respond(
                        HttpStatusCode.Created,
                        Response(
                            "Cita creada exitosamente",
                            Json.encodeToString(
                                com.example.models.Cita.serializer(),
                                cita
                            )
                        )
                    )
                }
                .onFailure { error ->
                    call.respond(
                        HttpStatusCode.BadRequest,
                        Response(error.message ?: "Error al crear la cita")
                    )
                }
        }

        get("/{pacienteId}") {
            val pacienteId = call.parameters["pacienteId"]?.toIntOrNull()

            if (pacienteId == null) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("ID de paciente inválido")
                )
            }

            val citas = citaService.obtenerPorPaciente(pacienteId)
            call.respond(
                mapOf(
                    "paciente_id" to pacienteId,
                    "cantidad_citas" to citas.size,
                    "citas" to citas
                )
            )
        }

        get {
            val citas = citaService.obtenerTodas()
            val estadisticas = citaService.obtenerEstadisticas()

            call.respond(
                mapOf(
                    "estadisticas" to estadisticas,
                    "citas" to citas
                )
            )
        }
    }
}