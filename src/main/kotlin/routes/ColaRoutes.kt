package com.example.routes

import com.example.models.Response
import com.example.services.ColaService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.colaRoutes(colaService: ColaService) {

    route("/cola") {

        post("/agregar") {
            val parametros = call.receiveParameters()
            val pacienteId = parametros["pacienteId"]?.toIntOrNull()

            if (pacienteId == null) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Falta el parámetro 'pacienteId'")
                )
            }

            colaService.agregarACola(pacienteId)
                .onSuccess { mensaje ->
                    call.respond(Response(mensaje))
                }
                .onFailure { error ->
                    call.respond(
                        HttpStatusCode.BadRequest,
                        Response(error.message ?: "Error al agregar a la cola")
                    )
                }
        }

        get("/atender") {
            colaService.atenderSiguiente()
                .onSuccess { paciente ->
                    call.respond(
                        mapOf(
                            "mensaje" to "Atendiendo a paciente",
                            "paciente" to paciente,
                            "pacientes_restantes" to colaService.tamanio()
                        )
                    )
                }
                .onFailure { error ->
                    call.respond(
                        HttpStatusCode.NotFound,
                        Response(error.message ?: "No hay pacientes en la cola")
                    )
                }
        }

        get("/ver") {
            val cola = colaService.verCola()
            call.respond(
                mapOf(
                    "total_en_cola" to cola.size,
                    "siguiente" to colaService.verSiguiente(),
                    "cola" to cola
                )
            )
        }

        get("/siguiente") {
            val siguiente = colaService.verSiguiente()
            if (siguiente == null) {
                return@get call.respond(
                    HttpStatusCode.NotFound,
                    Response("No hay pacientes en la cola")
                )
            }
            call.respond(siguiente)
        }
    }
}