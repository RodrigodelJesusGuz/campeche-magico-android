package com.rodrigogz.campechemagico.data.model

data class PlatoTipico(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val imagenRes: Int,
    val ingredientesPrincipales: List<String>,
    val ingredientesPrincipalesEn: List<String>,
    val categoria: CategoriaGastronomica,
    val restaurantesRecomendados: List<Int> = emptyList()
)

enum class CategoriaGastronomica {
    PLATO_FUERTE,
    POSTRE,
    BEBIDA,
    ENTRADA,
    ANTOJITO
}
