package com.rodrigogz.campechemagico.data.model

data class AppTransporte(
    val id: Int,
    val nombre: String, // Uber, DiDi, InDriver
    val descripcion: String,
    val descripcionEn: String,
    val disponibleEn: String, // "Campeche capital y Ciudad del Carmen"
    val disponibleEnEn: String
)
