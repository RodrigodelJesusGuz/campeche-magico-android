package com.rodrigogz.campechemagico.data.model

data class Sitio(
    val id: Int,
    val nombre: String,
    val nombreEn: String,
    val tipo: TipoSitio,
    val descripcionBreve: String,
    val descripcionBreveEn: String,
    val descripcionCompleta: String,
    val descripcionCompletaEn: String,
    val imagenes: List<Int>,
    val municipioId: Int,
    val latitud: Double,
    val longitud: Double,
    val horario: String? = null,
    val horarioEn: String? = null,
    val costoEntrada: String? = null,
    val costoEntradaEn: String? = null,
    val patrimonio: Boolean = false,
    val googleMapsUrl: String? = null // URL directa de Google Maps
)

enum class TipoSitio {
    ZONA_ARQUEOLOGICA,
    CENTRO_HISTORICO,
    FORTALEZA,
    MUSEO,
    PLAYA,
    RESERVA_NATURAL,
    PUEBLO_MAGICO,
    HACIENDA,
    IGLESIA,
    GRUTA
}
