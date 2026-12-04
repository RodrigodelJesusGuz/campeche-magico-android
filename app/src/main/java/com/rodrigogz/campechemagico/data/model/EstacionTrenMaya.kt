package com.rodrigogz.campechemagico.data.model

data class EstacionTrenMaya(
    val id: Int,
    val nombre: String, // Nombre propio (no traducir)
    val municipio: String,
    val municipioEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val atractivosCercanos: String,
    val atractivosCercanosEn: String,
    val conexiones: String?,
    val conexionesEn: String?,
    val latitud: Double,
    val longitud: Double,
    val imagenRes: Int,
    val googleMapsUrl: String? = null
)
