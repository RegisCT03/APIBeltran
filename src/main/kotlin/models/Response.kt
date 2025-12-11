package com.example.models


import kotlinx.serialization.Serializable

@Serializable
data class Response(
    val mensaje: String,
    val datos: String? = null
)