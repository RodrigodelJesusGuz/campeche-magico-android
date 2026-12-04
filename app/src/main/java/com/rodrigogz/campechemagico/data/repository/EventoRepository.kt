package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Evento

class EventoRepository {

    private val eventos = listOf(
        Evento(
            id = 1,
            nombre = "Pistas de hielo en Campeche y Carmen",
            nombreEn = "Ice Rinks in Campeche and Carmen",
            descripcion = "Prepárate para vivir las Posadas del Jaguar sobre Hielo: risas, música, pista de hielo y momentos únicos para compartir en familia ⛸️🎄. Del 9 de diciembre al 6 de enero, ven y disfruta de este evento totalmente gratuito en Campeche y Carmen. ¡Trae tus ganas de divertirte… nosotros ponemos el hielo!",
            descripcionEn = "Get ready to experience the Jaguar Posadas on Ice: laughter, music, ice rink and unique moments to share with family ⛸️🎄. From December 9 to January 6, come and enjoy this completely free event in Campeche and Carmen. Bring your desire to have fun... we provide the ice!",
            fecha = "Hoy",
            imagenRes = R.drawable.posada_del_jaguar,
            lugar = "Campeche y Carmen",
            lugarEn = "Campeche and Carmen",
            municipioId = 1,
            isDestacado = true,
            enVivo = true
        ),
        Evento(
            id = 2,
            nombre = "Feria de Champotón",
            nombreEn = "Champoton Fair",
            descripcion = "Feria tradicional con juegos mecánicos, bailes populares, corridas de toros y muestras gastronómicas. Dos semanas de diversión.",
            descripcionEn = "Traditional fair with mechanical games, popular dances, bullfights and gastronomic samples. Two weeks of fun.",
            fecha = "Dic 1 - Dic 15, 2025",
            imagenRes = R.drawable.evento_feria_champoton,
            lugar = "Centro de Champotón",
            lugarEn = "Champoton Center",
            municipioId = 5
        ),
        Evento(
            id = 3,
            nombre = "Festival del Camarón",
            nombreEn = "Shrimp Festival",
            descripcion = "Celebración gastronómica del camarón fresco con cocineros locales. Degustaciones, concursos de cocina y música tropical en vivo.",
            descripcionEn = "Gastronomic celebration of fresh shrimp with local chefs. Tastings, cooking contests and live tropical music.",
            fecha = "Ene 15 - Ene 18, 2026",
            imagenRes = R.drawable.evento_festival_camaron,
            lugar = "Malecón de Ciudad del Carmen",
            lugarEn = "Ciudad del Carmen Boardwalk",
            municipioId = 2
        ),
        Evento(
            id = 4,
            nombre = "Carnaval de Campeche",
            nombreEn = "Campeche Carnival",
            descripcion = "Uno de los carnavales más antiguos de México. Desfiles, comparsas, música en vivo y eventos culturales durante una semana completa.",
            descripcionEn = "One of the oldest carnivals in Mexico. Parades, troupes, live music and cultural events for a full week.",
            fecha = "Feb 23 - Mar 3, 2026",
            imagenRes = R.drawable.evento_carnaval,
            lugar = "Centro Histórico",
            lugarEn = "Historic Center",
            municipioId = 1,
            isDestacado = true
        ),
        Evento(
            id = 5,
            nombre = "Paseo de la Virgen del Carmen",
            nombreEn = "Our Lady of Carmen Procession",
            descripcion = "Tradicional procesión marítima en honor a la Virgen del Carmen, patrona de los pescadores. Cientos de embarcaciones decoradas acompañan a la virgen en un recorrido por la laguna de Términos.",
            descripcionEn = "Traditional maritime procession in honor of Our Lady of Carmen, patron saint of fishermen. Hundreds of decorated boats accompany the virgin on a tour of the Términos lagoon.",
            fecha = "Jul 19, 2026",
            imagenRes = R.drawable.evento_paseo_virgen_carmen,
            lugar = "Laguna de Términos, Ciudad del Carmen",
            lugarEn = "Términos Lagoon, Ciudad del Carmen",
            municipioId = 2,
            isDestacado = true
        ),
        Evento(
            id = 6,
            nombre = "Semana Santa en Palizada",
            nombreEn = "Holy Week in Palizada",
            descripcion = "Procesiones religiosas por el río Palizada con embarcaciones adornadas. Representaciones de la Pasión de Cristo y eventos culturales.",
            descripcionEn = "Religious processions along the Palizada River with decorated boats. Representations of the Passion of Christ and cultural events.",
            fecha = "Abr 5 - Abr 12, 2026",
            imagenRes = R.drawable.evento_semana_santa_palizada,
            lugar = "Río Palizada",
            lugarEn = "Palizada River",
            municipioId = 9
        ),
        Evento(
            id = 7,
            nombre = "Día de Muertos en Pomuch",
            nombreEn = "Day of the Dead in Pomuch",
            descripcion = "Tradición única donde las familias limpian los huesos de sus difuntos. Patrimonio cultural inmaterial con altares espectaculares.",
            descripcionEn = "Unique tradition where families clean the bones of their deceased. Intangible cultural heritage with spectacular altars.",
            fecha = "Nov 1 - Nov 2, 2026",
            imagenRes = R.drawable.evento_dia_muertos_pomuch,
            lugar = "Pomuch, Hecelchakán",
            lugarEn = "Pomuch, Hecelchakan",
            municipioId = 7,
            isDestacado = true
        )
    )

    fun getAllEventos(): List<Evento> = eventos

    fun getUpcomingEventos(limit: Int = 5): List<Evento> = eventos.take(limit)

    fun getEventosByMunicipio(municipioId: Int): List<Evento> =
        eventos.filter { it.municipioId == municipioId }
}
