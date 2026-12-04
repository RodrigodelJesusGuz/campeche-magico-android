package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Festividad
import com.rodrigogz.campechemagico.data.model.ImportanciaFestividad
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FestividadRepository {
    private val festividades = listOf(
        Festividad(
            id = 1,
            nombre = "Carnaval de Campeche",
            nombreEn = "Campeche Carnival",
            fecha = "Febrero - Marzo",
            fechaEn = "February - March",
            descripcion = "El Carnaval de Campeche es una de las festividades más importantes y antiguas del estado, con más de 450 años de tradición. Durante una semana, la ciudad se llena de color, música, bailes y alegría. Destacan los desfiles de carros alegóricos, la coronación de los reyes, las comparsas y la quema del mal humor.",
            descripcionEn = "The Campeche Carnival is one of the most important and oldest festivities in the state, with more than 450 years of tradition. For a week, the city is filled with color, music, dances and joy. The parades of floats, the coronation of the kings, the comparsas and the burning of bad humor stand out.",
            actividades = listOf(
                "Desfile de carros alegóricos",
                "Coronación de los Reyes del Carnaval",
                "Comparsas y bailes populares",
                "Quema del Mal Humor",
                "Bailes de disfraces",
                "Eventos infantiles",
                "Música en vivo y conciertos"
            ),
            actividadesEn = listOf(
                "Parade of floats",
                "Coronation of the Carnival Kings",
                "Comparsas and popular dances",
                "Burning of Bad Humor",
                "Costume balls",
                "Children's events",
                "Live music and concerts"
            ),
            imagenes = listOf(
                R.drawable.festividad_carnaval_01,
                R.drawable.festividad_carnaval_02
            ),
            duracion = "7-10 días",
            duracionEn = "7-10 days",
            ubicacionPrincipal = "Centro Histórico y Malecón",
            ubicacionPrincipalEn = "Historic Center and Malecon",
            importancia = ImportanciaFestividad.NACIONAL
        ),
        Festividad(
            id = 2,
            nombre = "Fiesta de San Román",
            nombreEn = "San Roman Festival",
            fecha = "14 de septiembre",
            fechaEn = "September 14",
            descripcion = "La festividad del Cristo Negro de San Román es la celebración religiosa más importante de Campeche. Miles de fieles acuden a venerar la imagen del Cristo Negro que llegó a la ciudad en el siglo XVI. La fiesta incluye procesiones, danzas tradicionales, misas y ferias con juegos mecánicos y puestos de comida.",
            descripcionEn = "The festival of the Black Christ of San Roman is the most important religious celebration in Campeche. Thousands of faithful come to venerate the image of the Black Christ that arrived in the city in the 16th century. The festival includes processions, traditional dances, masses and fairs with mechanical games and food stalls.",
            actividades = listOf(
                "Procesión del Cristo Negro",
                "Misas solemnes",
                "Danzas tradicionales",
                "Feria con juegos mecánicos",
                "Puestos de antojitos regionales",
                "Fuegos artificiales",
                "Música tradicional"
            ),
            actividadesEn = listOf(
                "Procession of the Black Christ",
                "Solemn masses",
                "Traditional dances",
                "Fair with mechanical games",
                "Regional food stalls",
                "Fireworks",
                "Traditional music"
            ),
            imagenes = listOf(
                R.drawable.festividad_san_roman_01,
                R.drawable.festividad_san_roman_02
            ),
            duracion = "2 semanas (culmina el 14 de sept)",
            duracionEn = "2 weeks (culminates on Sept 14)",
            ubicacionPrincipal = "Barrio de San Román",
            ubicacionPrincipalEn = "San Roman Neighborhood",
            importancia = ImportanciaFestividad.NACIONAL
        ),
        // NOTA: Imagen temporal - Se cambiará por posada_del_jaguar.jpg cuando esté disponible en drawable
        Festividad(
            id = 3,
            nombre = "Pistas de hielo en Campeche y Carmen",
            nombreEn = "Ice Rinks in Campeche and Carmen",
            fecha = "Hoy",
            fechaEn = "Today",
            descripcion = "Prepárate para vivir las Posadas del Jaguar sobre Hielo: risas, música, pista de hielo y momentos únicos para compartir en familia ⛸️🎄. Del 9 de diciembre al 6 de enero, ven y disfruta de este evento totalmente gratuito en Campeche y Carmen. ¡Trae tus ganas de divertirte… nosotros ponemos el hielo!",
            descripcionEn = "Get ready to experience the Jaguar Posadas on Ice: laughter, music, ice rink and unique moments to share with family ⛸️🎄. From December 9 to January 6, come and enjoy this completely free event in Campeche and Carmen. Bring your desire to have fun... we provide the ice!",
            actividades = listOf(
                "Pista de hielo gratuita",
                "Música en vivo",
                "Actividades familiares",
                "Fotografías navideñas",
                "Zona de alimentos y bebidas",
                "Decoraciones navideñas",
                "Entretenimiento infantil"
            ),
            actividadesEn = listOf(
                "Free ice rink",
                "Live music",
                "Family activities",
                "Christmas photos",
                "Food and beverage area",
                "Christmas decorations",
                "Children's entertainment"
            ),
            imagenes = listOf(
                R.drawable.posada_del_jaguar,
                R.drawable.posada_del_jaguar
            ),
            duracion = "9 dic - 6 ene",
            duracionEn = "Dec 9 - Jan 6",
            ubicacionPrincipal = "Campeche y Carmen",
            ubicacionPrincipalEn = "Campeche and Carmen",
            importancia = ImportanciaFestividad.ESTATAL,
            destacado = true,
            enVivo = true
        ),
        Festividad(
            id = 4,
            nombre = "Festival Internacional de Jazz",
            nombreEn = "International Jazz Festival",
            fecha = "Noviembre",
            fechaEn = "November",
            descripcion = "Evento musical que reúne a destacados jazzistas nacionales e internacionales. Los conciertos se realizan en diferentes escenarios del Centro Histórico, creando un ambiente único donde la música se mezcla con la arquitectura colonial.",
            descripcionEn = "Musical event that brings together outstanding national and international jazz musicians. The concerts are held in different scenarios of the Historic Center, creating a unique atmosphere where music mixes with colonial architecture.",
            actividades = listOf(
                "Conciertos de jazz en vivo",
                "Jam sessions",
                "Talleres de música",
                "Conversatorios con músicos",
                "Exposiciones fotográficas"
            ),
            actividadesEn = listOf(
                "Live jazz concerts",
                "Jam sessions",
                "Music workshops",
                "Talks with musicians",
                "Photographic exhibitions"
            ),
            imagenes = listOf(
                R.drawable.festividad_festival_jazz
            ),
            duracion = "3-4 días",
            duracionEn = "3-4 days",
            ubicacionPrincipal = "Centro Histórico",
            ubicacionPrincipalEn = "Historic Center",
            importancia = ImportanciaFestividad.INTERNACIONAL
        ),
        Festividad(
            id = 5,
            nombre = "Día de Muertos",
            nombreEn = "Day of the Dead",
            fecha = "1 y 2 de noviembre",
            fechaEn = "November 1 and 2",
            descripcion = "Celebración tradicional mexicana donde se honra a los difuntos. En Campeche se caracteriza por la elaboración de altares coloridos con fotografías, flores de cempasúchil, veladoras, y las tradicionales ofrendas de comida. Se realiza el Paseo de las Ánimas en el Centro Histórico.",
            descripcionEn = "Traditional Mexican celebration where the deceased are honored. In Campeche it is characterized by the elaboration of colorful altars with photographs, marigold flowers, candles, and traditional food offerings. The Walk of Souls is held in the Historic Center.",
            actividades = listOf(
                "Montaje de altares tradicionales",
                "Paseo de las Ánimas",
                "Concurso de altares",
                "Exposición de catrinas",
                "Talleres de papel picado",
                "Degustación de pan de muerto"
            ),
            actividadesEn = listOf(
                "Traditional altar assembly",
                "Walk of Souls",
                "Altar contest",
                "Catrina exhibition",
                "Papel picado workshops",
                "Dead bread tasting"
            ),
            imagenes = listOf(
                R.drawable.festividad_dia_muertos_01,
                R.drawable.festividad_dia_muertos_02
            ),
            duracion = "2 días",
            duracionEn = "2 days",
            ubicacionPrincipal = "Centro Histórico y cementerios",
            ubicacionPrincipalEn = "Historic Center and cemeteries",
            importancia = ImportanciaFestividad.NACIONAL
        ),
        Festividad(
            id = 6,
            nombre = "Fiestas Decembrinas Iluminadas",
            nombreEn = "Illuminated December Festivities",
            fecha = "Diciembre",
            fechaEn = "December",
            descripcion = "Durante todo el mes de diciembre, el Centro Histórico se ilumina con miles de luces y decoraciones navideñas. Se organizan posadas, villancicos, nacimientos vivientes y eventos especiales para celebrar la Navidad y el Año Nuevo.",
            descripcionEn = "Throughout the month of December, the Historic Center is illuminated with thousands of lights and Christmas decorations. Posadas, carols, living nativity scenes and special events are organized to celebrate Christmas and New Year.",
            actividades = listOf(
                "Iluminación del Centro Histórico",
                "Posadas tradicionales",
                "Villancicos y coros",
                "Nacimiento viviente",
                "Feria navideña",
                "Cena de Año Nuevo en el Malecón"
            ),
            actividadesEn = listOf(
                "Historic Center illumination",
                "Traditional posadas",
                "Carols and choirs",
                "Living nativity",
                "Christmas fair",
                "New Year's Eve dinner at the Malecon"
            ),
            imagenes = listOf(
                R.drawable.festividad_fiestas_decembrinas
            ),
            duracion = "Todo el mes",
            duracionEn = "All month",
            ubicacionPrincipal = "Centro Histórico y Malecón",
            ubicacionPrincipalEn = "Historic Center and Malecon",
            importancia = ImportanciaFestividad.ESTATAL
        ),
        Festividad(
            id = 7,
            nombre = "Paseo de la Virgen del Carmen",
            nombreEn = "Our Lady of Carmen Procession",
            fecha = "19 de julio",
            fechaEn = "July 19",
            descripcion = "Festividad religiosa más importante de Ciudad del Carmen en honor a la Virgen del Carmen, patrona de los pescadores y marineros. La procesión marítima es una tradición centenaria donde cientos de embarcaciones decoradas con flores y banderas acompañan a la imagen de la Virgen en un recorrido solemne por la laguna de Términos. Miles de fieles participan en esta emotiva celebración que combina fe, tradición marinera y cultura popular.",
            descripcionEn = "The most important religious festival in Ciudad del Carmen in honor of Our Lady of Carmen, patron saint of fishermen and sailors. The maritime procession is a centuries-old tradition where hundreds of boats decorated with flowers and flags accompany the image of the Virgin on a solemn tour of the Términos lagoon. Thousands of faithful participate in this emotional celebration that combines faith, maritime tradition and popular culture.",
            actividades = listOf(
                "Procesión marítima en la laguna de Términos",
                "Misas y actos religiosos",
                "Desfile de embarcaciones decoradas",
                "Bendición de pescadores y marineros",
                "Feria popular con antojitos y música",
                "Fuegos artificiales sobre el mar",
                "Danzas tradicionales",
                "Conciertos de música tropical"
            ),
            actividadesEn = listOf(
                "Maritime procession in Términos lagoon",
                "Masses and religious acts",
                "Parade of decorated boats",
                "Blessing of fishermen and sailors",
                "Popular fair with snacks and music",
                "Fireworks over the sea",
                "Traditional dances",
                "Tropical music concerts"
            ),
            imagenes = listOf(
                R.drawable.festividad_paseo_virgen_carmen_01,
                R.drawable.festividad_paseo_virgen_carmen_02
            ),
            duracion = "3 días",
            duracionEn = "3 days",
            ubicacionPrincipal = "Laguna de Términos, Ciudad del Carmen",
            ubicacionPrincipalEn = "Términos Lagoon, Ciudad del Carmen",
            importancia = ImportanciaFestividad.ESTATAL
        ),
        Festividad(
            id = 8,
            nombre = "Encendido de Luces Navideñas",
            nombreEn = "Christmas Lights Lighting Ceremony",
            fecha = "15 de diciembre",
            fechaEn = "December 15",
            descripcion = "Ceremonia anual que marca el inicio oficial de las celebraciones navideñas en Ciudad del Carmen. El kiosco del centro y las principales calles se iluminan con miles de luces LED creando un espectáculo visual impresionante. El evento incluye villancicos, coros infantiles, aparición de Santa Claus, regalos para niños y puestos de comida tradicional navideña. Es una tradición familiar que reúne a toda la comunidad.",
            descripcionEn = "Annual ceremony that marks the official start of Christmas celebrations in Ciudad del Carmen. The town square kiosk and main streets are illuminated with thousands of LED lights creating an impressive visual spectacle. The event includes carols, children's choirs, Santa Claus appearance, gifts for children and traditional Christmas food stalls. It is a family tradition that brings the entire community together.",
            actividades = listOf(
                "Ceremonia de encendido del kiosco",
                "Villancicos y coros navideños",
                "Aparición de Santa Claus",
                "Regalos para niños",
                "Puestos de ponche y buñuelos",
                "Nacimiento monumental",
                "Música navideña en vivo",
                "Fotografías con decoraciones"
            ),
            actividadesEn = listOf(
                "Kiosk lighting ceremony",
                "Christmas carols and choirs",
                "Santa Claus appearance",
                "Gifts for children",
                "Ponche and buñuelos stands",
                "Monumental nativity scene",
                "Live Christmas music",
                "Photos with decorations"
            ),
            imagenes = listOf(
                R.drawable.festividad_encendido_luces_01,
                R.drawable.festividad_encendido_luces_02
            ),
            duracion = "1 noche",
            duracionEn = "1 night",
            ubicacionPrincipal = "Kiosco del Centro, Ciudad del Carmen",
            ubicacionPrincipalEn = "Town Square Kiosk, Ciudad del Carmen",
            importancia = ImportanciaFestividad.LOCAL
        )
    )

    fun getFestividades(): Flow<List<Festividad>> = flowOf(festividades)

    fun getFestividadById(id: Int): Festividad? = festividades.find { it.id == id }

    fun getFestividadesByImportancia(importancia: ImportanciaFestividad): Flow<List<Festividad>> =
        flowOf(festividades.filter { it.importancia == importancia })
}
