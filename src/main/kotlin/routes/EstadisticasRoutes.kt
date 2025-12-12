package com.example.routes

import com.example.models.*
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
        val citasStats = citaService.obtenerEstadisticas()
        val historialStats = historialService.obtenerEstadisticas()

        val estadisticas = EstadisticasGeneralesResponse(
            pacientes = EstadisticasPacientes(
                total = pacienteService.obtenerTodos().size,
                estructura = "ARREGLO + ÁRBOL BINARIO"
            ),
            cola_espera = EstadisticasCola(
                pacientes_en_cola = colaService.tamanio(),
                siguiente = colaService.verSiguiente()?.nombre ?: "Ninguno",
                estructura = "COLA (FIFO)"
            ),
            pacientes_activos = EstadisticasActivos(
                total = activosService.contarActivos(),
                estructura = "CONJUNTO (Set)"
            ),
            citas = EstadisticasCitasGeneral(
                pacientes_con_citas = citasStats["pacientes_con_citas"] as Int,
                total_citas = citasStats["total_citas"] as Int,
                promedio_citas_por_paciente = citasStats["promedio_citas_por_paciente"] as Double,
                estructura = "DICCIONARIO (Map)"
            ),
            historial = EstadisticasHistorialGeneral(
                total_acciones = historialStats["total_acciones"] as Int,
                acciones_por_deshacer = historialStats["acciones_por_deshacer"] as Int,
                ultima_accion = historialStats["ultima_accion"] as String,
                estructura = "ARREGLO + PILA"
            ),
            estructuras_implementadas = listOf(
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