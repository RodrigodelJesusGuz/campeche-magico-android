package com.rodrigogz.campechemagico.data.model

data class EpocaHistorica(
    val id: Int,
    val titulo: String,
    val tituloEn: String,
    val periodo: String,
    val periodoEn: String,
    val descripcionBreve: String,
    val descripcionBreveEn: String,
    val descripcionCompleta: String,
    val descripcionCompletaEn: String,
    val imagenRes: Int,
    val color: Long // Color en formato 0xFFRRGGBB
)
