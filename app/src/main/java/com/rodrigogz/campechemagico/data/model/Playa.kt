package com.rodrigogz.campechemagico.data.model

data class Playa(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val actividades: List<String>,
    val actividadesEn: List<String>,
    val imagenes: List<Int>,
    val municipioId: Int,
    val latitud: Double,
    val longitud: Double,
    val servicios: List<String> = emptyList(),
    val serviciosEn: List<String> = emptyList(),
    val googleMapsUrl: String? = null // URL directa de Google Maps
)
