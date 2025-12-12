package com.example.routes

import com.example.models.*
import com.example.services.ActivosService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.activosRoutes(activosService: ActivosService) {

    route("/activos") {

        post("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("ID inválido")
                )
            }

            activosService.activar(id)
                .onSuccess { mensaje ->
                    call.respond(Response(mensaje))
                }
                .onFailure { error ->
                    val status = when (error.message) {
                        "Paciente no encontrado" -> HttpStatusCode.NotFound
                        "El paciente ya está activo" -> HttpStatusCode.Conflict
                        else -> HttpStatusCode.BadRequest
                    }
                    call.respond(status, Response(error.message ?: "Error"))
                }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                return@delete call.respond(
                    HttpStatusCode.BadRequest,
                    Response("ID inválido")
                )
            }

            activosService.desactivar(id)
                .onSuccess { mensaje ->
                    call.respond(Response(mensaje))
                }
                .onFailure { error ->
                    call.respond(
                        HttpStatusCode.NotFound,
                        Response(error.message ?: "Error")
                    )
                }
        }

        get {
            val idsActivos = activosService.obtenerIdsActivos()
            val pacientesActivos = activosService.obtenerPacientesActivos()

            call.respond(
                ActivosResponse(
                    total_activos = activosService.contarActivos(),
                    ids_activos = idsActivos.sorted(),
                    pacientes = pacientesActivos
                )
            )
        }

        get("/verificar/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("ID inválido")
                )
            }

            val estaActivo = activosService.estaActivo(id)
            call.respond(
                VerificarActivoResponse(
                    paciente_id = id,
                    esta_activo = estaActivo
                )
            )
        }
    }
}