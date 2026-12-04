package com.rodrigogz.campechemagico.data.model

data class Artesania(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val categoria: CategoriaArtesania,
    val descripcion: String,
    val descripcionEn: String,
    val imagenes: List<Int>,
    val dondeComprar: String,
    val dondeComprarEn: String,
    val municipioOrigen: String,
    val artesanos: String? = null
)

enum class CategoriaArtesania {
    TEXTIL,
    CERAMICA,
    MADERA,
    JOYERIA,
    SOMBRERO,
    HAMACA,
    BORDADO,
    TALABARTERIA
}
