package com.rodrigogz.campechemagico.data.model

/**
 * Modelo de datos para cafeterías y lugares de desayuno
 * @param id Identificador único de la cafetería
 * @param nombre Nombre de la cafetería
 * @param descripcion Descripción breve en español
 * @param descripcionEn Descripción breve en inglés
 * @param imagenRes Recurso drawable local de la imagen
 * @param tipo Tipo de lugar en español: "Cafetería", "Panadería", "Desayunos", etc.
 * @param tipoEn Tipo de lugar en inglés
 * @param municipio Nombre del municipio donde se encuentra
 * @param priceRange Rango de precio: "low", "medium", "high"
 * @param telefono Número de teléfono
 * @param latitud Coordenada de latitud
 * @param longitud Coordenada de longitud
 * @param calificacion Calificación (0-5)
 * @param googleMapsUrl URL directa de Google Maps
 */
data class Cafeteria(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val descripcionEn: String,
    val imagenRes: Int,
    val tipo: String,
    val tipoEn: String,
    val municipio: String,
    val priceRange: String, // "low", "medium", "high"
    val telefono: String? = null,
    val latitud: Double? = null,
    val longitud: Double? = null,
    val calificacion: Float = 4.0f,
    val googleMapsUrl: String? = null
)
