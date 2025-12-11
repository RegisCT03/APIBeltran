package com.example.datastructures

class Cola<T> {
    private val elementos = mutableListOf<T>()

    fun encolar(elemento: T) {
        elementos.add(elemento)
    }

    fun desencolar(): T? {
        return if (elementos.isNotEmpty()) {
            elementos.removeAt(0)
        } else {
            null
        }
    }

    fun frente(): T? = elementos.firstOrNull()

    fun isEmpty() = elementos.isEmpty()

    fun size() = elementos.size

    fun getAll() = elementos.toList()

    fun clear() {
        elementos.clear()
    }
}