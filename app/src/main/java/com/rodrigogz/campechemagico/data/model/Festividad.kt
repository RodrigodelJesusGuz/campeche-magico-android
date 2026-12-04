package com.rodrigogz.campechemagico.data.model

data class Festividad(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val fecha: String,
    val fechaEn: String,
    val descripcion: String,
    val descripcionEn: String,
    val actividades: List<String>,
    val actividadesEn: List<String>,
    val imagenes: List<Int>,
    val duracion: String,
    val duracionEn: String,
    val ubicacionPrincipal: String,
    val ubicacionPrincipalEn: String,
    val importancia: ImportanciaFestividad,
    val destacado: Boolean = false,
    val enVivo: Boolean = false
)

enum class ImportanciaFestividad {
    INTERNACIONAL,
    NACIONAL,
    ESTATAL,
    LOCAL
}
