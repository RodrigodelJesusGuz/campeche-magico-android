package com.rodrigogz.campechemagico.data.model

data class Municipio(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val imagenRes: Int,
    val latitud: Double,
    val longitud: Double,
    val googleMapsUrl: String? = null // URL directa de Google Maps
)
