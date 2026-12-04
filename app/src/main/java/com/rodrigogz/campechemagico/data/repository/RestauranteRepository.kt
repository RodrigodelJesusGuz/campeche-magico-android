package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Restaurante

class RestauranteRepository {

    private val restaurantes = listOf(
        Restaurante(
            id = 1,
            nombre = "La Pigua",
            descripcion = "Restaurante icónico especializado en mariscos frescos y pescado a la talla. Ambiente elegante con tradición de más de 40 años.",
            descripcionEn = "Iconic restaurant specializing in fresh seafood and grilled fish. Elegant atmosphere with over 40 years of tradition.",
            imagenRes = R.drawable.restaurante_la_pigua,
            tipo = "Mariscos",
            tipoEn = "Seafood",
            municipioId = 1,
            calificacion = 4.7f
        ),
        Restaurante(
            id = 2,
            nombre = "Marganzo",
            descripcion = "Cocina tradicional campechana con toque contemporáneo. Famoso por sus camarones al coco y pan de cazón. Vista al malecón.",
            descripcionEn = "Traditional Campeche cuisine with contemporary touch. Famous for coconut shrimp and dogfish bread. Boardwalk view.",
            imagenRes = R.drawable.restaurante_marganzo,
            tipo = "Regional",
            tipoEn = "Regional",
            municipioId = 1,
            calificacion = 4.6f
        ),
        Restaurante(
            id = 3,
            nombre = "Casa Vieja del Río",
            descripcion = "Restaurante-bar con terraza frente al río. Especialidad en pescado empapelado y bebidas tropicales. Música en vivo los fines de semana.",
            descripcionEn = "Restaurant-bar with terrace overlooking the river. Specialty in steamed fish and tropical drinks. Live music on weekends.",
            imagenRes = R.drawable.restaurante_casa_vieja_rio,
            tipo = "Mariscos",
            tipoEn = "Seafood",
            municipioId = 9,
            calificacion = 4.5f
        ),
        Restaurante(
            id = 4,
            nombre = "El Bastión de Campeche",
            descripcion = "Ubicado en una casona colonial del siglo XVIII. Menú de alta cocina con ingredientes locales. Platillos estrella: pulpo en su tinta y camarones al achiote.",
            descripcionEn = "Located in an 18th century colonial mansion. Gourmet menu with local ingredients. Signature dishes: octopus in its ink and achiote shrimp.",
            imagenRes = R.drawable.restaurante_bastion_campeche,
            tipo = "Gourmet",
            tipoEn = "Gourmet",
            municipioId = 1,
            calificacion = 4.8f
        ),
        Restaurante(
            id = 5,
            nombre = "Cenaduria Los Portales",
            descripcion = "Cocina tradicional económica y deliciosa. Famoso por sus panuchos, salbutes y tacos de cochinita pibil. Ambiente familiar.",
            descripcionEn = "Traditional, economical and delicious cuisine. Famous for its panuchos, salbutes and cochinita pibil tacos. Family atmosphere.",
            imagenRes = R.drawable.restaurante_cenaduria_portales,
            tipo = "Antojitos",
            tipoEn = "Street Food",
            municipioId = 1,
            calificacion = 4.4f
        ),
        Restaurante(
            id = 6,
            nombre = "El Coral",
            descripcion = "Mariscos y pescados frescos del Golfo. Especialidad en cocteles de camarón y aguachile. Precios accesibles y porciones generosas.",
            descripcionEn = "Fresh seafood and fish from the Gulf. Specialty in shrimp cocktails and aguachile. Affordable prices and generous portions.",
            imagenRes = R.drawable.restaurante_el_coral,
            tipo = "Mariscos",
            tipoEn = "Seafood",
            municipioId = 2,
            calificacion = 4.5f
        ),
        Restaurante(
            id = 7,
            nombre = "Luz de Luna",
            descripcion = "Restaurante con vista panorámica al mar. Fusión de cocina mexicana e internacional. Ideal para cenas románticas con atardecer.",
            descripcionEn = "Restaurant with panoramic sea view. Fusion of Mexican and international cuisine. Ideal for romantic dinners with sunset.",
            imagenRes = R.drawable.restaurante_luz_luna,
            tipo = "Internacional",
            tipoEn = "International",
            municipioId = 2,
            calificacion = 4.6f
        ),
        Restaurante(
            id = 8,
            nombre = "La Choza de Champotón",
            descripcion = "Palapa frente al mar con mariscos recién capturados. Especialidad en pescado frito entero y ceviche campechano. Ambiente relajado playero.",
            descripcionEn = "Beach palapa with freshly caught seafood. Specialty in whole fried fish and Campeche ceviche. Relaxed beach atmosphere.",
            imagenRes = R.drawable.restaurante_choza_champoton,
            tipo = "Mariscos",
            tipoEn = "Seafood",
            municipioId = 5,
            calificacion = 4.3f
        ),
        Restaurante(
            id = 9,
            nombre = "Don Luis",
            descripcion = "Cocina regional campechana auténtica. Platillos tradicionales como pámpano en escabeche y calamares rellenos. Recetas de generaciones.",
            descripcionEn = "Authentic regional Campeche cuisine. Traditional dishes such as pompano in escabeche and stuffed squid. Generational recipes.",
            imagenRes = R.drawable.restaurante_don_luis,
            tipo = "Regional",
            tipoEn = "Regional",
            municipioId = 1,
            calificacion = 4.7f
        ),
        Restaurante(
            id = 10,
            nombre = "Mariscos El Capitán",
            descripcion = "Restaurante familiar con más de 25 años de tradición. Especialidad en jaiba rellena y filete de robalo. Ambiente casual y acogedor.",
            descripcionEn = "Family restaurant with over 25 years of tradition. Specialty in stuffed crab and sea bass fillet. Casual and cozy atmosphere.",
            imagenRes = R.drawable.restaurante_mariscos_capitan,
            tipo = "Mariscos",
            tipoEn = "Seafood",
            municipioId = 13,
            calificacion = 4.5f
        )
    )

    fun getAllRestaurantes(): List<Restaurante> = restaurantes

    fun getRestaurantesByMunicipio(municipioId: Int): List<Restaurante> =
        restaurantes.filter { it.municipioId == municipioId }

    /**
     * Obtiene restaurantes por ID de municipio en formato String (para onboarding)
     * Mapea los IDs de string a los IDs numéricos del sistema
     */
    fun getRestaurantesByMunicipio(municipioId: String): List<Restaurante> {
        val numericId = when (municipioId.lowercase()) {
            "campeche" -> 1
            "carmen" -> 2
            "calakmul" -> 3
            "candelaria" -> 4
            "champoton" -> 5
            "escarcega" -> 6
            "hecelchakan" -> 7
            "hopelchen" -> 8
            "palizada" -> 9
            "tenabo" -> 10
            "calkini" -> 11
            "dzitbalche" -> 12
            "seybaplaya" -> 13
            else -> -1
        }
        return if (numericId > 0) {
            restaurantes.filter { it.municipioId == numericId }
        } else {
            emptyList()
        }
    }

    fun getFeaturedRestaurantes(limit: Int = 8): List<Restaurante> =
        restaurantes.sortedByDescending { it.calificacion }.take(limit)
}
