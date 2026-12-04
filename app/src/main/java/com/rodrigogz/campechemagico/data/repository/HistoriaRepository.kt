package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.EpocaHistorica

class HistoriaRepository {

    private val epocas = listOf(
        EpocaHistorica(
            id = 1,
            titulo = "Época Prehispánica - Cultura Maya",
            tituloEn = "Pre-Hispanic Era - Mayan Culture",
            periodo = "300 a.C. - 1540 d.C.",
            periodoEn = "300 BC - 1540 AD",
            descripcionBreve = "Florecimiento de grandes ciudades mayas como Calakmul, Edzná y Becán.",
            descripcionBreveEn = "Flourishing of great Mayan cities like Calakmul, Edzná and Becán.",
            descripcionCompleta = "Durante más de mil años, la región de Campeche fue hogar de una de las civilizaciones más avanzadas de Mesoamérica. Los mayas construyeron impresionantes ciudades-estado como Calakmul, que rivalizaba con Tikal por el dominio regional. Edzná destacaba por su sofisticado sistema hidráulico y el imponente Edificio de los Cinco Pisos. La región de los Chenes desarrolló un estilo arquitectónico único con fachadas decoradas que representaban las fauces del monstruo de la tierra. Los mayas de Campeche fueron expertos astrónomos, matemáticos y escribas. Desarrollaron un complejo sistema de escritura jeroglífica y un calendario preciso. El comercio de sal, cacao, jade y plumas de quetzal conectaba esta región con toda Mesoamérica. Las estelas talladas narran historias de guerras dinásticas, rituales sagrados y observaciones astronómicas.",
            descripcionCompletaEn = "For over a thousand years, the Campeche region was home to one of the most advanced civilizations in Mesoamerica. The Maya built impressive city-states like Calakmul, which rivaled Tikal for regional dominance. Edzná stood out for its sophisticated hydraulic system and the imposing Five-Story Building. The Chenes region developed a unique architectural style with decorated facades representing the jaws of the earth monster. The Mayans of Campeche were expert astronomers, mathematicians and scribes. They developed a complex hieroglyphic writing system and an accurate calendar. The trade in salt, cacao, jade and quetzal feathers connected this region with all of Mesoamerica. The carved stelae tell stories of dynastic wars, sacred rituals and astronomical observations.",
            imagenRes = R.drawable.epoca_prehispanica_maya,
            color = 0xFF8B4513
        ),
        EpocaHistorica(
            id = 2,
            titulo = "Fundación Española - 1540",
            tituloEn = "Spanish Foundation - 1540",
            periodo = "1540 - 1600",
            periodoEn = "1540 - 1600",
            descripcionBreve = "Francisco de Montejo el Mozo funda San Francisco de Campeche.",
            descripcionBreveEn = "Francisco de Montejo el Mozo founds San Francisco de Campeche.",
            descripcionCompleta = "El 4 de octubre de 1540, Francisco de Montejo el Mozo, hijo del conquistador de Yucatán, fundó la Villa de San Francisco de Campeche sobre el antiguo poblado maya de Can Pech (lugar de serpientes y garrapatas). Los españoles eligieron esta ubicación por su puerto natural y acceso al mar, fundamental para el comercio con Cuba y España. La resistencia maya fue feroz inicialmente, pero eventualmente la ciudad se consolidó como principal puerto comercial de la península. Se construyeron las primeras iglesias, incluyendo la Catedral de la Inmaculada Concepción. La economía se basaba en la exportación de palo de tinte (madera de Campeche), cacao y sal. Sin embargo, la prosperidad atrajo la atención no deseada de piratas y corsarios que comenzaron a asediar la costa. Esta época sentó las bases de la arquitectura colonial que hoy caracteriza a Campeche.",
            descripcionCompletaEn = "On October 4, 1540, Francisco de Montejo el Mozo, son of the conqueror of Yucatan, founded the Villa de San Francisco de Campeche on the ancient Mayan town of Can Pech (place of snakes and ticks). The Spanish chose this location for its natural port and access to the sea, fundamental for trade with Cuba and Spain. Mayan resistance was fierce initially, but eventually the city consolidated as the main commercial port of the peninsula. The first churches were built, including the Cathedral of the Immaculate Conception. The economy was based on the export of dyewood (Campeche wood), cacao and salt. However, prosperity attracted the unwanted attention of pirates and privateers who began to besiege the coast. This era laid the foundations of the colonial architecture that characterizes Campeche today.",
            imagenRes = R.drawable.epoca_fundacion_espanola,
            color = 0xFFB8860B
        ),
        EpocaHistorica(
            id = 3,
            titulo = "Era de la Piratería - siglos XVI-XVIII",
            tituloEn = "Era of Piracy - 16th-18th centuries",
            periodo = "1558 - 1717",
            periodoEn = "1558 - 1717",
            descripcionBreve = "Más de 150 años de ataques piratas. Diego el Mulato y Lorencillo saquean la ciudad.",
            descripcionBreveEn = "Over 150 years of pirate attacks. Diego el Mulato and Lorencillo sack the city.",
            descripcionCompleta = "Durante casi dos siglos, Campeche sufrió más de 50 ataques piratas devastadores. El primer gran asalto ocurrió en 1558. Piratas ingleses, holandeses y franceses como Francis Drake, Laurens de Graaf (Lorencillo), Henry Morgan y Diego el Mulato saquearon la ciudad repetidamente. El ataque más brutal fue en 1663 cuando Lorencillo y sus hombres ocuparon la ciudad durante dos meses, robando, quemando edificios y llevándose a muchos habitantes como esclavos. La población vivía en constante terror. Las mujeres y niños eran evacuados al interior cuando se avistaban velas en el horizonte. La economía se paralizaba con cada ataque. Los campechanos desarrollaron sistemas de alerta con campanadas de iglesias. Finalmente, las autoridades españolas decidieron fortificar la ciudad, dando inicio a la construcción de la famosa muralla en 1686.",
            descripcionCompletaEn = "For almost two centuries, Campeche suffered more than 50 devastating pirate attacks. The first major assault occurred in 1558. English, Dutch and French pirates such as Francis Drake, Laurens de Graaf (Lorencillo), Henry Morgan and Diego el Mulato repeatedly sacked the city. The most brutal attack was in 1663 when Lorencillo and his men occupied the city for two months, stealing, burning buildings and taking many inhabitants as slaves. The population lived in constant terror. Women and children were evacuated inland when sails were sighted on the horizon. The economy was paralyzed with each attack. Campechanos developed warning systems with church bells. Finally, the Spanish authorities decided to fortify the city, beginning the construction of the famous wall in 1686.",
            imagenRes = R.drawable.epoca_pirateria,
            color = 0xFF8B0000
        ),
        EpocaHistorica(
            id = 4,
            titulo = "Fortificaciones y Murallas - 1686-1704",
            tituloEn = "Fortifications and Walls - 1686-1704",
            periodo = "1686 - 1704",
            periodoEn = "1686 - 1704",
            descripcionBreve = "Construcción del sistema de murallas y baluartes que rodean la ciudad.",
            descripcionBreveEn = "Construction of the system of walls and bastions surrounding the city.",
            descripcionCompleta = "Tras siglos de devastación pirata, la Corona Española autorizó la construcción de un ambicioso sistema defensivo. Entre 1686 y 1704 se erigió una muralla hexagonal de 2,560 metros de perímetro, 8 metros de altura y 2 metros de grosor. La muralla contaba con ocho baluartes (San Carlos, La Soledad, San Juan, San Francisco, San Pedro, Santiago, Santa Rosa y San José) y cuatro puertas (Puerta de Mar, Puerta de Tierra y dos menores). La construcción empleó piedra de canteras locales y el trabajo de miles de mayas, negros y mulatos. El Fuerte de San Miguel (1779) y el Fuerte de San José el Alto (1792) complementaron las defensas en las colinas circundantes. El sistema fue tan efectivo que Campeche nunca más fue saqueada. La muralla convirtió a Campeche en la única ciudad amurallada de México y una de las más fortificadas de América.",
            descripcionCompletaEn = "After centuries of pirate devastation, the Spanish Crown authorized the construction of an ambitious defensive system. Between 1686 and 1704, a hexagonal wall of 2,560 meters in perimeter, 8 meters high and 2 meters thick was erected. The wall had eight bastions (San Carlos, La Soledad, San Juan, San Francisco, San Pedro, Santiago, Santa Rosa and San José) and four gates (Sea Gate, Land Gate and two minor ones). Construction employed stone from local quarries and the labor of thousands of Mayans, blacks and mulattos. Fort San Miguel (1779) and Fort San Jose el Alto (1792) complemented the defenses on the surrounding hills. The system was so effective that Campeche was never sacked again. The wall made Campeche the only walled city in Mexico and one of the most fortified in America.",
            imagenRes = R.drawable.epoca_fortificaciones,
            color = 0xFF4682B4
        ),
        EpocaHistorica(
            id = 5,
            titulo = "Época Independiente - 1821-1900",
            tituloEn = "Independence Era - 1821-1900",
            periodo = "1821 - 1900",
            periodoEn = "1821 - 1900",
            descripcionBreve = "Campeche se separa de Yucatán y se convierte en estado independiente en 1863.",
            descripcionBreveEn = "Campeche separates from Yucatan and becomes an independent state in 1863.",
            descripcionCompleta = "Tras la Independencia de México en 1821, Campeche formaba parte del estado de Yucatán. Sin embargo, las diferencias políticas y económicas con Mérida generaron tensiones. Durante la Guerra de Castas (1847-1901), Campeche apoyó al gobierno yucateco contra la rebelión maya. El 7 de agosto de 1857, Campeche se separó temporalmente, pero fue hasta el 29 de abril de 1863 cuando el presidente Benito Juárez decretó la creación del estado libre y soberano de Campeche. La economía prosperó con la exportación de palo de tinte, chicle y henequén. Se construyeron elegantes haciendas henequeneras. El puerto se modernizó y llegaron inmigrantes españoles, libaneses y chinos que enriquecieron la cultura y gastronomía local. Se fundaron escuelas, teatros y periódicos. La arquitectura neoclásica y afrancesada floreció en el Porfiriato.",
            descripcionCompletaEn = "After Mexico's Independence in 1821, Campeche was part of the state of Yucatan. However, political and economic differences with Mérida generated tensions. During the Caste War (1847-1901), Campeche supported the Yucatan government against the Mayan rebellion. On August 7, 1857, Campeche temporarily separated, but it was not until April 29, 1863 when President Benito Juárez decreed the creation of the free and sovereign state of Campeche. The economy prospered with the export of dyewood, chicle and henequen. Elegant henequen haciendas were built. The port was modernized and Spanish, Lebanese and Chinese immigrants arrived, enriching local culture and gastronomy. Schools, theaters and newspapers were founded. Neoclassical and French-style architecture flourished during the Porfiriato.",
            imagenRes = R.drawable.epoca_independiente,
            color = 0xFF228B22
        ),
        EpocaHistorica(
            id = 6,
            titulo = "Campeche Moderno - 1900-Presente",
            tituloEn = "Modern Campeche - 1900-Present",
            periodo = "1900 - 2024",
            periodoEn = "1900 - 2024",
            descripcionBreve = "Descubrimiento petrolero, Patrimonio UNESCO y desarrollo turístico sostenible.",
            descripcionBreveEn = "Oil discovery, UNESCO Heritage and sustainable tourism development.",
            descripcionCompleta = "El siglo XX trajo transformación a Campeche. En los años 70 se descubrieron importantes yacimientos petroleros en la Sonda de Campeche, convirtiendo a Ciudad del Carmen en el centro petrolero de México. Esto impulsó la economía pero también planteó retos ambientales. En 1999, el Centro Histórico de San Francisco de Campeche fue declarado Patrimonio de la Humanidad por UNESCO, reconociendo su valor arquitectónico y urbanístico único. Posteriormente, Calakmul (2002), Los Petenes (2004) y la Reserva de Calakmul (2014) también recibieron reconocimientos UNESCO. En el siglo XXI, Campeche ha apostado por el turismo cultural y el ecoturismo, restaurando monumentos históricos, creando museos de clase mundial y protegiendo sus reservas naturales. La gastronomía campechana ha ganado reconocimiento nacional. El estado equilibra desarrollo económico con conservación del patrimonio natural y cultural.",
            descripcionCompletaEn = "The 20th century brought transformation to Campeche. In the 1970s, important oil deposits were discovered in the Sonda de Campeche, making Ciudad del Carmen the oil center of Mexico. This boosted the economy but also posed environmental challenges. In 1999, the Historic Center of San Francisco de Campeche was declared a World Heritage Site by UNESCO, recognizing its unique architectural and urban value. Subsequently, Calakmul (2002), Los Petenes (2004) and the Calakmul Reserve (2014) also received UNESCO recognition. In the 21st century, Campeche has bet on cultural tourism and ecotourism, restoring historical monuments, creating world-class museums and protecting its natural reserves. Campeche gastronomy has gained national recognition. The state balances economic development with conservation of natural and cultural heritage.",
            imagenRes = R.drawable.epoca_moderna,
            color = 0xFF4169E1
        )
    )

    fun getAllEpocas(): List<EpocaHistorica> = epocas

    fun getEpocaById(id: Int): EpocaHistorica? = epocas.find { it.id == id }
}
