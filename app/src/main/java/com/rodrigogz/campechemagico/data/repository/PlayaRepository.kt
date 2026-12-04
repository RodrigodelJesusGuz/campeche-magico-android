package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Playa

class PlayaRepository {

    private val playas = listOf(
        Playa(
            id = 1,
            nombre = "Playa Bonita",
            nombreEn = "Playa Bonita",
            descripcion = "Playa tranquila con arena dorada y aguas cristalinas del Golfo de México. Ideal para familias y relajación. Cuenta con palapas, servicios y restaurantes de mariscos. Atardeceres espectaculares.",
            descripcionEn = "Quiet beach with golden sand and crystal clear waters of the Gulf of Mexico. Ideal for families and relaxation. It has palapas, services and seafood restaurants. Spectacular sunsets.",
            actividades = listOf("Natación", "Pesca deportiva", "Caminatas", "Fotografía", "Voleibol playero"),
            actividadesEn = listOf("Swimming", "Sport fishing", "Walks", "Photography", "Beach volleyball"),
            imagenes = listOf(
                R.drawable.playa_bonita_01,
                R.drawable.playa_bonita_02
            ),
            municipioId = 1,
            latitud = 19.7833,
            longitud = -90.5667,
            servicios = listOf("Palapas", "Baños", "Estacionamiento", "Restaurantes", "Duchas"),
            serviciosEn = listOf("Palapas", "Bathrooms", "Parking", "Restaurants", "Showers"),
            googleMapsUrl = "https://maps.app.goo.gl/WRamve3xLYZrdNj66"
        ),
        Playa(
            id = 2,
            nombre = "Sabancuy",
            nombreEn = "Sabancuy",
            descripcion = "Pueblo pesquero con hermosa playa y ambiente auténtico. Famoso por sus mariscos frescos y la hospitalidad de su gente. Oleaje tranquilo perfecto para nadar. Gran tradición pesquera.",
            descripcionEn = "Fishing village with beautiful beach and authentic atmosphere. Famous for its fresh seafood and the hospitality of its people. Calm waves perfect for swimming. Great fishing tradition.",
            actividades = listOf("Natación", "Pesca", "Kayak", "Degustación de mariscos", "Observación de aves"),
            actividadesEn = listOf("Swimming", "Fishing", "Kayak", "Seafood tasting", "Bird watching"),
            imagenes = listOf(
                R.drawable.playa_sabancuy_01,
                R.drawable.playa_sabancuy_02
            ),
            municipioId = 2,
            latitud = 18.9667,
            longitud = -91.1833,
            servicios = listOf("Restaurantes locales", "Lanchas de pesca", "Tiendas", "Gasolinera"),
            serviciosEn = listOf("Local restaurants", "Fishing boats", "Stores", "Gas station"),
            googleMapsUrl = "https://maps.app.goo.gl/xdieCkSFuzmeeuES6"
        ),
        Playa(
            id = 3,
            nombre = "Champotón",
            nombreEn = "Champoton",
            descripcion = "Playa histórica donde ocurrió la primera batalla entre españoles y mayas en 1517. El malecón ofrece vistas panorámicas. Río Champotón desemboca aquí creando un paisaje único. Excelentes mariscos.",
            descripcionEn = "Historic beach where the first battle between Spaniards and Mayans occurred in 1517. The boardwalk offers panoramic views. Champoton River flows here creating a unique landscape. Excellent seafood.",
            actividades = listOf("Natación", "Paseos en lancha por el río", "Historia", "Fotografía", "Ciclismo"),
            actividadesEn = listOf("Swimming", "River boat rides", "History", "Photography", "Cycling"),
            imagenes = listOf(
                R.drawable.playa_champoton_01,
                R.drawable.playa_champoton_02
            ),
            municipioId = 5,
            latitud = 19.3500,
            longitud = -90.7167,
            servicios = listOf("Malecón", "Restaurantes", "Hoteles", "Palapas", "Estacionamiento"),
            serviciosEn = listOf("Boardwalk", "Restaurants", "Hotels", "Palapas", "Parking"),
            googleMapsUrl = "https://maps.app.goo.gl/yiP1bzm3fMb3AXp69"
        ),
        Playa(
            id = 4,
            nombre = "Seybaplaya",
            nombreEn = "Seybaplaya",
            descripcion = "Pintoresco pueblo costero con playa familiar. Su malecón es perfecto para paseos al atardecer. Aguas tranquilas ideales para niños. Tradición pesquera y gastronomía excepcional de mariscos.",
            descripcionEn = "Picturesque coastal town with family beach. Its boardwalk is perfect for sunset walks. Calm waters ideal for children. Fishing tradition and exceptional seafood cuisine.",
            actividades = listOf("Natación", "Pesca deportiva", "Caminatas por el malecón", "Compra de pescado fresco", "Relajación"),
            actividadesEn = listOf("Swimming", "Sport fishing", "Boardwalk walks", "Fresh fish shopping", "Relaxation"),
            imagenes = listOf(
                R.drawable.playa_seybaplaya_01,
                R.drawable.playa_seybaplaya_02
            ),
            municipioId = 13,
            latitud = 19.6500,
            longitud = -90.7167,
            servicios = listOf("Malecón", "Restaurantes", "Palapas", "Mercado de pescado", "Hoteles pequeños"),
            serviciosEn = listOf("Boardwalk", "Restaurants", "Palapas", "Fish market", "Small hotels"),
            googleMapsUrl = "https://maps.app.goo.gl/q6DRLoprszxrz87e6"
        ),
        Playa(
            id = 5,
            nombre = "Isla Aguada",
            nombreEn = "Isla Aguada",
            descripcion = "Ubicada entre el Golfo y la Laguna de Términos. Playa virgen y auténtica experiencia de pueblo pesquero. Pesca deportiva de clase mundial. Avistamiento de delfines. Arena blanca y aguas turquesa.",
            descripcionEn = "Located between the Gulf and Laguna de Términos. Virgin beach and authentic fishing village experience. World-class sport fishing. Dolphin watching. White sand and turquoise waters.",
            actividades = listOf("Pesca deportiva", "Avistamiento de delfines", "Kayak", "Fotografía de naturaleza", "Natación"),
            actividadesEn = listOf("Sport fishing", "Dolphin watching", "Kayak", "Nature photography", "Swimming"),
            imagenes = listOf(
                R.drawable.playa_isla_aguada_01,
                R.drawable.playa_isla_aguada_02,
                R.drawable.playa_isla_aguada_03
            ),
            municipioId = 2,
            latitud = 18.7667,
            longitud = -91.5333,
            servicios = listOf("Restaurantes de mariscos", "Tours de pesca", "Lanchas", "Hospedaje básico", "Faro"),
            serviciosEn = listOf("Seafood restaurants", "Fishing tours", "Boats", "Basic lodging", "Lighthouse"),
            googleMapsUrl = "https://maps.app.goo.gl/U5Kf2Fogayw9A4rK6"
        ),
        Playa(
            id = 6,
            nombre = "Playa Xicalango",
            nombreEn = "Xicalango Beach",
            descripcion = "Playa prácticamente virgen con dunas y vegetación costera. Excelente para largas caminatas solitarias. Importante sitio arqueológico maya cercano. Ideal para desconectar del mundo moderno.",
            descripcionEn = "Practically virgin beach with dunes and coastal vegetation. Excellent for long solitary walks. Important nearby Mayan archaeological site. Ideal for disconnecting from the modern world.",
            actividades = listOf("Caminatas", "Observación de aves", "Fotografía", "Arqueología", "Meditación"),
            actividadesEn = listOf("Walks", "Bird watching", "Photography", "Archaeology", "Meditation"),
            imagenes = listOf(
                R.drawable.playa_xicalango_01,
                R.drawable.playa_xicalango_02
            ),
            municipioId = 2,
            latitud = 18.6000,
            longitud = -91.8000,
            servicios = listOf("Básicos", "Sin comercio desarrollado", "Naturaleza pura"),
            serviciosEn = listOf("Basic", "No developed commerce", "Pure nature"),
            googleMapsUrl = "https://maps.app.goo.gl/FACZPsjsCDZqyGgd7"
        ),
        Playa(
            id = 7,
            nombre = "Punta Xen",
            nombreEn = "Punta Xen",
            descripcion = "Hermosa playa cerca de Champotón con aguas cristalinas y arena fina. Popular entre locales los fines de semana. Oleaje suave y área poco profunda perfecta para familias con niños.",
            descripcionEn = "Beautiful beach near Champotón with crystal clear waters and fine sand. Popular with locals on weekends. Gentle waves and shallow area perfect for families with children.",
            actividades = listOf("Natación", "Picnic familiar", "Voleibol", "Snorkel básico", "Juegos de playa"),
            actividadesEn = listOf("Swimming", "Family picnic", "Volleyball", "Basic snorkel", "Beach games"),
            imagenes = listOf(
                R.drawable.playa_punta_xen_01
            ),
            municipioId = 5,
            latitud = 19.3333,
            longitud = -90.7500,
            servicios = listOf("Palapas", "Baños", "Área de camping", "Vendedores ambulantes"),
            serviciosEn = listOf("Palapas", "Bathrooms", "Camping area", "Street vendors"),
            googleMapsUrl = "https://maps.app.goo.gl/v3N9LB2WwtMo48aE9"
        ),
        Playa(
            id = 8,
            nombre = "Playa Norte - Ciudad del Carmen",
            nombreEn = "North Beach - Ciudad del Carmen",
            descripcion = "Playa urbana con todos los servicios. Malecón moderno con ciclopista, áreas deportivas y espacios familiares. Ambiente vibrante los fines de semana. Hermosos atardeceres sobre el Golfo.",
            descripcionEn = "Urban beach with all services. Modern boardwalk with bike path, sports areas and family spaces. Vibrant atmosphere on weekends. Beautiful sunsets over the Gulf.",
            actividades = listOf("Natación", "Ciclismo", "Deportes playeros", "Vida nocturna", "Gastronomía"),
            actividadesEn = listOf("Swimming", "Cycling", "Beach sports", "Nightlife", "Gastronomy"),
            imagenes = listOf(
                R.drawable.playa_norte_carmen_01,
                R.drawable.playa_norte_carmen_02
            ),
            municipioId = 2,
            latitud = 18.6667,
            longitud = -91.8167,
            servicios = listOf("Malecón completo", "Hoteles", "Restaurantes", "Bares", "Centros comerciales", "Hospital cercano"),
            serviciosEn = listOf("Full boardwalk", "Hotels", "Restaurants", "Bars", "Shopping centers", "Nearby hospital"),
            googleMapsUrl = "https://maps.app.goo.gl/14ZgyZ1ptektYEd5A"
        ),
        Playa(
            id = 9,
            nombre = "Laguna de Términos",
            nombreEn = "Laguna de Terminos",
            descripcion = "Sistema lagunar más grande de México. Aguas tranquilas perfectas para kayak y observación de naturaleza. Manglares, delfines, manatíes y más de 300 especies de aves. Ecoturismo de clase mundial.",
            descripcionEn = "Largest lagoon system in Mexico. Calm waters perfect for kayaking and nature watching. Mangroves, dolphins, manatees and over 300 bird species. World-class ecotourism.",
            actividades = listOf("Kayak", "Avistamiento de manatíes", "Observación de aves", "Pesca", "Fotografía de naturaleza", "Tours ecológicos"),
            actividadesEn = listOf("Kayak", "Manatee watching", "Bird watching", "Fishing", "Nature photography", "Ecological tours"),
            imagenes = listOf(
                R.drawable.playa_laguna_terminos_01,
                R.drawable.playa_laguna_terminos_02
            ),
            municipioId = 2,
            latitud = 18.6000,
            longitud = -91.6667,
            servicios = listOf("Tours guiados", "Renta de kayaks", "Centro de visitantes", "Guías especializados"),
            serviciosEn = listOf("Guided tours", "Kayak rental", "Visitor center", "Specialized guides"),
            googleMapsUrl = "https://maps.app.goo.gl/YuPgs4DT4Vvy8hin8"
        ),
        Playa(
            id = 10,
            nombre = "Reserva de Los Petenes (Costa)",
            nombreEn = "Los Petenes Reserve (Coast)",
            descripcion = "Ecosistema único donde manglares y cenotes de agua dulce se encuentran con el mar. Patrimonio UNESCO. Flamencos rosados, cocodrilos y biodiversidad excepcional. Experiencia de ecoturismo inolvidable.",
            descripcionEn = "Unique ecosystem where mangroves and freshwater cenotes meet the sea. UNESCO Heritage. Pink flamingos, crocodiles and exceptional biodiversity. Unforgettable ecotourism experience.",
            actividades = listOf("Kayak en manglares", "Avistamiento de flamencos", "Nadar en cenotes", "Fotografía de vida silvestre", "Tours ecológicos especializados"),
            actividadesEn = listOf("Mangrove kayaking", "Flamingo watching", "Swimming in cenotes", "Wildlife photography", "Specialized ecological tours"),
            imagenes = listOf(
                R.drawable.playa_petenes_costa_01,
                R.drawable.playa_petenes_costa_02,
                R.drawable.playa_petenes_costa_03
            ),
            municipioId = 1,
            latitud = 20.4167,
            longitud = -90.4167,
            servicios = listOf("Tours certificados", "Guías biólogos", "Equipo de kayak", "Centro interpretativo", "Permisos incluidos"),
            serviciosEn = listOf("Certified tours", "Biologist guides", "Kayak equipment", "Interpretive center", "Permits included"),
            googleMapsUrl = "https://maps.app.goo.gl/ykYiYTMiAehsC5K19"
        )
    )

    fun getAllPlayas(): List<Playa> = playas

    fun getPlayaById(id: Int): Playa? = playas.find { it.id == id }

    fun getPlayasByMunicipio(municipioId: Int): List<Playa> =
        playas.filter { it.municipioId == municipioId }
}
