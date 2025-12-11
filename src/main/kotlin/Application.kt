package com.example

import com.example.config.DatabaseConfig
import com.example.repositories.*
import com.example.services.*
import com.example.routes.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.json.Json

fun main() {
    println("\n🚀 Iniciando API de Gestión de Pacientes...")

    // Mostrar configuración
    DatabaseConfig.imprimirConfiguracion()

    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        try {
            // Configurar base de datos
            val connection = DatabaseConfig.getConnection()
            DatabaseConfig.inicializarTablas(connection)

            // Inicializar Repositories
            val pacienteRepository = PacienteRepository(connection)
            val citaRepository = CitaRepository(connection)
            val historialRepository = HistorialRepository(connection)

            // Inicializar Services
            val pacienteService = PacienteService(pacienteRepository, historialRepository)
            val colaService = ColaService(pacienteRepository, historialRepository)
            val activosService = ActivosService(pacienteRepository, historialRepository)
            val citaService = CitaService(citaRepository, pacienteRepository, historialRepository)
            val historialService = HistorialService(historialRepository)

            // Configurar plugins
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                })
            }

            // Configurar rutas
            routing {
                // Página de inicio
                get("/") {
                    call.respondText(
                        """
                        ╔═══════════════════════════════════════════════════════════════╗
                        ║   API de Gestión de Pacientes - Estructuras de Datos         ║
                        ╚═══════════════════════════════════════════════════════════════╝
                        
                        📊 ESTRUCTURAS IMPLEMENTADAS:
                        
                        1️⃣  ARREGLOS (2):
                            ├─ Pacientes: Almacenamiento principal
                            └─ Historial: Log de acciones
                        
                        2️⃣  PILA:
                            └─ Deshacer acciones (LIFO)
                        
                        3️⃣  COLA:
                            └─ Cola de espera (FIFO)
                        
                        4️⃣  ÁRBOL BINARIO:
                            └─ Búsqueda por edad (O(log n))
                        
                        5️⃣  CONJUNTO:
                            └─ Pacientes activos únicos
                        
                        6️⃣  DICCIONARIO:
                            └─ Citas por paciente (O(1))
                        
                        ═══════════════════════════════════════════════════════════════
                        
                        📋 ENDPOINTS DISPONIBLES:
                        
                        PACIENTES (Arreglo + Árbol):
                          POST   /pacientes              Registrar paciente
                          GET    /pacientes              Listar todos
                          GET    /pacientes/{id}         Buscar por ID
                        
                        COLA DE ESPERA (Cola FIFO):
                          POST   /cola/agregar           Agregar a cola
                          GET    /cola/atender           Atender siguiente
                          GET    /cola/ver               Ver cola actual
                          GET    /cola/siguiente         Ver siguiente sin atender
                        
                        HISTORIAL (Arreglo + Pila):
                          GET    /historial              Ver historial completo
                          POST   /historial/deshacer     Deshacer última acción
                          GET    /historial/ultima       Ver última acción
                        
                        ÁRBOL (Búsqueda por edad):
                          GET    /arbol/edad/{edad}      Buscar por edad
                          GET    /arbol/ordenado         Pacientes ordenados
                          GET    /arbol/rango?min=X&max=Y  Buscar por rango
                        
                        PACIENTES ACTIVOS (Conjunto):
                          POST   /activos/{id}           Activar paciente
                          DELETE /activos/{id}           Desactivar paciente
                          GET    /activos                Ver todos activos
                          GET    /activos/verificar/{id} Verificar si está activo
                        
                        CITAS (Diccionario):
                          POST   /citas                  Crear cita
                          GET    /citas/{pacienteId}     Ver citas de paciente
                          GET    /citas                  Ver todas las citas
                        
                        ESTADÍSTICAS:
                          GET    /estadisticas           Resumen completo
                        
                        ═══════════════════════════════════════════════════════════════
                        
                        💡 Ejemplo de uso rápido:
                        
                        1. Registrar paciente:
                           curl -X POST http://localhost:8080/pacientes \
                             -d "nombre=Juan Pérez&edad=30&prioridad=1"
                        
                        2. Ver estadísticas:
                           curl http://localhost:8080/estadisticas
                        
                        ═══════════════════════════════════════════════════════════════
                        
                        🎓 Proyecto Académico - Estructuras de Datos
                        📚 Ver pruebas.http para ejemplos completos
                        
                        """.trimIndent(),
                        ContentType.Text.Plain
                    )
                }

                // Registrar todas las rutas
                pacienteRoutes(pacienteService)
                colaRoutes(colaService)
                historialRoutes(historialService)
                arbolRoutes(pacienteService)
                activosRoutes(activosService)
                citaRoutes(citaService)
                estadisticasRoutes(
                    pacienteService,
                    colaService,
                    activosService,
                    citaService,
                    historialService
                )
            }

            println("\n✅ Servidor iniciado exitosamente")
            println("📍 URL: http://localhost:8080")
            println("📊 Todas las estructuras de datos están activas")
            println("\n💡 Presiona Ctrl+C para detener el servidor\n")

        } catch (e: Exception) {
            println("\n❌ ERROR AL INICIAR EL SERVIDOR:")
            println("   ${e.message}")
            println("\n🔧 Verifica:")
            println("   1. PostgreSQL está corriendo")
            println("   2. Las credenciales en .env son correctas")
            println("   3. La base de datos 'physiotime_db' existe")
            throw e
        }
    }.start(wait = true)
}