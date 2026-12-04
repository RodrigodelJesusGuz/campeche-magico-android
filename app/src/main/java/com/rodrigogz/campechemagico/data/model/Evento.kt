package com.rodrigogz.campechemagico.data.model

data class Evento(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val fecha: String, // Formato: "15 Nov - 20 Nov 2024"
    val imagenRes: Int, // Recurso drawable local
    val lugar: String,
    val lugarEn: String,
    val municipioId: Int,
    val isDestacado: Boolean = false, // Marca eventos destacados con animación
    val enVivo: Boolean = false // Marca eventos que están sucediendo ahora/hoy
)
