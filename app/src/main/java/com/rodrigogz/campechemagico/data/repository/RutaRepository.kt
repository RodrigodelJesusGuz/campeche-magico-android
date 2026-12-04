package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Dificultad
import com.rodrigogz.campechemagico.data.model.RutaTematica
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class RutaRepository {
    fun getRutas(): Flow<List<RutaTematica>> = flowOf(rutas)

    fun getRutaById(id: Int): RutaTematica? = rutas.find { it.id == id }

    private val rutas = listOf(
        RutaTematica(
            id = 1,
            nombre = "Ruta Arqueológica Maya",
            nombreEn = "Mayan Archaeological Route",
            descripcion = "Recorre las principales zonas arqueológicas de Campeche, incluyendo Calakmul (Patrimonio UNESCO), Edzná, Becán y Chicanná. Explora templos, palacios y estructuras que revelan la grandeza de la civilización maya.",
            descripcionEn = "Visit the main archaeological sites of Campeche, including Calakmul (UNESCO Heritage), Edzná, Becán and Chicanná. Explore temples, palaces and structures that reveal the greatness of the Mayan civilization.",
            duracion = "3-4 días",
            dificultad = Dificultad.MODERADA,
            sitiosIncluidos = listOf(2, 3, 5), // Calakmul, Edzná, Reserva Calakmul
            imagenes = listOf(
                R.drawable.ruta_arqueologica_01,
                R.drawable.ruta_arqueologica_02
            ),
            recomendaciones = "Llevar protector solar, sombrero, agua abundante y calzado cómodo. Contratar guía certificado para mejor experiencia. Iniciar temprano por el calor.",
            recomendacionesEn = "Bring sunscreen, hat, plenty of water and comfortable shoes. Hire certified guide for better experience. Start early due to heat.",
            distanciaKm = 350.0,
            mejorEpoca = "Noviembre - Marzo (temporada seca)"
        ),
        RutaTematica(
            id = 2,
            nombre = "Ruta del Centro Histórico",
            nombreEn = "Historic Center Route",
            descripcion = "Camina por el centro histórico de San Francisco de Campeche (Patrimonio UNESCO). Visita las murallas, baluartes, catedrales, museos y casas coloniales. Descubre la arquitectura barroca y neoclásica perfectamente conservada.",
            descripcionEn = "Walk through the historic center of San Francisco de Campeche (UNESCO Heritage). Visit walls, bastions, cathedrals, museums and colonial houses. Discover perfectly preserved baroque and neoclassical architecture.",
            duracion = "1 día",
            dificultad = Dificultad.FACIL,
            sitiosIncluidos = listOf(1, 4, 6), // Centro Histórico, Fuerte San Miguel, Fuerte San José
            imagenes = listOf(
                R.drawable.ruta_centro_historico_01,
                R.drawable.ruta_centro_historico_02
            ),
            recomendaciones = "Recorrido ideal a pie. Visitar en la tarde-noche para ver el espectáculo de luz y sonido. Probar los antojitos campechanos en el malecón.",
            recomendacionesEn = "Ideal walking tour. Visit in the evening to see the light and sound show. Try Campeche snacks on the boardwalk.",
            distanciaKm = 5.0,
            mejorEpoca = "Todo el año"
        ),
        RutaTematica(
            id = 3,
            nombre = "Ruta de Playas y Mar",
            nombreEn = "Beaches and Sea Route",
            descripcion = "Recorre las mejores playas del Golfo de México. Desde Playa Bonita hasta la Isla del Carmen, pasando por playas vírgenes y pequeños pueblos pescadores. Ideal para sol, mar, snorkel y mariscos frescos.",
            descripcionEn = "Tour the best beaches of the Gulf of Mexico. From Playa Bonita to Isla del Carmen, passing through virgin beaches and small fishing villages. Ideal for sun, sea, snorkeling and fresh seafood.",
            duracion = "2-3 días",
            dificultad = Dificultad.FACIL,
            sitiosIncluidos = listOf(10, 11, 12), // Playas (IDs de PlayaRepository)
            imagenes = listOf(
                R.drawable.ruta_playas_mar_01,
                R.drawable.ruta_playas_mar_02
            ),
            recomendaciones = "Visitar los restaurantes de mariscos locales. Llevar equipo de snorkel. Respetar las áreas de anidación de tortugas (mayo-octubre).",
            recomendacionesEn = "Visit local seafood restaurants. Bring snorkeling equipment. Respect turtle nesting areas (May-October).",
            distanciaKm = 180.0,
            mejorEpoca = "Abril - Septiembre"
        ),
        RutaTematica(
            id = 4,
            nombre = "Ruta de la Selva y Naturaleza",
            nombreEn = "Jungle and Nature Route",
            descripcion = "Explora la biodiversidad de Campeche. Visita la Reserva de la Biosfera de Calakmul y Los Petenes (ambos UNESCO). Observa jaguares, monos aulladores, aves exóticas y la flora de la selva maya.",
            descripcionEn = "Explore Campeche's biodiversity. Visit the Calakmul and Los Petenes Biosphere Reserves (both UNESCO). Observe jaguars, howler monkeys, exotic birds and Maya jungle flora.",
            duracion = "3-5 días",
            dificultad = Dificultad.DIFICIL,
            sitiosIncluidos = listOf(5, 7), // Reserva Calakmul, Reserva Los Petenes
            imagenes = listOf(
                R.drawable.ruta_selva_naturaleza_01,
                R.drawable.ruta_selva_naturaleza_02
            ),
            recomendaciones = "Contratar guía especializado. Llevar repelente de insectos, ropa de manga larga y binoculares. Hospedarse en ecolodges certificados.",
            recomendacionesEn = "Hire specialized guide. Bring insect repellent, long-sleeved clothing and binoculars. Stay in certified ecolodges.",
            distanciaKm = 400.0,
            mejorEpoca = "Diciembre - Abril"
        ),
        RutaTematica(
            id = 5,
            nombre = "Ruta de Pueblos Mágicos",
            nombreEn = "Magic Towns Route",
            descripcion = "Descubre los encantadores pueblos de Campeche. Visita Palizada (Pueblo Mágico), sus casas coloniales sobre el río, tradiciones afrocaribeñas y gastronomía única. Incluye también pueblos tradicionales mayas.",
            descripcionEn = "Discover the charming towns of Campeche. Visit Palizada (Magic Town), its colonial houses on the river, Afro-Caribbean traditions and unique gastronomy. Also includes traditional Mayan villages.",
            duracion = "2 días",
            dificultad = Dificultad.FACIL,
            sitiosIncluidos = listOf(8), // Palizada
            imagenes = listOf(
                R.drawable.ruta_pueblos_magicos_01,
                R.drawable.ruta_pueblos_magicos_02
            ),
            recomendaciones = "Paseo en lancha por el río Palizada al atardecer. Probar el pejelagarto en diferentes preparaciones. Visitar durante las fiestas patronales (febrero).",
            recomendacionesEn = "Boat ride on the Palizada River at sunset. Try pejelagarto in different preparations. Visit during patron saint festivals (February).",
            distanciaKm = 120.0,
            mejorEpoca = "Octubre - Marzo"
        ),
        RutaTematica(
            id = 6,
            nombre = "Ruta Gastronómica",
            nombreEn = "Gastronomic Route",
            descripcion = "Saborea la cocina campechana, fusión de tradiciones mayas, españolas y afrocaribeñas. Prueba pan de cazón, camarones al coco, dulces regionales y el famoso chocolomo. Visita mercados, restaurantes tradicionales y haciendas.",
            descripcionEn = "Savor Campeche cuisine, a fusion of Mayan, Spanish and Afro-Caribbean traditions. Try pan de cazón, coconut shrimp, regional sweets and the famous chocolomo. Visit markets, traditional restaurants and haciendas.",
            duracion = "1-2 días",
            dificultad = Dificultad.FACIL,
            sitiosIncluidos = listOf(1), // Centro Histórico (mercados y restaurantes)
            imagenes = listOf(
                R.drawable.ruta_gastronomica_01,
                R.drawable.ruta_gastronomica_02
            ),
            recomendaciones = "Visitar el Mercado Principal en la mañana. Reservar en restaurante La Pigua o Marganzo. No perderse los dulces típicos de la Calle 59.",
            recomendacionesEn = "Visit the Main Market in the morning. Book at La Pigua or Marganzo restaurant. Don't miss the typical sweets on Calle 59.",
            distanciaKm = 10.0,
            mejorEpoca = "Todo el año"
        )
    )
}
