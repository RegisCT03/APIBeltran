package com.example.datastructures

import com.example.models.Paciente

/**
 * Nodo del árbol binario
 */
class NodoArbol(
    val paciente: Paciente,
    var izquierda: NodoArbol? = null,
    var derecha: NodoArbol? = null
)

/**
 * ESTRUCTURA DE DATOS: ÁRBOL BINARIO DE BÚSQUEDA (BST)
 *
 * Árbol ordenado donde:
 * - Cada nodo tiene como máximo 2 hijos
 * - Hijo izquierdo: valores menores
 * - Hijo derecho: valores mayores o iguales
 *
 * Casos de uso:
 * - Búsqueda eficiente de datos ordenados
 * - Sistemas de índices en bases de datos
 * - Rangos de valores
 *
 * Ventaja: Búsqueda en O(log n) promedio vs O(n) en arreglo
 */
class ArbolBinarioBusqueda {
    var raiz: NodoArbol? = null

    /**
     * Inserta un paciente en el árbol
     * El árbol se ordena por edad del paciente
     * Complejidad: O(log n) promedio, O(n) peor caso
     */
    fun insertar(paciente: Paciente) {
        raiz = insertarRecursivo(raiz, paciente)
    }

    private fun insertarRecursivo(nodo: NodoArbol?, paciente: Paciente): NodoArbol {
        // Caso base: posición vacía encontrada
        if (nodo == null) return NodoArbol(paciente)

        // Decidir si ir a la izquierda o derecha según la edad
        when {
            paciente.edad < nodo.paciente.edad ->
                nodo.izquierda = insertarRecursivo(nodo.izquierda, paciente)
            else ->
                nodo.derecha = insertarRecursivo(nodo.derecha, paciente)
        }
        return nodo
    }

    /**
     * Busca todos los pacientes con una edad específica
     * Complejidad: O(log n + k) donde k es el número de resultados
     *
     * IMPORTANTE: Este método busca en TODAS las ramas porque
     * puede haber múltiples pacientes con la misma edad
     */
    fun buscarPorEdad(edad: Int): List<Paciente> {
        val resultado = mutableListOf<Paciente>()
        buscarPorEdadRecursivo(raiz, edad, resultado)
        return resultado
    }

    private fun buscarPorEdadRecursivo(
        nodo: NodoArbol?,
        edad: Int,
        resultado: MutableList<Paciente>
    ) {
        // Caso base: nodo vacío
        if (nodo == null) return

        // Explorar subárbol izquierdo si la edad buscada es menor o igual
        if (edad <= nodo.paciente.edad) {
            buscarPorEdadRecursivo(nodo.izquierda, edad, resultado)
        }

        // Si coincide la edad, agregar al resultado
        if (nodo.paciente.edad == edad) {
            resultado.add(nodo.paciente)
        }

        // Explorar subárbol derecho si la edad buscada es mayor o igual
        if (edad >= nodo.paciente.edad) {
            buscarPorEdadRecursivo(nodo.derecha, edad, resultado)
        }
    }

    /**
     * RECORRIDO IN-ORDEN (Izquierda-Raíz-Derecha)
     *
     * Este recorrido visita los nodos en orden ascendente por edad
     * Es equivalente a ordenar los pacientes de menor a mayor edad
     *
     * Complejidad: O(n) - visita cada nodo una vez
     */
    fun recorridoInOrden(): List<Paciente> {
        val resultado = mutableListOf<Paciente>()
        recorridoInOrdenRecursivo(raiz, resultado)
        return resultado
    }

    private fun recorridoInOrdenRecursivo(nodo: NodoArbol?, resultado: MutableList<Paciente>) {
        if (nodo == null) return

        // 1. Visitar subárbol izquierdo (menores)
        recorridoInOrdenRecursivo(nodo.izquierda, resultado)

        // 2. Visitar nodo actual (raíz)
        resultado.add(nodo.paciente)

        // 3. Visitar subárbol derecho (mayores)
        recorridoInOrdenRecursivo(nodo.derecha, resultado)
    }

    /**
     * Busca pacientes en un rango de edades
     * Complejidad: O(log n + k) donde k es el número de resultados
     */
    fun buscarPorRango(edadMin: Int, edadMax: Int): List<Paciente> {
        val resultado = mutableListOf<Paciente>()
        buscarPorRangoRecursivo(raiz, edadMin, edadMax, resultado)
        return resultado
    }

    private fun buscarPorRangoRecursivo(
        nodo: NodoArbol?,
        edadMin: Int,
        edadMax: Int,
        resultado: MutableList<Paciente>
    ) {
        if (nodo == null) return

        // Si la edad del nodo es mayor que el mínimo, explorar izquierda
        if (nodo.paciente.edad > edadMin) {
            buscarPorRangoRecursivo(nodo.izquierda, edadMin, edadMax, resultado)
        }

        // Si el nodo está en el rango, agregarlo
        if (nodo.paciente.edad >= edadMin && nodo.paciente.edad <= edadMax) {
            resultado.add(nodo.paciente)
        }

        // Si la edad del nodo es menor que el máximo, explorar derecha
        if (nodo.paciente.edad < edadMax) {
            buscarPorRangoRecursivo(nodo.derecha, edadMin, edadMax, resultado)
        }
    }

    /**
     * Cuenta el número total de nodos en el árbol
     * Complejidad: O(n)
     */
    fun contar(): Int {
        return contarRecursivo(raiz)
    }

    private fun contarRecursivo(nodo: NodoArbol?): Int {
        if (nodo == null) return 0
        return 1 + contarRecursivo(nodo.izquierda) + contarRecursivo(nodo.derecha)
    }

    /**
     * Imprime el árbol en formato visual (para debugging)
     */
    fun imprimirArbol() {
        imprimirArbolRecursivo(raiz, "", true)
    }

    private fun imprimirArbolRecursivo(nodo: NodoArbol?, prefijo: String, esUltimo: Boolean) {
        if (nodo == null) return

        println(prefijo + (if (esUltimo) "└── " else "├── ") +
                "${nodo.paciente.nombre} (${nodo.paciente.edad} años)")

        val extension = if (esUltimo) "    " else "│   "

        if (nodo.izquierda != null || nodo.derecha != null) {
            if (nodo.izquierda != null) {
                imprimirArbolRecursivo(nodo.izquierda, prefijo + extension, nodo.derecha == null)
            }
            if (nodo.derecha != null) {
                imprimirArbolRecursivo(nodo.derecha, prefijo + extension, true)
            }
        }
    }
}