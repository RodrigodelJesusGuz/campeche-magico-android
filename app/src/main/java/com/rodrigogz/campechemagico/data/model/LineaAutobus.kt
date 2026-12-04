package com.rodrigogz.campechemagico.data.model

data class LineaAutobus(
    val id: Int,
    val nombre: String, // ADO, AU, Sur
    val descripcion: String,
    val descripcionEn: String,
    val sitioWeb: String?,
    val tipoServicio: TipoServicioAutobus
)

enum class TipoServicioAutobus {
    PRIMERA_CLASE,
    SEGUNDA_CLASE,
    EJECUTIVO,
    LOCAL
}
