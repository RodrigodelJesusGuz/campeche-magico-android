package com.rodrigogz.campechemagico.data.model

/**
 * Modelo de datos para hoteles
 * @param id Identificador único del hotel
 * @param nombre Nombre del hotel
 * @param descripcion Descripción breve en español
 * @param descripcionEn Descripción breve en inglés
 * @param imagenRes Recurso drawable local de la imagen del hotel
 * @param municipio Nombre del municipio donde se encuentra
 * @param priceRange Rango de precio: "low", "medium", "high"
 * @param telefono Número de teléfono para reservaciones
 * @param latitud Coordenada de latitud
 * @param longitud Coordenada de longitud
 * @param calificacion Calificación del hotel (0-5)
 * @param googleMapsUrl URL directa de Google Maps
 */
data class Hotel(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val descripcionEn: String,
    val imagenRes: Int,
    val municipio: String,
    val priceRange: String, // "low", "medium", "high"
    val telefono: String? = null,
    val latitud: Double? = null,
    val longitud: Double? = null,
    val calificacion: Float = 4.0f,
    val googleMapsUrl: String? = null
)
