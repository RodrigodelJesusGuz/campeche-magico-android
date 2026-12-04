package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Sitio
import com.rodrigogz.campechemagico.data.model.TipoSitio

class SitioRepository {

    private val sitios = listOf(
        Sitio(
            id = 1,
            nombre = "Centro Histórico de Campeche",
            nombreEn = "Historic Center of Campeche",
            tipo = TipoSitio.CENTRO_HISTORICO,
            descripcionBreve = "Ciudad amurallada colonial, Patrimonio de la Humanidad UNESCO desde 1999.",
            descripcionBreveEn = "Colonial walled city, UNESCO World Heritage Site since 1999.",
            descripcionCompleta = "El Centro Histórico de San Francisco de Campeche es una joya colonial perfectamente preservada. Sus coloridas casas, calles empedradas y fortificaciones del siglo XVII lo convirtieron en Patrimonio de la Humanidad. La ciudad fue amurallada para protegerse de los piratas que asolaban el Golfo de México. Hoy en día, es posible caminar por sus baluartes, visitar museos en antiguas fortalezas y disfrutar de la arquitectura barroca de sus iglesias. El malecón ofrece vistas espectaculares al atardecer, mientras que la Calle 59 está llena de restaurantes y galerías de arte. Es imperdible el espectáculo de luz y sonido que se proyecta en la Puerta de Tierra cada noche.",
            descripcionCompletaEn = "The Historic Center of San Francisco de Campeche is a perfectly preserved colonial jewel. Its colorful houses, cobblestone streets and 17th century fortifications made it a World Heritage Site. The city was walled to protect itself from pirates that plagued the Gulf of Mexico. Today, it is possible to walk through its bastions, visit museums in old fortresses and enjoy the baroque architecture of its churches. The boardwalk offers spectacular sunset views, while Calle 59 is full of restaurants and art galleries. Don't miss the light and sound show projected at Puerta de Tierra every night.",
            imagenes = listOf(
                R.drawable.sitio_centro_historico_01,
                R.drawable.sitio_centro_historico_02,
                R.drawable.sitio_centro_historico_03
            ),
            municipioId = 1,
            latitud = 19.8449,
            longitud = -90.5246,
            horario = "Abierto 24 horas (museos y baluartes: 9:00-17:00)",
            horarioEn = "Open 24 hours (museums and bastions: 9:00 AM - 5:00 PM)",
            costoEntrada = "Gratis (museos: $55-$75 MXN)",
            costoEntradaEn = "Free (museums: $55-$75 MXN)",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/Asm7pdqTckPToNHf8"
        ),
        Sitio(
            id = 2,
            nombre = "Zona Arqueológica de Calakmul",
            nombreEn = "Calakmul Archaeological Zone",
            tipo = TipoSitio.ZONA_ARQUEOLOGICA,
            descripcionBreve = "Antigua ciudad maya, Patrimonio UNESCO. La pirámide más grande de México.",
            descripcionBreveEn = "Ancient Mayan city, UNESCO Heritage. The largest pyramid in Mexico.",
            descripcionCompleta = "Calakmul fue una de las ciudades más poderosas del mundo maya clásico. Su pirámide principal, la Estructura II, con 55 metros de altura, es la más grande de México y rivaliza con Tikal en Guatemala. El sitio arqueológico está inmerso en la Reserva de la Biosfera de Calakmul, hogar de jaguares, monos aulladores y tucanes. Se han descubierto más de 6,000 estructuras en la zona. Las estelas talladas narran historias de guerras, alianzas y rituales. La caminata hasta la cima de la pirámide ofrece vistas panorámicas de la selva interminable. Es recomendable contratar un guía y llevar repelente de insectos. El viaje desde Xpujil toma 1.5 horas por camino de terracería.",
            descripcionCompletaEn = "Calakmul was one of the most powerful cities of the Classic Maya world. Its main pyramid, Structure II, at 55 meters high, is the largest in Mexico and rivals Tikal in Guatemala. The archaeological site is immersed in the Calakmul Biosphere Reserve, home to jaguars, howler monkeys and toucans. More than 6,000 structures have been discovered in the area. The carved stelae tell stories of wars, alliances and rituals. The hike to the top of the pyramid offers panoramic views of the endless jungle. It is recommended to hire a guide and bring insect repellent. The trip from Xpujil takes 1.5 hours on dirt road.",
            imagenes = listOf(
                R.drawable.sitio_calakmul_01,
                R.drawable.sitio_calakmul_02,
                R.drawable.sitio_calakmul_03
            ),
            municipioId = 3,
            latitud = 18.1056,
            longitud = -89.8147,
            horario = "Lunes a domingo: 8:00-17:00",
            horarioEn = "Monday to Sunday: 8:00 AM - 5:00 PM",
            costoEntrada = "$75 MXN",
            costoEntradaEn = "$75 MXN",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/MV3TWzC9tRSizyaE6"
        ),
        Sitio(
            id = 3,
            nombre = "Zona Arqueológica de Edzná",
            nombreEn = "Edzna Archaeological Zone",
            tipo = TipoSitio.ZONA_ARQUEOLOGICA,
            descripcionBreve = "Impresionante ciudad maya con el Edificio de los Cinco Pisos único en su tipo.",
            descripcionBreveEn = "Impressive Mayan city with the unique Five-Story Building.",
            descripcionCompleta = "Edzná, que significa 'Casa de los Itzáes', es una de las zonas arqueológicas más accesibles y espectaculares de Campeche. Su edificio principal, el Edificio de los Cinco Pisos, combina características de templo y palacio, único en la arquitectura maya. La ciudad floreció entre 600-900 d.C. y contaba con un sofisticado sistema hidráulico de canales. La Gran Acrópolis, la Plataforma de los Cuchillos y el Templo de las Máscaras son otros puntos destacados. Desde la cima se pueden ver los campos de cultivo que rodean la zona. Los equinoccios de primavera y otoño ofrecen espectáculos de luz y sonido especiales. Ubicada a solo 60 km de la ciudad de Campeche, es perfecta para una excursión de medio día.",
            descripcionCompletaEn = "Edzná, meaning 'House of the Itzaes', is one of the most accessible and spectacular archaeological sites in Campeche. Its main building, the Five-Story Building, combines temple and palace features, unique in Mayan architecture. The city flourished between 600-900 AD and had a sophisticated hydraulic system of canals. The Great Acropolis, the Platform of the Knives and the Temple of the Masks are other highlights. From the top you can see the farmland surrounding the area. The spring and autumn equinoxes offer special sound and light shows. Located just 60 km from Campeche city, it's perfect for a half-day trip.",
            imagenes = listOf(
                R.drawable.sitio_edzna_01,
                R.drawable.sitio_edzna_02,
                R.drawable.sitio_edzna_03
            ),
            municipioId = 1,
            latitud = 19.5944,
            longitud = -90.2342,
            horario = "Lunes a domingo: 8:00-17:00",
            horarioEn = "Monday to Sunday: 8:00 AM - 5:00 PM",
            costoEntrada = "$75 MXN",
            costoEntradaEn = "$75 MXN",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/G7kF2GKf6kn1Tzx56"
        ),
        Sitio(
            id = 4,
            nombre = "Fuerte de San Miguel",
            nombreEn = "Fort of San Miguel",
            tipo = TipoSitio.FORTALEZA,
            descripcionBreve = "Fortaleza del siglo XVIII con museo arqueológico maya. Vistas espectaculares de la bahía.",
            descripcionBreveEn = "18th century fortress with Mayan archaeological museum. Spectacular bay views.",
            descripcionCompleta = "El Fuerte de San Miguel es una de las fortificaciones mejor conservadas de Campeche, construida en 1779 para defender la ciudad de los ataques piratas. Su forma de estrella y su ubicación estratégica en una colina ofrecen vistas panorámicas de la bahía y la ciudad. Actualmente alberga el Museo Arqueológico de Campeche, con una impresionante colección de jade, cerámica y máscaras funerarias mayas. Destaca la Sala de las Máscaras Funerarias de Calakmul, donde se exhiben piezas de jade verdadero encontradas en tumbas reales. El foso que rodea el fuerte y los cañones originales transportan al visitante al siglo XVIII. Es especialmente hermoso al atardecer, cuando el sol se pone sobre el Golfo de México.",
            descripcionCompletaEn = "Fort San Miguel is one of the best preserved fortifications in Campeche, built in 1779 to defend the city from pirate attacks. Its star shape and strategic location on a hill offer panoramic views of the bay and city. It currently houses the Archaeological Museum of Campeche, with an impressive collection of jade, ceramics and Mayan funerary masks. The Calakmul Funerary Masks Room stands out, exhibiting pieces of true jade found in royal tombs. The moat surrounding the fort and the original cannons transport the visitor to the 18th century. It is especially beautiful at sunset, when the sun sets over the Gulf of Mexico.",
            imagenes = listOf(
                R.drawable.sitio_fuerte_san_miguel_01,
                R.drawable.sitio_fuerte_san_miguel_02,
                R.drawable.sitio_fuerte_san_miguel_03
            ),
            municipioId = 1,
            latitud = 19.8267,
            longitud = -90.5522,
            horario = "Martes a domingo: 9:00-17:00",
            horarioEn = "Tuesday to Sunday: 9:00 AM - 5:00 PM",
            costoEntrada = "$75 MXN",
            costoEntradaEn = "$75 MXN",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/GY7WERoToprA95TJ8"
        ),
        Sitio(
            id = 5,
            nombre = "Fuerte de San José el Alto",
            nombreEn = "Fort of San Jose el Alto",
            tipo = TipoSitio.FORTALEZA,
            descripcionBreve = "Fortaleza con museo de armas y barcos. Vista de 360° de la ciudad y el mar.",
            descripcionBreveEn = "Fortress with weapons and ship museum. 360° view of city and sea.",
            descripcionCompleta = "Construido en 1792, el Fuerte de San José el Alto es la fortaleza más elevada de Campeche. Ubicado a 60 metros sobre el nivel del mar, ofrece las mejores vistas panorámicas de toda la ciudad, el puerto y el Golfo de México. El fuerte alberga el Museo de Barcos y Armas, con exposiciones sobre la historia naval de Campeche, modelos de galeones españoles y armas de los siglos XVII y XVIII. Su diseño de estrella de cuatro puntas y su foso seco son ejemplos perfectos de arquitectura militar de la época. Los cañones apuntan hacia el mar, recordando su función defensiva contra piratas. El atardecer desde aquí es simplemente inolvidable, con colores naranjas y rojizos que tiñen el cielo y el mar.",
            descripcionCompletaEn = "Built in 1792, Fort San Jose el Alto is the highest fortress in Campeche. Located 60 meters above sea level, it offers the best panoramic views of the entire city, the port and the Gulf of Mexico. The fort houses the Museum of Ships and Weapons, with exhibitions on the naval history of Campeche, models of Spanish galleons and weapons from the 17th and 18th centuries. Its four-pointed star design and dry moat are perfect examples of military architecture of the time. The cannons point toward the sea, recalling its defensive function against pirates. The sunset from here is simply unforgettable, with orange and reddish colors that tint the sky and sea.",
            imagenes = listOf(
                R.drawable.sitio_fuerte_san_jose_01,
                R.drawable.sitio_fuerte_san_jose_02,
                R.drawable.sitio_fuerte_san_jose_03
            ),
            municipioId = 1,
            latitud = 19.8522,
            longitud = -90.5089,
            horario = "Martes a domingo: 9:00-17:00",
            horarioEn = "Tuesday to Sunday: 9:00 AM - 5:00 PM",
            costoEntrada = "$75 MXN",
            costoEntradaEn = "$75 MXN",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/kJZg6cCWwaX3e7Gk9"
        ),
        Sitio(
            id = 6,
            nombre = "Puerta de Tierra",
            nombreEn = "Land Gate",
            tipo = TipoSitio.FORTALEZA,
            descripcionBreve = "Entrada principal de la muralla con espectáculo nocturno de luz y sonido.",
            descripcionBreveEn = "Main entrance to the wall with nightly light and sound show.",
            descripcionCompleta = "La Puerta de Tierra es el único acceso que se conserva de las cuatro puertas originales de la muralla de Campeche. Construida en 1732, marcaba la entrada a la ciudad amurallada por tierra. Su arquitectura militar barroca incluye un puente levadizo (ya no funcional) y almenas defensivas. Hoy funciona como museo que explica la historia de las murallas y la época de la piratería en Campeche. Cada noche, a las 20:00 horas, se proyecta un espectáculo de luz y sonido que recrea los ataques piratas y la vida colonial. Las luces de colores iluminan la muralla mientras narradores cuentan historias de piratas como Diego el Mulato y Lorencillo. Es posible subir a la muralla y caminar sobre ella. El espectáculo es gratuito y muy popular entre turistas y locales.",
            descripcionCompletaEn = "The Land Gate is the only preserved access of the four original gates of the Campeche wall. Built in 1732, it marked the land entrance to the walled city. Its baroque military architecture includes a drawbridge (no longer functional) and defensive battlements. Today it functions as a museum explaining the history of the walls and the era of piracy in Campeche. Every night, at 8:00 PM, a light and sound show is projected that recreates pirate attacks and colonial life. Colored lights illuminate the wall while narrators tell stories of pirates like Diego el Mulato and Lorencillo. It is possible to climb the wall and walk on it. The show is free and very popular with tourists and locals.",
            imagenes = listOf(
                R.drawable.sitio_puerta_tierra_01,
                R.drawable.sitio_puerta_tierra_02
            ),
            municipioId = 1,
            latitud = 19.8486,
            longitud = -90.5186,
            horario = "Martes a domingo: 9:00-21:00. Espectáculo: 20:00",
            horarioEn = "Tuesday to Sunday: 9:00 AM - 9:00 PM. Show: 8:00 PM",
            costoEntrada = "Museo: $55 MXN. Espectáculo: Gratis",
            costoEntradaEn = "Museum: $55 MXN. Show: Free",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/DonysjSYEEdQU4mb8"
        ),
        Sitio(
            id = 7,
            nombre = "Catedral de la Inmaculada Concepción",
            nombreEn = "Cathedral of the Immaculate Conception",
            tipo = TipoSitio.IGLESIA,
            descripcionBreve = "Catedral barroca del siglo XVII, la más antigua de la península de Yucatán.",
            descripcionBreveEn = "17th century baroque cathedral, the oldest in the Yucatan Peninsula.",
            descripcionCompleta = "La Catedral de Campeche, dedicada a la Inmaculada Concepción, es la iglesia más antigua de la Península de Yucatán. Su construcción comenzó en 1540 y se completó en 1705, combinando estilos renacentista y barroco. La fachada principal presenta dos torres campanario y está construida con piedra caliza local. El interior alberga retablos dorados, pinturas coloniales y una pila bautismal del siglo XVI. Durante la época colonial fue refugio durante ataques piratas. Su ubicación frente al Parque Principal la convierte en el corazón social y religioso de la ciudad. Los domingos, después de misa, la plaza se llena de familias que disfrutan de nieves y paseos. La catedral se ilumina por la noche, creando una estampa romántica perfecta para fotografías.",
            descripcionCompletaEn = "The Cathedral of Campeche, dedicated to the Immaculate Conception, is the oldest church on the Yucatan Peninsula. Its construction began in 1540 and was completed in 1705, combining Renaissance and Baroque styles. The main facade has two bell towers and is built with local limestone. The interior houses gilded altarpieces, colonial paintings and a 16th century baptismal font. During colonial times it was a refuge during pirate attacks. Its location facing the Main Park makes it the social and religious heart of the city. On Sundays, after mass, the square fills with families enjoying ice cream and walks. The cathedral is illuminated at night, creating a perfect romantic picture for photographs.",
            imagenes = listOf(
                R.drawable.sitio_catedral_01,
                R.drawable.sitio_catedral_02
            ),
            municipioId = 1,
            latitud = 19.8456,
            longitud = -90.5243,
            horario = "Lunes a domingo: 7:00-12:00 y 17:00-20:00",
            horarioEn = "Monday to Sunday: 7:00 AM-12:00 PM and 5:00-8:00 PM",
            costoEntrada = "Gratis",
            costoEntradaEn = "Free",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/FaCTmBKEJ91mAGue7"
        ),
        Sitio(
            id = 8,
            nombre = "Malecón de Campeche",
            nombreEn = "Campeche Boardwalk",
            tipo = TipoSitio.CENTRO_HISTORICO,
            descripcionBreve = "Paseo costero de 3.5 km con vistas al Golfo. Ideal para caminar, correr y ver atardeceres.",
            descripcionBreveEn = "3.5 km coastal promenade with Gulf views. Ideal for walking, running and sunsets.",
            descripcionCompleta = "El Malecón de Campeche es uno de los paseos costeros más hermosos de México. Se extiende por 3.5 kilómetros a lo largo de la Avenida Ruiz Cortines, ofreciendo vistas ininterrumpidas del Golfo de México. Es el lugar favorito de los campechanos para hacer ejercicio, pasear en bicicleta o simplemente disfrutar de la brisa marina. Por las tardes, familias enteras se reúnen para ver los espectaculares atardeceres que pintan el cielo de naranja, rosa y violeta. El malecón cuenta con áreas infantiles, ciclopista, bancas y kioscos de comida. Los fines de semana hay vendedores de elotes, marquesitas y cocteleslde camarón. Es común ver pescadores locales y pelícanos que buscan su cena. Al caer la noche, las luces de la ciudad se reflejan en el agua creando un ambiente mágico.",
            descripcionCompletaEn = "The Campeche Boardwalk is one of the most beautiful coastal promenades in Mexico. It stretches for 3.5 kilometers along Ruiz Cortines Avenue, offering uninterrupted views of the Gulf of Mexico. It is the favorite place for Campechanos to exercise, bike ride or simply enjoy the sea breeze. In the afternoons, entire families gather to watch the spectacular sunsets that paint the sky orange, pink and violet. The boardwalk has children's areas, bike path, benches and food kiosks. On weekends there are vendors of corn, marquesitas and shrimp cocktails. It is common to see local fishermen and pelicans looking for their dinner. At nightfall, the city lights reflect on the water creating a magical atmosphere.",
            imagenes = listOf(
                R.drawable.sitio_malecon_01,
                R.drawable.sitio_malecon_02
            ),
            municipioId = 1,
            latitud = 19.8336,
            longitud = -90.5394,
            horario = "Abierto 24 horas",
            horarioEn = "Open 24 hours",
            costoEntrada = "Gratis",
            costoEntradaEn = "Free",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/hpzSccfgX1cPK9T29"
        ),
        Sitio(
            id = 9,
            nombre = "Hacienda Uayamón",
            nombreEn = "Uayamon Hacienda",
            tipo = TipoSitio.HACIENDA,
            descripcionBreve = "Hacienda henequenera del siglo XVII convertida en hotel boutique de lujo.",
            descripcionBreveEn = "17th century henequen hacienda converted into luxury boutique hotel.",
            descripcionCompleta = "La Hacienda Uayamón es una joya arquitectónica del siglo XVII que ha sido cuidadosamente restaurada y convertida en un hotel boutique de lujo. Durante la época colonial, fue una de las haciendas henequeneras más prósperas de Campeche, produciendo el 'oro verde' usado para hacer cuerdas y textiles. Los amplios jardines, la capilla original y la casa principal transportan a los visitantes al esplendor del porfiriato. Aunque funciona como hotel, se pueden hacer recorridos para conocer su historia y arquitectura. Las ruinas de la antigua fábrica de henequén, los arcos coloniales y la piscina tipo cenote son perfectos para fotografías. La hacienda está rodeada de selva, donde se pueden observar aves tropicales y monos aulladores. Es un destino ideal para bodas y eventos especiales.",
            descripcionCompletaEn = "Hacienda Uayamón is a 17th century architectural jewel that has been carefully restored and converted into a luxury boutique hotel. During colonial times, it was one of the most prosperous henequen haciendas in Campeche, producing the 'green gold' used to make ropes and textiles. The extensive gardens, original chapel and main house transport visitors to the splendor of the Porfiriate. Although it functions as a hotel, tours can be taken to learn about its history and architecture. The ruins of the old henequen factory, colonial arches and cenote-style pool are perfect for photos. The hacienda is surrounded by jungle, where you can observe tropical birds and howler monkeys. It is an ideal destination for weddings and special events.",
            imagenes = listOf(
                R.drawable.sitio_hacienda_uayamon_01,
                R.drawable.sitio_hacienda_uayamon_02
            ),
            municipioId = 1,
            latitud = 19.6833,
            longitud = -90.2167,
            horario = "Tours: 10:00-16:00 (previa reservación)",
            horarioEn = "Tours: 10:00 AM-4:00 PM (reservation required)",
            costoEntrada = "Tour: $200 MXN",
            costoEntradaEn = "Tour: $200 MXN",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/hYX11zGFWfBHKdZB9"
        ),
        Sitio(
            id = 10,
            nombre = "Isla de Jaina",
            nombreEn = "Jaina Island",
            tipo = TipoSitio.ZONA_ARQUEOLOGICA,
            descripcionBreve = "Antigua necrópolis maya. Famosa por sus figurillas de cerámica únicas.",
            descripcionBreveEn = "Ancient Mayan necropolis. Famous for its unique ceramic figurines.",
            descripcionCompleta = "La Isla de Jaina es uno de los sitios arqueológicos más enigmáticos de Campeche. Durante el periodo Clásico maya (300-900 d.C.), funcionó como necrópolis para la élite maya de la región. Se han encontrado más de 20,000 entierros acompañados de las famosas 'figurillas de Jaina', pequeñas esculturas de cerámica que representan nobles, guerreros, sacerdotes y dioses con asombroso detalle. Estas piezas son consideradas obras maestras del arte maya y se exhiben en museos de todo el mundo. La isla está rodeada de manglares y es santuario de aves acuáticas. Actualmente el acceso está restringido para proteger el sitio, pero las figurillas pueden admirarse en el Museo Arqueológico de Campeche. La isla ha sido declarada Zona Arqueológica Protegida por el INAH.",
            descripcionCompletaEn = "Jaina Island is one of the most enigmatic archaeological sites in Campeche. During the Classic Maya period (300-900 AD), it functioned as a necropolis for the Mayan elite of the region. More than 20,000 burials have been found accompanied by the famous 'Jaina figurines', small ceramic sculptures representing nobles, warriors, priests and gods with astonishing detail. These pieces are considered masterpieces of Mayan art and are exhibited in museums around the world. The island is surrounded by mangroves and is a sanctuary for water birds. Currently access is restricted to protect the site, but the figurines can be admired at the Archaeological Museum of Campeche. The island has been declared a Protected Archaeological Zone by INAH.",
            imagenes = listOf(
                R.drawable.sitio_isla_jaina_01,
                R.drawable.sitio_isla_jaina_02
            ),
            municipioId = 1,
            latitud = 20.2167,
            longitud = -90.4000,
            horario = "Acceso restringido (ver figurillas en museos)",
            horarioEn = "Restricted access (view figurines in museums)",
            costoEntrada = "No accesible al público",
            costoEntradaEn = "Not accessible to the public",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/G7uoL5n1JqeMpbrs8"
        ),
        Sitio(
            id = 11,
            nombre = "Grutas de Xtacumbilxunaan",
            nombreEn = "Xtacumbilxunaan Caves",
            tipo = TipoSitio.GRUTA,
            descripcionBreve = "Sistema de cavernas con estalactitas y estalagmitas. Leyendas mayas de la doncella escondida.",
            descripcionBreveEn = "Cave system with stalactites and stalagmites. Mayan legends of the hidden maiden.",
            descripcionCompleta = "Las Grutas de Xtacumbilxunaan, cuyo nombre maya significa 'mujer escondida', son un fascinante sistema de cavernas ubicado cerca de Hopelchén. La leyenda cuenta que una doncella maya se escondió en estas cuevas para escapar de un amor no deseado. Las cavernas se extienden por varios kilómetros bajo tierra, con galerías adornadas de formaciones rocosas milenarias: estalactitas, estalagmitas y columnas de calcita. El recorrido guiado dura aproximadamente una hora e incluye explicaciones sobre geología, fauna cavernícola (murciélagos frugívoros) y el uso ceremonial que los mayas dieron a estas grutas. La temperatura interior es fresca (20-22°C), un alivio del calor tropical exterior. Se requiere lámpara (proporcionada) y calzado cerrado. Los guías locales comparten historias y mitos que han pasado de generación en generación.",
            descripcionCompletaEn = "The Xtacumbilxunaan Caves, whose Mayan name means 'hidden woman', are a fascinating cave system located near Hopelchén. Legend has it that a Mayan maiden hid in these caves to escape unwanted love. The caverns extend for several kilometers underground, with galleries adorned with millenary rock formations: stalactites, stalagmites and calcite columns. The guided tour lasts approximately one hour and includes explanations about geology, cave fauna (fruit-eating bats) and the ceremonial use that the Mayans gave to these caves. The interior temperature is cool (20-22°C), a relief from the tropical heat outside. A lamp (provided) and closed-toe shoes are required. Local guides share stories and myths that have been passed down from generation to generation.",
            imagenes = listOf(
                R.drawable.sitio_grutas_xtacumbilxunaan_01,
                R.drawable.sitio_grutas_xtacumbilxunaan_02
            ),
            municipioId = 8,
            latitud = 19.8000,
            longitud = -89.7500,
            horario = "Lunes a domingo: 9:00-17:00",
            horarioEn = "Monday to Sunday: 9:00 AM - 5:00 PM",
            costoEntrada = "$50 MXN (incluye guía)",
            costoEntradaEn = "$50 MXN (includes guide)",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/Vm3zPaZGvcnexDfr5"
        ),
        Sitio(
            id = 12,
            nombre = "Reserva de la Biosfera de Calakmul",
            nombreEn = "Calakmul Biosphere Reserve",
            tipo = TipoSitio.RESERVA_NATURAL,
            descripcionBreve = "Segunda selva tropical más grande de América. Patrimonio Mixto UNESCO. Hogar de jaguares.",
            descripcionBreveEn = "Second largest tropical rainforest in America. UNESCO Mixed Heritage. Home to jaguars.",
            descripcionCompleta = "La Reserva de la Biosfera de Calakmul es un tesoro natural de más de 700,000 hectáreas de selva tropical. Es la segunda mayor extensión de bosque tropical en América, después del Amazonas. Fue declarada Patrimonio Mixto de la Humanidad por UNESCO en 2002 (natural) y 2014 (cultural). Alberga más de 350 especies de aves, 95 de mamíferos (incluyendo los cinco felinos americanos: jaguar, puma, ocelote, margay y jaguarundi), 50 de reptiles y miles de plantas. Los caminos que llevan a la zona arqueológica atraviesan la selva, donde es común avistar monos araña, tucanes, pavos ocelados y, con suerte, jaguares al amanecer. Existen cabañas eco-turísticas en Xpujil para hospedarse. La conservación de esta área es crucial para el corredor biológico mesoamericano. Se recomienda contratar guías certificados para avistamiento de fauna.",
            descripcionCompletaEn = "The Calakmul Biosphere Reserve is a natural treasure of more than 700,000 hectares of tropical rainforest. It is the second largest expanse of tropical forest in America, after the Amazon. It was declared a Mixed World Heritage Site by UNESCO in 2002 (natural) and 2014 (cultural). It is home to more than 350 species of birds, 95 mammals (including the five American felines: jaguar, puma, ocelot, margay and jaguarundi), 50 reptiles and thousands of plants. The roads leading to the archaeological zone cross the jungle, where it is common to spot spider monkeys, toucans, ocellated turkeys and, with luck, jaguars at dawn. There are eco-tourism cabins in Xpujil for lodging. Conservation of this area is crucial for the Mesoamerican biological corridor. It is recommended to hire certified guides for wildlife viewing.",
            imagenes = listOf(
                R.drawable.sitio_reserva_calakmul_01,
                R.drawable.sitio_reserva_calakmul_02,
                R.drawable.sitio_reserva_calakmul_03
            ),
            municipioId = 3,
            latitud = 18.3333,
            longitud = -89.6667,
            horario = "Abierto 24 horas (centro de visitantes: 8:00-17:00)",
            horarioEn = "Open 24 hours (visitor center: 8:00 AM - 5:00 PM)",
            costoEntrada = "Entrada a reserva: $51 MXN",
            costoEntradaEn = "Reserve entrance: $51 MXN",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/yd714kTo1hypBiC17"
        ),
        Sitio(
            id = 13,
            nombre = "Palizada",
            nombreEn = "Palizada",
            tipo = TipoSitio.PUEBLO_MAGICO,
            descripcionBreve = "Pueblo Mágico a orillas del río. Arquitectura caribeña colorida y tranquilidad absoluta.",
            descripcionBreveEn = "Magical Town on the river. Colorful Caribbean architecture and absolute tranquility.",
            descripcionCompleta = "Palizada es un encantador Pueblo Mágico ubicado a orillas del río del mismo nombre. Sus calles empedradas, casas de madera con balcones y colores pastel le dan un aire caribeño único en México. Fundado en el siglo XVII como puerto fluvial, conserva su ambiente tranquilo y nostálgico. El río Palizada es navegable y ofrece paseos en lancha entre manglares donde habitan cocodrilos, garzas y martines pescadores. La Plaza Principal, con su kiosco morisco, es el corazón del pueblo. La Iglesia de San Joaquín, del siglo XVIII, y el Museo Histórico valen la pena visitar. Los domingos, las familias se reúnen en la plaza para bailar danzón. Es el lugar perfecto para desconectar del mundo moderno, disfrutar de la naturaleza y saborear el pescado fresco del río. Palizada fue escenario de la película 'El Crimen del Padre Amaro'.",
            descripcionCompletaEn = "Palizada is a charming Magical Town located on the banks of the river of the same name. Its cobblestone streets, wooden houses with balconies and pastel colors give it a unique Caribbean air in Mexico. Founded in the 17th century as a river port, it retains its quiet and nostalgic atmosphere. The Palizada River is navigable and offers boat rides through mangroves where crocodiles, herons and kingfishers live. The Main Plaza, with its Moorish kiosk, is the heart of the town. The Church of San Joaquin, from the 18th century, and the Historical Museum are worth visiting. On Sundays, families gather in the square to dance danzón. It is the perfect place to disconnect from the modern world, enjoy nature and savor fresh river fish. Palizada was the setting for the movie 'The Crime of Father Amaro'.",
            imagenes = listOf(
                R.drawable.sitio_palizada_01,
                R.drawable.sitio_palizada_02,
                R.drawable.sitio_palizada_03
            ),
            municipioId = 9,
            latitud = 18.2544,
            longitud = -92.0897,
            horario = "Pueblo: siempre abierto. Paseos en lancha: 9:00-17:00",
            horarioEn = "Town: always open. Boat tours: 9:00 AM - 5:00 PM",
            costoEntrada = "Gratis (paseos en lancha: $150-300 MXN)",
            costoEntradaEn = "Free (boat tours: $150-300 MXN)",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/Brq2LwdrtDoHB5rk8"
        ),
        Sitio(
            id = 14,
            nombre = "Isla Aguada",
            nombreEn = "Isla Aguada",
            tipo = TipoSitio.PLAYA,
            descripcionBreve = "Pueblo pesquero entre el Golfo y la Laguna de Términos. Playa virgen y mariscos frescos.",
            descripcionBreveEn = "Fishing village between the Gulf and Laguna de Términos. Virgin beach and fresh seafood.",
            descripcionCompleta = "Isla Aguada es un pintoresco pueblo pesquero ubicado en una estrecha franja de tierra entre el Golfo de México y la Laguna de Términos. Esta ubicación única le da acceso a playas de arena blanca por un lado y aguas tranquilas de laguna por el otro. Es famosa por su pesca deportiva de róbalo, sábalo y sierra. El pueblo conserva su esencia auténtica con lanchas de pescadores, redes secándose al sol y palafitos. La playa de Xicalango, cercana, es prácticamente virgen y perfecta para largas caminatas. Los restaurantes del malecón sirven mariscos ultra frescos: camarones, pulpo, jaiba y pescado recién capturado. El faro es un ícono del pueblo y ofrece vistas panorámicas. Isla Aguada es punto de partida para tours de avistamiento de delfines y visitas a manglares. Es un destino ideal para quienes buscan autenticidad y contacto con la naturaleza.",
            descripcionCompletaEn = "Isla Aguada is a picturesque fishing village located on a narrow strip of land between the Gulf of Mexico and Laguna de Términos. This unique location gives it access to white sand beaches on one side and calm lagoon waters on the other. It is famous for sport fishing for snook, tarpon and sierra. The town retains its authentic essence with fishing boats, nets drying in the sun and stilts. Xicalango beach, nearby, is practically virgin and perfect for long walks. The restaurants on the boardwalk serve ultra-fresh seafood: shrimp, octopus, crab and freshly caught fish. The lighthouse is an icon of the town and offers panoramic views. Isla Aguada is a starting point for dolphin watching tours and visits to mangroves. It is an ideal destination for those seeking authenticity and contact with nature.",
            imagenes = listOf(
                R.drawable.sitio_isla_aguada_01,
                R.drawable.sitio_isla_aguada_02,
                R.drawable.sitio_isla_aguada_03
            ),
            municipioId = 2,
            latitud = 18.7667,
            longitud = -91.5333,
            horario = "Abierto 24 horas",
            horarioEn = "Open 24 hours",
            costoEntrada = "Gratis",
            costoEntradaEn = "Free",
            patrimonio = false,
            googleMapsUrl = "https://maps.app.goo.gl/mDBN9titRiqw8dn69"
        ),
        Sitio(
            id = 15,
            nombre = "Reserva de Los Petenes",
            nombreEn = "Los Petenes Reserve",
            tipo = TipoSitio.RESERVA_NATURAL,
            descripcionBreve = "Humedales con manglares y cenotes de agua dulce. Ecosistema único en el mundo.",
            descripcionBreveEn = "Wetlands with mangroves and freshwater cenotes. Unique ecosystem in the world.",
            descripcionCompleta = "La Reserva de la Biosfera Los Petenes es un ecosistema único en el mundo, donde el agua dulce de cenotes subterráneos emerge en medio de los manglares salados del Golfo. Los 'petenes' son islas de vegetación de agua dulce rodeadas de manglar, creando un fenómeno ecológico extraordinario. La reserva tiene 282,000 hectáreas y fue declarada Patrimonio de la Humanidad por UNESCO en 2004 como parte del Sistema de Reservas de la Biosfera de la Región de Calakmul. Es hogar de flamencos rosados, cocodrilos, manatíes, jaguares y más de 200 especies de aves migratorias. Los tours en kayak permiten navegar entre manglares y descubrir cenotes escondidos. Los petenes también fueron usados por antiguos mayas para obtener agua dulce. Es un paraíso para ecoturistas, fotógrafos de naturaleza y amantes del birdwatching. Se requiere guía autorizado para visitarla.",
            descripcionCompletaEn = "Los Petenes Biosphere Reserve is a unique ecosystem in the world, where fresh water from underground cenotes emerges in the middle of the salty mangroves of the Gulf. The 'petenes' are islands of freshwater vegetation surrounded by mangrove, creating an extraordinary ecological phenomenon. The reserve has 282,000 hectares and was declared a World Heritage Site by UNESCO in 2004 as part of the Calakmul Region Biosphere Reserve System. It is home to pink flamingos, crocodiles, manatees, jaguars and more than 200 species of migratory birds. Kayak tours allow you to navigate through mangroves and discover hidden cenotes. The petenes were also used by ancient Mayans to obtain fresh water. It is a paradise for ecotourists, nature photographers and birdwatching lovers. An authorized guide is required to visit it.",
            imagenes = listOf(
                R.drawable.sitio_reserva_petenes_01,
                R.drawable.sitio_reserva_petenes_02,
                R.drawable.sitio_reserva_petenes_03
            ),
            municipioId = 1,
            latitud = 20.4167,
            longitud = -90.4167,
            horario = "Tours: 7:00-17:00 (previa reservación)",
            horarioEn = "Tours: 7:00 AM - 5:00 PM (reservation required)",
            costoEntrada = "Tour: $400-800 MXN",
            costoEntradaEn = "Tour: $400-800 MXN",
            patrimonio = true,
            googleMapsUrl = "https://maps.app.goo.gl/nXz2JaEa1UQmuQAD9"
        )
    )

    fun getAllSitios(): List<Sitio> = sitios

    fun getSitioById(id: Int): Sitio? = sitios.find { it.id == id }

    fun getSitiosByMunicipio(municipioId: Int): List<Sitio> =
        sitios.filter { it.municipioId == municipioId }

    fun getSitiosByTipo(tipo: TipoSitio): List<Sitio> =
        sitios.filter { it.tipo == tipo }

    fun getSitiosPatrimonio(): List<Sitio> =
        sitios.filter { it.patrimonio }
}
