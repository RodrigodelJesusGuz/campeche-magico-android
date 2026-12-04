package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Artesania
import com.rodrigogz.campechemagico.data.model.CategoriaArtesania
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ArtesaniaRepository {
    fun getArtesanias(): Flow<List<Artesania>> = flowOf(artesanias)

    fun getArtesaniaById(id: Int): Artesania? = artesanias.find { it.id == id }

    private val artesanias = listOf(
        Artesania(
            id = 1,
            nombre = "Sombrero Jipi (Jipijapa)",
            nombreEn = "Jipi Hat (Panama Hat)",
            categoria = CategoriaArtesania.SOMBRERO,
            descripcion = "Icónico sombrero tejido con fibra de palma jipi. Tradición artesanal de Bécal y Calkiní. Reconocido mundialmente como 'Panama Hat'. Proceso de tejido en cuevas para mantener humedad.",
            descripcionEn = "Iconic hat woven with jipi palm fiber. Artisan tradition from Bécal and Calkiní. Worldwide known as 'Panama Hat'. Weaving process in caves to maintain humidity.",
            imagenes = listOf(
                R.drawable.artesania_sombrero_jipi
            ),
            dondeComprar = "Bécal (talleres artesanales), Calkiní, tiendas del centro histórico de Campeche",
            dondeComprarEn = "Bécal (artisan workshops), Calkiní, stores in Campeche historic center",
            municipioOrigen = "Calkiní - Bécal",
            artesanos = "Familias tejedoras de Bécal con tradición de generaciones"
        ),
        Artesania(
            id = 2,
            nombre = "Hamacas de Henequén",
            nombreEn = "Henequen Hammocks",
            categoria = CategoriaArtesania.HAMACA,
            descripcion = "Hamacas tejidas a mano con henequén o algodón. Tradición maya milenaria. Disponibles en diversos tamaños: individual, matrimonial, familiar. Perfectas para descanso.",
            descripcionEn = "Hand-woven hammocks with henequen or cotton. Ancient Mayan tradition. Available in various sizes: single, double, family. Perfect for rest.",
            imagenes = listOf(
                R.drawable.artesania_hamacas_henequen
            ),
            dondeComprar = "Hecelchakán, mercados de artesanías, Hopelchén",
            dondeComprarEn = "Hecelchakán, craft markets, Hopelchén",
            municipioOrigen = "Hecelchakán",
            artesanos = "Artesanos mayas de la región"
        ),
        Artesania(
            id = 3,
            nombre = "Bordados Tradicionales",
            nombreEn = "Traditional Embroidery",
            categoria = CategoriaArtesania.BORDADO,
            descripcion = "Hipiles y ternos bordados a mano con diseños florales y geométricos mayas. Uso de punto de cruz y bordado yucateco. Prendas ceremoniales y de uso diario.",
            descripcionEn = "Hand-embroidered hipiles and ternos with Mayan floral and geometric designs. Cross stitch and Yucatecan embroidery. Ceremonial and daily wear garments.",
            imagenes = listOf(
                R.drawable.artesania_bordados_tradicionales
            ),
            dondeComprar = "Tenabo, Hecelchakán, Casa de las Artesanías de Campeche",
            dondeComprarEn = "Tenabo, Hecelchakán, Campeche Handicraft House",
            municipioOrigen = "Tenabo",
            artesanos = "Bordadoras mayas de comunidades tradicionales"
        ),
        Artesania(
            id = 4,
            nombre = "Cerámica de Pomuch",
            nombreEn = "Pomuch Pottery",
            categoria = CategoriaArtesania.CERAMICA,
            descripcion = "Cerámica utilitaria y decorativa elaborada con técnicas prehispánicas. Ollas, cántaros, cazuelas y figuras. Barro rojo característico de la región.",
            descripcionEn = "Utilitarian and decorative pottery made with pre-Hispanic techniques. Pots, jugs, casseroles and figures. Characteristic red clay from the region.",
            imagenes = listOf(
                R.drawable.artesania_ceramica_pomuch
            ),
            dondeComprar = "Hecelchakán - Pomuch, mercados de artesanías",
            dondeComprarEn = "Hecelchakán - Pomuch, craft markets",
            municipioOrigen = "Hecelchakán - Pomuch",
            artesanos = "Alfareros de Pomuch"
        ),
        Artesania(
            id = 5,
            nombre = "Joyería en Filigrana",
            nombreEn = "Filigree Jewelry",
            categoria = CategoriaArtesania.JOYERIA,
            descripcion = "Joyería artesanal en plata y oro con técnica de filigrana. Aretes, collares, pulseras con diseños coloniales y mayas. Trabajo delicado y detallado.",
            descripcionEn = "Artisan jewelry in silver and gold with filigree technique. Earrings, necklaces, bracelets with colonial and Mayan designs. Delicate and detailed work.",
            imagenes = listOf(
                R.drawable.artesania_joyeria_filigrana
            ),
            dondeComprar = "Joyerías del centro histórico, mercado de artesanías",
            dondeComprarEn = "Historic center jewelry stores, craft market",
            municipioOrigen = "Campeche Capital",
            artesanos = "Orfebres campechanos"
        ),
        Artesania(
            id = 6,
            nombre = "Talabartería y Cuero",
            nombreEn = "Leatherwork and Saddlery",
            categoria = CategoriaArtesania.TALABARTERIA,
            descripcion = "Productos de cuero: cinturones, bolsas, carteras, monturas. Tradición ganadera de Campeche. Grabados y repujados a mano.",
            descripcionEn = "Leather products: belts, bags, wallets, saddles. Campeche ranching tradition. Hand-carved and embossed.",
            imagenes = listOf(
                R.drawable.artesania_talabarteria_cuero
            ),
            dondeComprar = "Champotón, Escárcega, mercados",
            dondeComprarEn = "Champotón, Escárcega, markets",
            municipioOrigen = "Champotón",
            artesanos = "Talabarteros tradicionales"
        ),
        Artesania(
            id = 7,
            nombre = "Tallas en Madera",
            nombreEn = "Wood Carvings",
            categoria = CategoriaArtesania.MADERA,
            descripcion = "Figuras talladas en maderas preciosas como cedro y caoba. Máscaras mayas, animales de la selva, figuras religiosas. Acabados en tintes naturales.",
            descripcionEn = "Figures carved in precious woods like cedar and mahogany. Mayan masks, jungle animals, religious figures. Natural dye finishes.",
            imagenes = listOf(
                R.drawable.artesania_tallas_madera
            ),
            dondeComprar = "Hopelchén, Calakmul, tiendas de artesanías",
            dondeComprarEn = "Hopelchén, Calakmul, craft stores",
            municipioOrigen = "Hopelchén",
            artesanos = "Talladores de comunidades mayas"
        ),
        Artesania(
            id = 8,
            nombre = "Textiles Mayas",
            nombreEn = "Mayan Textiles",
            categoria = CategoriaArtesania.TEXTIL,
            descripcion = "Rebozos, manteles, servilletas tejidos en telar de cintura. Uso de hilos de algodón con tintes naturales. Diseños geométricos tradicionales mayas.",
            descripcionEn = "Shawls, tablecloths, napkins woven on backstrap loom. Cotton threads with natural dyes. Traditional Mayan geometric designs.",
            imagenes = listOf(
                R.drawable.artesania_textiles_mayas
            ),
            dondeComprar = "Hopelchén, Dzitbalché, Casa de las Artesanías",
            dondeComprarEn = "Hopelchén, Dzitbalché, Handicraft House",
            municipioOrigen = "Hopelchén",
            artesanos = "Tejedoras mayas en telar de cintura"
        )
    )
}
