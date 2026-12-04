package com.rodrigogz.campechemagico.data.model

data class RutaTematica(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val duracion: String,
    val dificultad: Dificultad,
    val sitiosIncluidos: List<Int>, // IDs de sitios
    val imagenes: List<Int>,
    val recomendaciones: String,
    val recomendacionesEn: String,
    val distanciaKm: Double,
    val mejorEpoca: String
)

enum class Dificultad {
    FACIL,
    MODERADA,
    DIFICIL
}
