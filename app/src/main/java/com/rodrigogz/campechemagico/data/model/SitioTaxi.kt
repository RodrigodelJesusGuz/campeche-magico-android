package com.rodrigogz.campechemagico.data.model

data class SitioTaxi(
    val id: Int,
    val municipio: String,
    val municipioEn: String,
    val nombre: String,
    val nombreEn: String,
    val telefono: String,
    val ubicacion: String?,
    val ubicacionEn: String?
)
