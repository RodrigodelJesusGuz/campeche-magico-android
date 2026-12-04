package com.rodrigogz.campechemagico.data.model

data class Restaurante(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val descripcionEn: String,
    val imagenRes: Int,
    val tipo: String, // "Mariscos", "Regional", "Internacional", etc.
    val tipoEn: String,
    val municipioId: Int,
    val calificacion: Float = 4.5f
)
