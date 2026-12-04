package com.rodrigogz.campechemagico.data.model

data class ContactoEmergencia(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val telefono: String,
    val descripcion: String,
    val descripcionEn: String,
    val icono: TipoEmergencia,
    val disponibilidad: String = "24/7"
)

enum class TipoEmergencia {
    POLICIA,
    BOMBEROS,
    AMBULANCIA,
    PROTECCION_CIVIL,
    CRUZ_ROJA,
    TURISMO,
    HOSPITAL,
    GUARDIA_COSTERA
}
