package com.rodrigogz.campechemagico.data.model

data class Cupon(
    val id: Int,
    val titulo: String,
    val tituloEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val detalles: String, // Detalles completos de la oferta
    val detallesEn: String,
    val icono: String, // Nombre del ícono de Material Icons
    val tipo: TipoCupon, // Tipo de promoción
    val descuento: String? = null, // Ej: "20%", "2x1", "Gratis"
    val validoHasta: String? = null, // Ej: "31 Dic 2025"
    val codigo: String? = null // Código de canje opcional
)

enum class TipoCupon {
    ARTESANIA,
    RESTAURANTE,
    HOTEL,
    TOUR,
    MUSEO,
    TRANSPORTE,
    EVENTO,
    GENERAL
}
