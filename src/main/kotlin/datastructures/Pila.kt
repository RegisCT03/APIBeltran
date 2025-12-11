package com.example.datastructures

class Pila<T> {
    private val elementos = mutableListOf<T>()

    fun push(elemento: T) {
        elementos.add(elemento)
    }

    fun pop(): T? {
        return if (elementos.isNotEmpty()) {
            elementos.removeAt(elementos.size - 1)
        } else {
            null
        }
    }

    fun peek(): T? = elementos.lastOrNull()

    fun isEmpty() = elementos.isEmpty()

    fun size() = elementos.size

    fun getAll() = elementos.toList()

    fun clear() {
        elementos.clear()
    }
}