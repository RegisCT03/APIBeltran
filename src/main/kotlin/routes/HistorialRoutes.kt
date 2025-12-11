package com.example.routes

import com.example.models.Response
import com.example.services.HistorialService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.historialRoutes(historialService: HistorialService) {

    route("/historial") {

        get {
            val historial = historialService.obtenerHistorial()
            val estadisticas = historialService.obtenerEstadisticas()

            call.respond(
                mapOf(
                    "estadisticas" to estadisticas,
                    "historial" to historial
                )
            )
        }

        post("/deshacer") {
            historialService.deshacer()
                .onSuccess { accion ->
                    val estadisticas = historialService.obtenerEstadisticas()
                    call.respond(
                        Response(
                            "Acción deshecha: $accion",
                            "Acciones restantes por deshacer: ${estadisticas["acciones_por_deshacer"]}"
                        )
                    )
                }
                .onFailure { error ->
                    call.respond(
                        HttpStatusCode.NotFound,
                        Response(error.message ?: "No hay acciones para deshacer")
                    )
                }
        }

        get("/ultima") {
            val ultima = historialService.verUltima()
            if (ultima == null) {
                return@get call.respond(
                    HttpStatusCode.NotFound,
                    Response("No hay acciones en el historial")
                )
            }

            call.respond(
                mapOf(
                    "ultima_accion" to ultima
                )
            )
        }
    }
}