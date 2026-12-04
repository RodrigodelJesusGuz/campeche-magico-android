package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Hotel

/**
 * Repository de hoteles para el onboarding
 * Proporciona hoteles por municipio para recomendaciones
 */
object HotelRepository {

    private val hoteles = listOf(
        // Hoteles en Campeche
        Hotel(
            id = 1,
            nombre = "Hotel Plaza Campeche",
            descripcion = "Hotel boutique en el centro histórico con vistas a la plaza principal",
            descripcionEn = "Boutique hotel in the historic center with views of the main square",
            imagenRes = R.drawable.hotel_plaza_campeche,
            municipio = "campeche",
            priceRange = "medium",
            telefono = "+52 981 816 4000",
            latitud = 19.8467,
            longitud = -90.5289,
            calificacion = 4.5f,
            googleMapsUrl = "https://maps.app.goo.gl/8AccbcUYr8J3G1f46"
        ),
        Hotel(
            id = 2,
            nombre = "Hotel Socaire",
            descripcion = "Hotel moderno en la zona hotelera con alberca y restaurante",
            descripcionEn = "Modern hotel in the hotel zone with pool and restaurant",
            imagenRes = R.drawable.hotel_socaire,
            municipio = "campeche",
            priceRange = "high",
            telefono = "+52 981 127 1000",
            latitud = 19.8301,
            longitud = -90.5349,
            calificacion = 4.7f,
            googleMapsUrl = "https://maps.app.goo.gl/r43u3cvrBVYoTdfF7"
        ),
        Hotel(
            id = 3,
            nombre = "Hotel Francis Drake",
            descripcion = "Hotel histórico con arquitectura colonial y servicios modernos",
            descripcionEn = "Historic hotel with colonial architecture and modern services",
            imagenRes = R.drawable.hotel_francis_drake,
            municipio = "campeche",
            priceRange = "medium",
            telefono = "+52 981 811 5626",
            latitud = 19.8453,
            longitud = -90.5312,
            calificacion = 4.3f,
            googleMapsUrl = "https://maps.app.goo.gl/pxmB9g1GQjV4yQ697"
        ),
        Hotel(
            id = 4,
            nombre = "Hotel del Paseo",
            descripcion = "Hotel económico céntrico con habitaciones cómodas",
            descripcionEn = "Budget-friendly downtown hotel with comfortable rooms",
            imagenRes = R.drawable.hotel_del_paseo,
            municipio = "campeche",
            priceRange = "low",
            telefono = "+52 981 816 2828",
            latitud = 19.8489,
            longitud = -90.5276,
            calificacion = 4.0f,
            googleMapsUrl = "https://maps.app.goo.gl/aZuWZfG5CEHCrXX57"
        ),
        Hotel(
            id = 5,
            nombre = "Ocean View Hotel Campeche",
            descripcion = "Hotel frente al malecón con vistas al Golfo de México",
            descripcionEn = "Beachfront hotel with Gulf of Mexico views",
            imagenRes = R.drawable.hotel_ocean_view,
            municipio = "campeche",
            priceRange = "high",
            telefono = "+52 981 811 9191",
            latitud = 19.8512,
            longitud = -90.5354,
            calificacion = 4.6f,
            googleMapsUrl = "https://maps.app.goo.gl/1GkCWzLwF8WAQALG7"
        ),

        // Hoteles en Carmen (Ciudad del Carmen)
        Hotel(
            id = 6,
            nombre = "Eurohotel",
            descripcion = "Hotel ejecutivo con centro de negocios y restaurante internacional",
            descripcionEn = "Executive hotel with business center and international restaurant",
            imagenRes = R.drawable.hotel_eurohotel_carmen,
            municipio = "carmen",
            priceRange = "high",
            telefono = "+52 938 382 3030",
            latitud = 18.6448,
            longitud = -91.8272,
            calificacion = 4.5f,
            googleMapsUrl = "https://maps.app.goo.gl/SgVCz9FT15VSsk9BA"
        ),
        Hotel(
            id = 7,
            nombre = "Hotel del Carmen",
            descripcion = "Hotel céntrico cerca del malecón y zona comercial",
            descripcionEn = "Downtown hotel near the boardwalk and shopping area",
            imagenRes = R.drawable.hotel_del_carmen,
            municipio = "carmen",
            priceRange = "medium",
            telefono = "+52 938 382 2018",
            latitud = 18.6501,
            longitud = -91.8298,
            calificacion = 4.2f,
            googleMapsUrl = "https://maps.app.goo.gl/uJzWQokxXxnctbYy6"
        ),
        Hotel(
            id = 8,
            nombre = "Hotel Isla del Carmen",
            descripcion = "Hotel económico con ubicación privilegiada en el centro",
            descripcionEn = "Budget hotel with prime downtown location",
            imagenRes = R.drawable.hotel_isla_carmen,
            municipio = "carmen",
            priceRange = "low",
            telefono = "+52 938 382 0588",
            latitud = 18.6476,
            longitud = -91.8312,
            calificacion = 3.9f,
            googleMapsUrl = "https://maps.app.goo.gl/pCr2HxDLoBW6EoWP9"
        ),

        // Hoteles en Champotón
        Hotel(
            id = 9,
            nombre = "Hotel Snook Inn",
            descripcion = "Hotel boutique cerca del río y la playa",
            descripcionEn = "Boutique hotel near the river and beach",
            imagenRes = R.drawable.hotel_snook_inn,
            municipio = "champoton",
            priceRange = "medium",
            telefono = "+52 982 828 0018",
            latitud = 19.3493,
            longitud = -90.7229,
            calificacion = 4.1f,
            googleMapsUrl = "https://maps.app.goo.gl/Do5eqsc3762tgBiRA"
        ),

        // Hotel en Calakmul
        Hotel(
            id = 10,
            nombre = "Hotel Puerta Calakmul",
            descripcion = "Hotel ecológico cerca de la zona arqueológica",
            descripcionEn = "Eco-hotel near the archaeological zone",
            imagenRes = R.drawable.hotel_puerta_calakmul,
            municipio = "calakmul",
            priceRange = "medium",
            telefono = "+52 983 871 6000",
            latitud = 18.1053,
            longitud = -89.8126,
            calificacion = 4.4f,
            googleMapsUrl = "https://maps.app.goo.gl/CBg1Y4zTFKLiQoJr5"
        )
    )

    /**
     * Obtiene todos los hoteles
     */
    fun getAllHoteles(): List<Hotel> = hoteles

    /**
     * Obtiene hoteles filtrados por municipio
     * @param municipioId ID del municipio (ej: "campeche", "carmen", etc.)
     * @return Lista de hoteles en ese municipio, máximo 5
     */
    fun getHotelesByMunicipio(municipioId: String): List<Hotel> {
        return hoteles.filter { it.municipio.equals(municipioId, ignoreCase = true) }
            .take(5)
    }

    /**
     * Obtiene un hotel por su ID
     */
    fun getHotelById(id: Int): Hotel? {
        return hoteles.find { it.id == id }
    }
}
