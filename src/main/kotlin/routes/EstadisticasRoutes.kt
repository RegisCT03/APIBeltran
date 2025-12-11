package com.example.routes

import com.example.services.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.estadisticasRoutes(
    pacienteService: PacienteService,
    colaService: ColaService,
    activosService: ActivosService,
    citaService: CitaService,
    historialService: HistorialService
) {
    get("/estadisticas") {
        val estadisticas = mapOf(
            "pacientes" to mapOf(
                "total" to pacienteService.obtenerTodos().size,
                "estructura" to "ARREGLO + ÁRBOL BINARIO"
            ),
            "cola_espera" to mapOf(
                "pacientes_en_cola" to colaService.tamanio(),
                "siguiente" to (colaService.verSiguiente()?.nombre ?: "Ninguno"),
                "estructura" to "COLA (FIFO)"
            ),
            "pacientes_activos" to mapOf(
                "total" to activosService.contarActivos(),
                "estructura" to "CONJUNTO (Set)"
            ),
            "citas" to citaService.obtenerEstadisticas() + mapOf(
                "estructura" to "DICCIONARIO (Map)"
            ),
            "historial" to historialService.obtenerEstadisticas() + mapOf(
                "estructura" to "ARREGLO + PILA"
            ),
            "estructuras_implementadas" to listOf(
                "2 Arreglos: pacientes + historial",
                "1 Pila: deshacer acciones",
                "1 Cola: orden de atención FIFO",
                "1 Árbol Binario: búsqueda por edad",
                "1 Conjunto: IDs únicos de activos",
                "1 Diccionario: citas por paciente"
            )
        )

        call.respond(estadisticas)
    }
}