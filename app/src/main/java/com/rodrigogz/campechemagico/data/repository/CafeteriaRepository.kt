package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Cafeteria

/**
 * Repository de cafeterías y lugares de desayuno para el onboarding
 * Proporciona cafeterías por municipio para recomendaciones
 */
object CafeteriaRepository {

    private val cafeterias = listOf(
        // Cafeterías en Campeche
        Cafeteria(
            id = 1,
            nombre = "Café La Parroquia",
            descripcion = "Cafetería tradicional con café de altura y pan dulce local",
            descripcionEn = "Traditional café with high-altitude coffee and local sweet bread",
            imagenRes = R.drawable.cafe_la_parroquia,
            tipo = "Cafetería",
            tipoEn = "Coffee Shop",
            municipio = "campeche",
            priceRange = "low",
            telefono = "+52 981 816 2530",
            latitud = 19.8456,
            longitud = -90.5298,
            calificacion = 4.6f,
            googleMapsUrl = "https://maps.app.goo.gl/ejcbdgfrzzUHhA5V9"
        ),
        Cafeteria(
            id = 2,
            nombre = "Chocolate Gourmet",
            descripcion = "Especialidad en chocolate artesanal y repostería fina",
            descripcionEn = "Specialty in artisan chocolate and fine pastries",
            imagenRes = R.drawable.cafe_chocolate_gourmet,
            tipo = "Chocolatería",
            tipoEn = "Chocolate Shop",
            municipio = "campeche",
            priceRange = "medium",
            telefono = "+52 981 811 3650",
            latitud = 19.8472,
            longitud = -90.5286,
            calificacion = 4.7f,
            googleMapsUrl = "https://maps.app.goo.gl/sBfVf1eTq3uh4WRF7"
        ),
        Cafeteria(
            id = 3,
            nombre = "Panadería y Cafetería Colonial",
            descripcion = "Desayunos completos y pan recién horneado todos los días",
            descripcionEn = "Full breakfasts and freshly baked bread every day",
            imagenRes = R.drawable.panaderia_colonial,
            tipo = "Panadería",
            tipoEn = "Bakery",
            municipio = "campeche",
            priceRange = "low",
            telefono = "+52 981 816 4120",
            latitud = 19.8461,
            longitud = -90.5294,
            calificacion = 4.4f,
            googleMapsUrl = "https://maps.app.goo.gl/aDFRE1Z6wSLi5VD28"
        ),
        Cafeteria(
            id = 4,
            nombre = "Café del Mar",
            descripcion = "Cafetería moderna con vista al malecón y especialidades de café",
            descripcionEn = "Modern café with boardwalk view and coffee specialties",
            imagenRes = R.drawable.cafe_del_mar,
            tipo = "Cafetería",
            tipoEn = "Coffee Shop",
            municipio = "campeche",
            priceRange = "medium",
            telefono = "+52 981 127 0950",
            latitud = 19.8503,
            longitud = -90.5341,
            calificacion = 4.5f,
            googleMapsUrl = "https://maps.app.goo.gl/JwgyXVauNydSwHYk6"
        ),
        Cafeteria(
            id = 5,
            nombre = "Desayunos Doña Mary",
            descripcion = "Lugar tradicional con desayunos campechanos y antojitos matutinos",
            descripcionEn = "Traditional spot with Campeche breakfasts and morning snacks",
            imagenRes = R.drawable.desayunos_dona_mary,
            tipo = "Desayunos",
            tipoEn = "Breakfast",
            municipio = "campeche",
            priceRange = "low",
            telefono = "+52 981 816 3872",
            latitud = 19.8445,
            longitud = -90.5310,
            calificacion = 4.3f,
            googleMapsUrl = "https://maps.app.goo.gl/6a6kv2bzN17dtyeT8"
        ),

        // Cafeterías en Carmen
        Cafeteria(
            id = 6,
            nombre = "Café Olé",
            descripcion = "Cafetería moderna con ambiente acogedor y wifi gratis",
            descripcionEn = "Modern café with cozy atmosphere and free wifi",
            imagenRes = R.drawable.cafe_ole_carmen,
            tipo = "Cafetería",
            tipoEn = "Coffee Shop",
            municipio = "carmen",
            priceRange = "medium",
            telefono = "+52 938 382 1095",
            latitud = 18.6489,
            longitud = -91.8301,
            calificacion = 4.4f,
            googleMapsUrl = "https://maps.app.goo.gl/EvVLioCdR1pEB5JPA"
        ),
        Cafeteria(
            id = 7,
            nombre = "Panadería La Isla",
            descripcion = "Pan fresco y desayunos tradicionales desde 1985",
            descripcionEn = "Fresh bread and traditional breakfasts since 1985",
            imagenRes = R.drawable.panaderia_la_isla,
            tipo = "Panadería",
            tipoEn = "Bakery",
            municipio = "carmen",
            priceRange = "low",
            telefono = "+52 938 382 0763",
            latitud = 18.6472,
            longitud = -91.8289,
            calificacion = 4.2f,
            googleMapsUrl = "https://maps.app.goo.gl/TzJzwfBU9pnZvrWWA"
        ),
        Cafeteria(
            id = 8,
            nombre = "Coffee Time",
            descripcion = "Cadena local con variedad de bebidas de café y smoothies",
            descripcionEn = "Local chain with variety of coffee drinks and smoothies",
            imagenRes = R.drawable.cafe_coffee_time,
            tipo = "Cafetería",
            tipoEn = "Coffee Shop",
            municipio = "carmen",
            priceRange = "medium",
            telefono = "+52 938 381 5420",
            latitud = 18.6456,
            longitud = -91.8278,
            calificacion = 4.1f,
            googleMapsUrl = "https://maps.app.goo.gl/KG6RNDwrmLwXTnsSA"
        ),

        // Cafeterías en Champotón
        Cafeteria(
            id = 9,
            nombre = "Café del Puerto",
            descripcion = "Vista al río y desayunos regionales frescos",
            descripcionEn = "River view and fresh regional breakfasts",
            imagenRes = R.drawable.cafe_del_puerto,
            tipo = "Cafetería",
            tipoEn = "Coffee Shop",
            municipio = "champoton",
            priceRange = "low",
            telefono = "+52 982 828 0245",
            latitud = 19.3502,
            longitud = -90.7221,
            calificacion = 4.0f,
            googleMapsUrl = "https://maps.app.goo.gl/1YwPfDxyMGLZwUnKA"
        ),

        // Cafeterías en otros municipios
        Cafeteria(
            id = 10,
            nombre = "Café Maya",
            descripcion = "Café orgánico cultivado en la región",
            descripcionEn = "Organic coffee grown in the region",
            imagenRes = R.drawable.cafe_maya_hopelchen,
            tipo = "Cafetería",
            tipoEn = "Coffee Shop",
            municipio = "hopelchen",
            priceRange = "low",
            telefono = "+52 996 862 0156",
            latitud = 19.7481,
            longitud = -89.8458,
            calificacion = 4.3f,
            googleMapsUrl = "https://maps.app.goo.gl/vDXHFyLejz1yyJsS7"
        )
    )

    /**
     * Obtiene todas las cafeterías
     */
    fun getAllCafeterias(): List<Cafeteria> = cafeterias

    /**
     * Obtiene cafeterías filtradas por municipio
     * @param municipioId ID del municipio (ej: "campeche", "carmen", etc.)
     * @return Lista de cafeterías en ese municipio, máximo 5
     */
    fun getCafeteriasByMunicipio(municipioId: String): List<Cafeteria> {
        return cafeterias.filter { it.municipio.equals(municipioId, ignoreCase = true) }
            .take(5)
    }

    /**
     * Obtiene una cafetería por su ID
     */
    fun getCafeteriaById(id: Int): Cafeteria? {
        return cafeterias.find { it.id == id }
    }
}
