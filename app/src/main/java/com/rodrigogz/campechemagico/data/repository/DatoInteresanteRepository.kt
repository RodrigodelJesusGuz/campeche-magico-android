package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.data.model.DatoInteresante
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class DatoInteresanteRepository {
    private val datosInteresantes = listOf(
        DatoInteresante(
            id = 1,
            titulo = "Patrimonio de la Humanidad",
            tituloEn = "World Heritage Site",
            dato = "El Centro Histórico de Campeche fue declarado Patrimonio de la Humanidad por la UNESCO en 1999",
            datoEn = "The Historic Center of Campeche was declared a World Heritage Site by UNESCO in 1999",
            icono = "public"
        ),
        DatoInteresante(
            id = 2,
            titulo = "Sistema de Fortificación",
            tituloEn = "Fortification System",
            dato = "Campeche es la única ciudad amurallada de México, con 8 baluartes y 4 puertas originales del siglo XVII",
            datoEn = "Campeche is the only walled city in Mexico, with 8 bastions and 4 original gates from the 17th century",
            icono = "castle"
        ),
        DatoInteresante(
            id = 3,
            titulo = "Biodiversidad Marina",
            tituloEn = "Marine Biodiversity",
            dato = "Campeche alberga la segunda barrera de coral más grande del mundo",
            datoEn = "Campeche is home to the second largest coral reef in the world",
            icono = "waves"
        ),
        DatoInteresante(
            id = 4,
            titulo = "Zona Arqueológica",
            tituloEn = "Archaeological Zone",
            dato = "Calakmul es uno de los sitios mayas más importantes, con más de 6,000 estructuras antiguas",
            datoEn = "Calakmul is one of the most important Mayan sites, with more than 6,000 ancient structures",
            icono = "temple"
        ),
        DatoInteresante(
            id = 5,
            titulo = "Casas de Colores",
            tituloEn = "Colorful Houses",
            dato = "Las casas coloniales están pintadas en colores pastel por ley para preservar el carácter histórico",
            datoEn = "Colonial houses are painted in pastel colors by law to preserve the historic character",
            icono = "palette"
        ),
        DatoInteresante(
            id = 6,
            titulo = "Producción de Petróleo",
            tituloEn = "Oil Production",
            dato = "Campeche es el principal productor de petróleo de México, aportando el 70% de la producción nacional",
            datoEn = "Campeche is Mexico's main oil producer, contributing 70% of national production",
            icono = "oil_barrel"
        ),
        DatoInteresante(
            id = 7,
            titulo = "Piratería Histórica",
            tituloEn = "Historical Piracy",
            dato = "En el siglo XVII, Campeche fue atacada más de 50 veces por piratas, lo que motivó la construcción de sus murallas",
            datoEn = "In the 17th century, Campeche was attacked more than 50 times by pirates, which motivated the construction of its walls",
            icono = "sailing"
        ),
        DatoInteresante(
            id = 8,
            titulo = "Reserva de la Biosfera",
            tituloEn = "Biosphere Reserve",
            dato = "La Reserva de la Biosfera de Calakmul es la más grande de México con 723,185 hectáreas de selva tropical",
            datoEn = "The Calakmul Biosphere Reserve is the largest in Mexico with 723,185 hectares of tropical jungle",
            icono = "forest"
        ),
        DatoInteresante(
            id = 9,
            titulo = "Tren Maya",
            tituloEn = "Mayan Train",
            dato = "El Tren Maya conecta Campeche con 7 estaciones, facilitando el acceso a zonas arqueológicas como Edzná y Calakmul",
            datoEn = "The Mayan Train connects Campeche with 7 stations, facilitating access to archaeological sites like Edzná and Calakmul",
            icono = "train"
        ),
        DatoInteresante(
            id = 10,
            titulo = "Gastronomía Única",
            tituloEn = "Unique Gastronomy",
            dato = "El Pan de Cazón es el platillo más emblemático de Campeche, creado en el siglo XIX",
            datoEn = "Pan de Cazón is the most emblematic dish of Campeche, created in the 19th century",
            icono = "restaurant"
        ),
        DatoInteresante(
            id = 11,
            titulo = "Origen del Nombre",
            tituloEn = "Origin of the Name",
            dato = "El nombre 'Campeche' proviene del maya 'Ah Kim Pech' que significa 'lugar de serpientes y garrapatas'",
            datoEn = "The name 'Campeche' comes from the Mayan 'Ah Kim Pech' which means 'place of snakes and ticks'",
            icono = "translate"
        ),
        DatoInteresante(
            id = 12,
            titulo = "Palo de Tinte",
            tituloEn = "Logwood",
            dato = "Durante la colonia, el palo de tinte (árbol de Campeche) era tan valioso como el oro para producir tintes",
            datoEn = "During colonial times, logwood (Campeche tree) was as valuable as gold for producing dyes",
            icono = "eco"
        )
    )

    fun getDatosInteresantes(): Flow<List<DatoInteresante>> = flowOf(datosInteresantes)

    fun getDatoAleatorio(): DatoInteresante {
        return datosInteresantes.random()
    }
}
