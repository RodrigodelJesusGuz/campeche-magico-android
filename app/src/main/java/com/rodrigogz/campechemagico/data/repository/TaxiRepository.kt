package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.data.model.AppTransporte
import com.rodrigogz.campechemagico.data.model.SitioTaxi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class TaxiRepository {
    private val sitiosTaxi = listOf(
        SitioTaxi(
            id = 1,
            municipio = "Campeche",
            municipioEn = "Campeche",
            nombre = "Sitio Centro Histórico",
            nombreEn = "Historic Center Stand",
            telefono = "981-816-2020",
            ubicacion = "Plaza Principal, Centro Histórico",
            ubicacionEn = "Main Square, Historic Center"
        ),
        SitioTaxi(
            id = 2,
            municipio = "Campeche",
            municipioEn = "Campeche",
            nombre = "Radio Taxi Campeche",
            nombreEn = "Campeche Radio Taxi",
            telefono = "981-816-6666",
            ubicacion = "Servicio 24 horas",
            ubicacionEn = "24-hour service"
        ),
        SitioTaxi(
            id = 3,
            municipio = "Ciudad del Carmen",
            municipioEn = "Ciudad del Carmen",
            nombre = "Sitio Zócalo",
            nombreEn = "Zócalo Stand",
            telefono = "938-382-0505",
            ubicacion = "Parque Zaragoza",
            ubicacionEn = "Zaragoza Park"
        ),
        SitioTaxi(
            id = 4,
            municipio = "Ciudad del Carmen",
            municipioEn = "Ciudad del Carmen",
            nombre = "Radio Taxi Carmen",
            nombreEn = "Carmen Radio Taxi",
            telefono = "938-382-7777",
            ubicacion = "Servicio a toda la isla",
            ubicacionEn = "Service to the whole island"
        ),
        SitioTaxi(
            id = 5,
            municipio = "Champotón",
            municipioEn = "Champotón",
            nombre = "Sitio Champotón",
            nombreEn = "Champotón Stand",
            telefono = "982-828-0123",
            ubicacion = "Plaza central",
            ubicacionEn = "Central square"
        ),
        SitioTaxi(
            id = 6,
            municipio = "Escárcega",
            municipioEn = "Escárcega",
            nombre = "Sitio Escárcega",
            nombreEn = "Escárcega Stand",
            telefono = "982-824-0456",
            ubicacion = "Terminal de autobuses",
            ubicacionEn = "Bus terminal"
        )
    )

    private val appsTransporte = listOf(
        AppTransporte(
            id = 1,
            nombre = "Uber",
            descripcion = "Disponible en Campeche capital y Ciudad del Carmen",
            descripcionEn = "Available in Campeche city and Ciudad del Carmen",
            disponibleEn = "Campeche, Ciudad del Carmen",
            disponibleEnEn = "Campeche, Ciudad del Carmen"
        ),
        AppTransporte(
            id = 2,
            nombre = "DiDi",
            descripcion = "Servicio en expansión en las principales ciudades",
            descripcionEn = "Expanding service in major cities",
            disponibleEn = "Campeche capital",
            disponibleEnEn = "Campeche city"
        ),
        AppTransporte(
            id = 3,
            nombre = "InDriver",
            descripcion = "Opción de negociar tarifa directamente con el conductor",
            descripcionEn = "Option to negotiate fare directly with driver",
            disponibleEn = "Campeche, Ciudad del Carmen",
            disponibleEnEn = "Campeche, Ciudad del Carmen"
        )
    )

    fun getSitiosTaxi(): Flow<List<SitioTaxi>> = flowOf(sitiosTaxi)

    fun getAppsTransporte(): Flow<List<AppTransporte>> = flowOf(appsTransporte)

    fun getSitiosByMunicipio(municipio: String): Flow<List<SitioTaxi>> =
        flowOf(sitiosTaxi.filter { it.municipio.contains(municipio, ignoreCase = true) })
}
