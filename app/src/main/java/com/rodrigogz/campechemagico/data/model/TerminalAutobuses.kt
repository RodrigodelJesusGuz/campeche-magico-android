package com.rodrigogz.campechemagico.data.model

data class TerminalAutobuses(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val municipio: String,
    val municipioEn: String,
    val direccion: String,
    val direccionEn: String,
    val telefono: String,
    val latitud: Double,
    val longitud: Double,
    val googleMapsUrl: String? = null
)
