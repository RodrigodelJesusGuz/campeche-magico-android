package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.EstacionTrenMaya
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class TrenMayaRepository {
    private val estaciones = listOf(
        EstacionTrenMaya(
            id = 1,
            nombre = "Campeche",
            municipio = "Campeche",
            municipioEn = "Campeche",
            descripcion = "Estación principal ubicada en la capital del estado. Punto de partida para explorar el centro histórico, las murallas coloniales y el malecón.",
            descripcionEn = "Main station located in the state capital. Starting point to explore the historic center, colonial walls and waterfront.",
            atractivosCercanos = "Centro Histórico (Patrimonio UNESCO), Fuerte de San Miguel, Malecón, Catedral de Campeche",
            atractivosCercanosEn = "Historic Center (UNESCO Heritage), Fort of San Miguel, Waterfront, Campeche Cathedral",
            conexiones = "Conecta con Mérida, Edzná y rutas hacia Quintana Roo",
            conexionesEn = "Connects with Mérida, Edzná and routes to Quintana Roo",
            latitud = 19.8301,
            longitud = -90.5349,
            imagenRes = R.drawable.estacion_tren_campeche,
            googleMapsUrl = "https://maps.app.goo.gl/4peca7ki7NBwXCP19"
        ),
        EstacionTrenMaya(
            id = 2,
            nombre = "Tenabo",
            municipio = "Tenabo",
            municipioEn = "Tenabo",
            descripcion = "Estación en el pintoresco municipio de Tenabo, conocido por su tranquilidad y arquitectura colonial. Ideal para conocer la vida tradicional campechana.",
            descripcionEn = "Station in the picturesque municipality of Tenabo, known for its tranquility and colonial architecture. Ideal to experience traditional Campeche life.",
            atractivosCercanos = "Iglesia de San Joaquín, Plazas coloniales, Artesanías locales",
            atractivosCercanosEn = "Church of San Joaquín, Colonial squares, Local crafts",
            conexiones = null,
            conexionesEn = null,
            latitud = 20.0361,
            longitud = -90.2267,
            imagenRes = R.drawable.estacion_tren_tenabo,
            googleMapsUrl = "https://maps.app.goo.gl/aFHM93oX1yhQghMv6"
        ),
        EstacionTrenMaya(
            id = 3,
            nombre = "Hecelchakán",
            municipio = "Hecelchakán",
            municipioEn = "Hecelchakán",
            descripcion = "Estación que conecta con uno de los municipios productores de artesanías más importantes. Famoso por el tallado de jipi (sombrero panamá) y bordados.",
            descripcionEn = "Station connecting to one of the most important craft-producing municipalities. Famous for jipi carving (panama hat) and embroidery.",
            atractivosCercanos = "Museo Arqueológico del Camino Real, Talleres de artesanías, Iglesia de San Francisco",
            atractivosCercanosEn = "Archaeological Museum of Camino Real, Craft workshops, Church of San Francisco",
            conexiones = null,
            conexionesEn = null,
            latitud = 20.1667,
            longitud = -90.1333,
            imagenRes = R.drawable.estacion_tren_hecelchakan,
            googleMapsUrl = "https://maps.app.goo.gl/F41CYFE8TeQoSxrA6"
        ),
        EstacionTrenMaya(
            id = 4,
            nombre = "Calkiní",
            municipio = "Calkiní",
            municipioEn = "Calkiní",
            descripcion = "Estación en el corazón de Calkiní, municipio reconocido por su riqueza cultural y gastronómica. Tierra del dulce de papaya y festividades tradicionales.",
            descripcionEn = "Station in the heart of Calkiní, municipality recognized for its cultural and gastronomic richness. Land of candied papaya and traditional festivities.",
            atractivosCercanos = "Iglesia de San Luis Obispo, Haciendas henequeneras, Dulces regionales, Festividad de los Reyes Magos",
            atractivosCercanosEn = "Church of San Luis Obispo, Henequen haciendas, Regional sweets, Three Kings Day festival",
            conexiones = null,
            conexionesEn = null,
            latitud = 20.3667,
            longitud = -90.0500,
            imagenRes = R.drawable.estacion_tren_calkini,
            googleMapsUrl = "https://maps.app.goo.gl/BDvUE9CUZmABTqXd9"
        ),
        EstacionTrenMaya(
            id = 5,
            nombre = "Edzná",
            municipio = "Campeche",
            municipioEn = "Campeche",
            descripcion = "Ramal especial que conecta directamente con la zona arqueológica de Edzná, uno de los sitios mayas más importantes de Campeche.",
            descripcionEn = "Special branch that connects directly to the archaeological zone of Edzná, one of the most important Mayan sites in Campeche.",
            atractivosCercanos = "Zona Arqueológica de Edzná, Edificio de los Cinco Pisos, Gran Acrópolis, Templo del Sur",
            atractivosCercanosEn = "Edzná Archaeological Zone, Five-Story Building, Great Acropolis, South Temple",
            conexiones = "Ramal desde Campeche capital",
            conexionesEn = "Branch from Campeche capital",
            latitud = 19.5953,
            longitud = -90.2333,
            imagenRes = R.drawable.estacion_tren_edzna,
            googleMapsUrl = "https://maps.app.goo.gl/2Bzcz9f1F9W9VJne6"
        ),
        EstacionTrenMaya(
            id = 6,
            nombre = "Calakmul",
            municipio = "Calakmul",
            municipioEn = "Calakmul",
            descripcion = "Terminal ubicada cerca de la impresionante zona arqueológica de Calakmul, Patrimonio de la Humanidad. Rodeada de la Reserva de la Biosfera más grande de México.",
            descripcionEn = "Terminal located near the impressive archaeological zone of Calakmul, World Heritage Site. Surrounded by the largest Biosphere Reserve in Mexico.",
            atractivosCercanos = "Zona Arqueológica de Calakmul, Reserva de la Biosfera, Estructura II (pirámide más alta de Campeche), Flora y fauna endémica",
            atractivosCercanosEn = "Calakmul Archaeological Zone, Biosphere Reserve, Structure II (tallest pyramid in Campeche), Endemic flora and fauna",
            conexiones = "Terminal final de la ruta desde Campeche",
            conexionesEn = "Final terminal of the route from Campeche",
            latitud = 18.1053,
            longitud = -89.8136,
            imagenRes = R.drawable.estacion_tren_calakmul,
            googleMapsUrl = "https://maps.app.goo.gl/miWEsmkmvE6YvjK37"
        )
    )

    fun getEstaciones(): Flow<List<EstacionTrenMaya>> = flowOf(estaciones)

    fun getEstacionById(id: Int): EstacionTrenMaya? = estaciones.find { it.id == id }

    fun getTotalEstaciones(): Int = estaciones.size
}
