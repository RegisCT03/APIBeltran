package com.example.routes

import com.example.models.*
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
                    Response("Edad inválida. Debe ser un número mayor a 0")
                )
            }

            val pacientes = pacienteService.buscarPorEdad(edad)

            call.respond(
                BusquedaEdadResponse(
                    edad_buscada = edad,
                    cantidad_encontrados = pacientes.size,
                    pacientes = pacientes
                )
            )
        }

        get("/ordenado") {
            val pacientesOrdenados = pacienteService.obtenerOrdenadosPorEdad()

            call.respond(
                PacientesOrdenadosResponse(
                    mensaje = "Pacientes ordenados por edad (recorrido in-orden del árbol)",
                    cantidad = pacientesOrdenados.size,
                    pacientes = pacientesOrdenados
                )
            )
        }

        get("/rango") {
            val edadMin = call.request.queryParameters["min"]?.toIntOrNull()
            val edadMax = call.request.queryParameters["max"]?.toIntOrNull()

            if (edadMin == null || edadMax == null) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    Response("Se requieren parámetros 'min' y 'max' numéricos")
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
                BusquedaRangoResponse(
                    rango = RangoEdad(min = edadMin, max = edadMax),
                    cantidad = pacientes.size,
                    pacientes = pacientes
                )
            )
        }
    }
}