package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Municipio

class MunicipioRepository {

    private val municipios = listOf(
        Municipio(
            id = 1,
            nombre = "San Francisco de Campeche",
            nombreEn = "San Francisco de Campeche",
            descripcion = "Capital del estado, ciudad amurallada y Patrimonio de la Humanidad. Sus coloridas...",
            descripcionEn = "State capital, walled city and World Heritage Site. Its colorful...",
            imagenRes = R.drawable.municipio_campeche,
            latitud = 19.8301,
            longitud = -90.5349,
            googleMapsUrl = "https://maps.app.goo.gl/RWLSt2eGAw6UnXwi8"
        ),
        Municipio(
            id = 2,
            nombre = "Ciudad del Carmen",
            nombreEn = "Ciudad del Carmen",
            descripcion = "Importante puerto petrolero ubicado en la Isla del Carmen. Conocida por su actividad comercial, sus playas y su deliciosa gastronomía de mariscos. Centro económico de la región con una vibrante vida nocturna y excelentes restaurantes.",
            descripcionEn = "Important oil port located on Isla del Carmen. Known for its commercial activity, beaches and delicious seafood cuisine. Economic center of the region with vibrant nightlife and excellent restaurants.",
            imagenRes = R.drawable.municipio_carmen,
            latitud = 18.6465,
            longitud = -91.8320,
            googleMapsUrl = "https://maps.app.goo.gl/RY7SPBQJ6K5Duna99"
        ),
        Municipio(
            id = 3,
            nombre = "Calakmul",
            nombreEn = "Calakmul",
            descripcion = "Hogar de la espectacular zona arqueológica maya de Calakmul, Patrimonio de la Humanidad. La segunda pirámide maya más alta de México se encuentra aquí. Rodeado por la selva tropical y una impresionante biodiversidad, es un paraíso para ecoturistas.",
            descripcionEn = "Home to the spectacular Mayan archaeological site of Calakmul, a World Heritage Site. The second tallest Mayan pyramid in Mexico is located here. Surrounded by tropical rainforest and impressive biodiversity, it is a paradise for ecotourists.",
            imagenRes = R.drawable.municipio_calakmul,
            latitud = 18.1056,
            longitud = -89.8147,
            googleMapsUrl = "https://maps.app.goo.gl/tMRci9AopZH6H35DA"
        ),
        Municipio(
            id = 4,
            nombre = "Candelaria",
            nombreEn = "Candelaria",
            descripcion = "Municipio selvático con ríos navegables y rica biodiversidad. Ideal para el turismo de aventura y la pesca deportiva. Sus ríos Candelaria y Caribe son perfectos para recorridos en lancha entre la exuberante vegetación tropical.",
            descripcionEn = "Jungle municipality with navigable rivers and rich biodiversity. Ideal for adventure tourism and sport fishing. Its Candelaria and Caribe rivers are perfect for boat tours through lush tropical vegetation.",
            imagenRes = R.drawable.municipio_candelaria,
            latitud = 18.1667,
            longitud = -91.0500,
            googleMapsUrl = "https://maps.app.goo.gl/7whQZjAAYRbjK3Rr6"
        ),
        Municipio(
            id = 5,
            nombre = "Champotón",
            nombreEn = "Champoton",
            descripcion = "Puerto histórico donde ocurrió la batalla de Champotón entre mayas y españoles en 1517. Hermosas playas y el río Champotón. Su malecón es perfecto para paseos al atardecer mientras se disfruta de la brisa marina y la comida local.",
            descripcionEn = "Historic port where the Battle of Champoton between Mayans and Spaniards took place in 1517. Beautiful beaches and the Champoton River. Its boardwalk is perfect for sunset walks while enjoying the sea breeze and local food.",
            imagenRes = R.drawable.municipio_champoton,
            latitud = 19.3500,
            longitud = -90.7167,
            googleMapsUrl = "https://maps.app.goo.gl/P7eW2PsLVLxihKwM8"
        ),
        Municipio(
            id = 6,
            nombre = "Escárcega",
            nombreEn = "Escarcega",
            descripcion = "Importante nodo de comunicaciones terrestres en el estado. Centro comercial y de servicios para la región sur. Ciudad moderna que sirve de punto de partida hacia las zonas arqueológicas del sur del estado.",
            descripcionEn = "Important land communications hub in the state. Commercial and service center for the southern region. Modern city that serves as a starting point to the archaeological sites in the south of the state.",
            imagenRes = R.drawable.municipio_escarcega,
            latitud = 18.6097,
            longitud = -90.7361,
            googleMapsUrl = "https://maps.app.goo.gl/FETFjGuJDHT1pVUHA"
        ),
        Municipio(
            id = 7,
            nombre = "Hecelchakán",
            nombreEn = "Hecelchakan",
            descripcion = "Conocido por su producción artesanal de sombreros de jipi y bordados tradicionales. Su iglesia colonial y sus tradiciones mayas son imperdibles. Centro cultural donde aún se preservan danzas y ceremonias ancestrales.",
            descripcionEn = "Known for its artisan production of jipi hats and traditional embroidery. Its colonial church and Mayan traditions are a must-see. Cultural center where ancestral dances and ceremonies are still preserved.",
            imagenRes = R.drawable.municipio_hecelchakan,
            latitud = 20.1667,
            longitud = -90.1333,
            googleMapsUrl = "https://maps.app.goo.gl/nECU8d6eEY4zZKKo7"
        ),
        Municipio(
            id = 8,
            nombre = "Hopelchén",
            nombreEn = "Hopelchen",
            descripcion = "Famoso por sus grutas, cenotes y zonas arqueológicas como Hochob. Corazón de la región de los Chenes con impresionante arquitectura maya. Sus cavernas subterráneas son un espectáculo natural único.",
            descripcionEn = "Famous for its caves, cenotes and archaeological sites such as Hochob. Heart of the Chenes region with impressive Mayan architecture. Its underground caverns are a unique natural spectacle.",
            imagenRes = R.drawable.municipio_hopelchen,
            latitud = 19.7500,
            longitud = -89.8333,
            googleMapsUrl = "https://maps.app.goo.gl/Y5SP5S89VKMVefmY9"
        ),
        Municipio(
            id = 9,
            nombre = "Palizada",
            nombreEn = "Palizada",
            descripcion = "Pueblo Mágico a orillas del río Palizada. Arquitectura colonial caribeña con casas coloridas y balcones de madera. Ambiente tranquilo perfecto para desconectarse, con paseos en lancha por el río y excelente gastronomía tradicional.",
            descripcionEn = "Magical Town on the banks of the Palizada River. Caribbean colonial architecture with colorful houses and wooden balconies. Tranquil atmosphere perfect for disconnecting, with boat rides along the river and excellent traditional cuisine.",
            imagenRes = R.drawable.municipio_palizada,
            latitud = 18.2500,
            longitud = -92.0833,
            googleMapsUrl = "https://maps.app.goo.gl/ZLeLGv5nsMGQCEQj8"
        ),
        Municipio(
            id = 10,
            nombre = "Tenabo",
            nombreEn = "Tenabo",
            descripcion = "Municipio con hermosas haciendas coloniales y tradiciones mayas vivas. Su iglesia de San José es joya arquitectónica del siglo XVI. Famoso por sus festividades religiosas y su deliciosa repostería tradicional.",
            descripcionEn = "Municipality with beautiful colonial haciendas and living Mayan traditions. Its church of San Jose is an architectural jewel from the 16th century. Famous for its religious festivities and delicious traditional pastries.",
            imagenRes = R.drawable.municipio_tenabo,
            latitud = 20.0333,
            longitud = -90.2500,
            googleMapsUrl = "https://maps.app.goo.gl/G5bGGWk2Ju4SBHoj6"
        ),
        Municipio(
            id = 11,
            nombre = "Calkiní",
            nombreEn = "Calkini",
            descripcion = "Capital artesanal de Campeche, conocida por sus tejidos de jipi y bordados. Su iglesia barroca de San Luis Obispo es impresionante. Centro de tradiciones mayas donde se elaboran las mejores artesanías del estado.",
            descripcionEn = "Artisan capital of Campeche, known for its jipi textiles and embroidery. Its baroque church of San Luis Obispo is impressive. Center of Mayan traditions where the best handicrafts in the state are made.",
            imagenRes = R.drawable.municipio_calkini,
            latitud = 20.3667,
            longitud = -90.0500,
            googleMapsUrl = "https://maps.app.goo.gl/xcfpJiM6LxiUbQDw5"
        ),
        Municipio(
            id = 12,
            nombre = "Dzitbalché",
            nombreEn = "Dzitbalche",
            descripcion = "Pequeño municipio con encanto rural y producción agrícola. Sus haciendas henequeneras cuentan historias del pasado. Ambiente tranquilo ideal para conocer la vida cotidiana campechana y degustar productos locales frescos.",
            descripcionEn = "Small municipality with rural charm and agricultural production. Its henequen haciendas tell stories of the past. Quiet atmosphere ideal for experiencing everyday Campechano life and tasting fresh local products.",
            imagenRes = R.drawable.municipio_dzitbalche,
            latitud = 20.3167,
            longitud = -89.9833,
            googleMapsUrl = "https://maps.app.goo.gl/dmnGoQk64ceiVBCNA"
        ),
        Municipio(
            id = 13,
            nombre = "Seybaplaya",
            nombreEn = "Seybaplaya",
            descripcion = "Pintoresco pueblo costero con excelentes playas y tradición pesquera. Su malecón ofrece vistas espectaculares del Golfo de México. Perfecto para disfrutar mariscos frescos, practicar pesca deportiva y relajarse en ambiente familiar.",
            descripcionEn = "Picturesque coastal town with excellent beaches and fishing tradition. Its boardwalk offers spectacular views of the Gulf of Mexico. Perfect for enjoying fresh seafood, sport fishing and relaxing in a family atmosphere.",
            imagenRes = R.drawable.municipio_seybaplaya,
            latitud = 19.6500,
            longitud = -90.7167,
            googleMapsUrl = "https://maps.app.goo.gl/YKdmPKqYjnFuNJY19"
        )
    )

    fun getAllMunicipios(): List<Municipio> = municipios


    fun getMunicipioById(id: Int): Municipio? = municipios.find { it.id == id }
}
