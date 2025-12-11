package com.example.routes

import com.example.models.Response
import com.example.services.PacienteService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.arbolRoutes(pacienteService: PacienteService) {

    route("/arbol") {

        get("/edad/{edad}") {
            val edad = call.parameters["edad"]?.toIntOrNull()

            if (edad == null || edad <= 0) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Edad inválida")
                )
            }

            val pacientes = pacienteService.buscarPorEdad(edad)
            call.respond(
                mapOf(
                    "edad_buscada" to edad,
                    "cantidad_encontrados" to pacientes.size,
                    "pacientes" to pacientes
                )
            )
        }

        get("/ordenado") {
            val pacientesOrdenados = pacienteService.obtenerOrdenadosPorEdad()
            call.respond(
                mapOf(
                    "mensaje" to "Pacientes ordenados por edad (recorrido in-orden del árbol)",
                    "cantidad" to pacientesOrdenados.size,
                    "pacientes" to pacientesOrdenados
                )
            )
        }

        get("/rango") {
            val edadMin = call.request.queryParameters["min"]?.toIntOrNull()
            val edadMax = call.request.queryParameters["max"]?.toIntOrNull()

            if (edadMin == null || edadMax == null) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Se requieren parámetros 'min' y 'max'")
                )
            }

            if (edadMin > edadMax) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("El mínimo no puede ser mayor que el máximo")
                )
            }

            val pacientes = pacienteService.buscarPorRangoEdad(edadMin, edadMax)
            call.respond(
                mapOf(
                    "rango" to mapOf("min" to edadMin, "max" to edadMax),
                    "cantidad" to pacientes.size,
                    "pacientes" to pacientes
                )
            )
        }
    }
}