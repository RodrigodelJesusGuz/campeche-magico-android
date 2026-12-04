package com.rodrigogz.campechemagico.data.model

data class Transporte(
    val id: Int,
    val tipo: TipoTransporte,
    val nombre: String,
    val nombreEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val costo: String,
    val horarios: String,
    val telefono: String? = null,
    val sitioWeb: String? = null,
    val recomendaciones: String
)

enum class TipoTransporte {
    AUTOBUS,
    TAXI,
    COLECTIVO,
    BICICLETA,
    FERRY,
    RENTA_AUTO
}
