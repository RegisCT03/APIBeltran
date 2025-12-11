package com.example.datastructures

import com.example.models.Paciente

class NodoArbol(
    val paciente: Paciente,
    var izquierda: NodoArbol? = null,
    var derecha: NodoArbol? = null
)
class ArbolBinarioBusqueda {
    var raiz: NodoArbol? = null

    fun insertar(paciente: Paciente) {
        raiz = insertarRecursivo(raiz, paciente)
    }

    private fun insertarRecursivo(nodo: NodoArbol?, paciente: Paciente): NodoArbol {
        if (nodo == null) return NodoArbol(paciente)

        when {
            paciente.edad < nodo.paciente.edad ->
                nodo.izquierda = insertarRecursivo(nodo.izquierda, paciente)
            else ->
                nodo.derecha = insertarRecursivo(nodo.derecha, paciente)
        }
        return nodo
    }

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
        if (nodo == null) return

        if (edad < nodo.paciente.edad) {
            buscarPorEdadRecursivo(nodo.izquierda, edad, resultado)
        }
        else if (edad == nodo.paciente.edad) {
            buscarPorEdadRecursivo(nodo.izquierda, edad, resultado)
            resultado.add(nodo.paciente)
            buscarPorEdadRecursivo(nodo.derecha, edad, resultado)
        }
        else {
            buscarPorEdadRecursivo(nodo.derecha, edad, resultado)
        }
    }

    fun recorridoInOrden(): List<Paciente> {
        val resultado = mutableListOf<Paciente>()
        recorridoInOrdenRecursivo(raiz, resultado)
        return resultado
    }

    private fun recorridoInOrdenRecursivo(nodo: NodoArbol?, resultado: MutableList<Paciente>) {
        if (nodo == null) return

        recorridoInOrdenRecursivo(nodo.izquierda, resultado)

        resultado.add(nodo.paciente)

        recorridoInOrdenRecursivo(nodo.derecha, resultado)
    }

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

        if (nodo.paciente.edad > edadMin) {
            buscarPorRangoRecursivo(nodo.izquierda, edadMin, edadMax, resultado)
        }

        if (nodo.paciente.edad >= edadMin && nodo.paciente.edad <= edadMax) {
            resultado.add(nodo.paciente)
        }

        if (nodo.paciente.edad < edadMax) {
            buscarPorRangoRecursivo(nodo.derecha, edadMin, edadMax, resultado)
        }
    }

    fun contar(): Int {
        return contarRecursivo(raiz)
    }

    private fun contarRecursivo(nodo: NodoArbol?): Int {
        if (nodo == null) return 0
        return 1 + contarRecursivo(nodo.izquierda) + contarRecursivo(nodo.derecha)
    }
}
