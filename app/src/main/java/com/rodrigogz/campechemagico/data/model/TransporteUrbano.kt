package com.rodrigogz.campechemagico.data.model

data class TransporteUrbano(
    val municipio: String,
    val municipioEn: String,
    val tieneCamiones: Boolean,
    val tieneCombis: Boolean,
    val horarioInicio: String,       // "5:00 AM"
    val horarioFinLV: String,         // Lunes a Viernes
    val horarioFinSD: String,         // Sábados y Domingos
    val notas: String = "",           // Notas adicionales en español
    val notasEn: String = ""          // Notas adicionales en inglés
)
