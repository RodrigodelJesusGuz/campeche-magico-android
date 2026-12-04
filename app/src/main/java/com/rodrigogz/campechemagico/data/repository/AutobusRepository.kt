package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.data.model.LineaAutobus
import com.rodrigogz.campechemagico.data.model.RutaAutobus
import com.rodrigogz.campechemagico.data.model.TerminalAutobuses
import com.rodrigogz.campechemagico.data.model.TipoServicioAutobus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class AutobusRepository {
    private val terminales = listOf(
        TerminalAutobuses(
            id = 1,
            nombre = "Terminal ADO Campeche",
            nombreEn = "ADO Campeche Terminal",
            municipio = "Campeche",
            municipioEn = "Campeche",
            direccion = "Av. Gobernadores #289, Col. Área Ah, San Francisco de Campeche",
            direccionEn = "Av. Gobernadores #289, Col. Área Ah, San Francisco de Campeche",
            telefono = "981-811-9910",
            latitud = 19.8301,
            longitud = -90.5349,
            googleMapsUrl = "https://maps.app.goo.gl/oZZjqyANf9LNy89n8"
        ),
        TerminalAutobuses(
            id = 2,
            nombre = "Terminal ADO Ciudad del Carmen",
            nombreEn = "ADO Ciudad del Carmen Terminal",
            municipio = "Ciudad del Carmen",
            municipioEn = "Ciudad del Carmen",
            direccion = "Calle 31 esquina con Calle 56, Col. Centro",
            direccionEn = "Calle 31 corner with Calle 56, Downtown",
            telefono = "938-382-2987",
            latitud = 18.6447,
            longitud = -91.8286,
            googleMapsUrl = "https://maps.app.goo.gl/g1ZNrjdvSPzBsJvy6"
        ),
        TerminalAutobuses(
            id = 3,
            nombre = "Terminal Champotón",
            nombreEn = "Champotón Terminal",
            municipio = "Champotón",
            municipioEn = "Champotón",
            direccion = "Calle 30 s/n, Centro",
            direccionEn = "Calle 30 s/n, Downtown",
            telefono = "982-828-0089",
            latitud = 19.3500,
            longitud = -90.7167,
            googleMapsUrl = "https://maps.app.goo.gl/6fJLDdcAPNUrC4tj8"
        )
    )

    private val lineas = listOf(
        LineaAutobus(
            id = 1,
            nombre = "ADO",
            descripcion = "Primera clase con rutas a toda la península y sureste",
            descripcionEn = "First class with routes throughout the peninsula and southeast",
            sitioWeb = "https://www.ado.com.mx",
            tipoServicio = TipoServicioAutobus.PRIMERA_CLASE
        ),
        LineaAutobus(
            id = 2,
            nombre = "AU (Autobuses Unidos)",
            descripcion = "Servicio de segunda clase con rutas regionales",
            descripcionEn = "Second class service with regional routes",
            sitioWeb = null,
            tipoServicio = TipoServicioAutobus.SEGUNDA_CLASE
        ),
        LineaAutobus(
            id = 3,
            nombre = "Sur",
            descripcion = "Rutas locales entre municipios de Campeche",
            descripcionEn = "Local routes between Campeche municipalities",
            sitioWeb = null,
            tipoServicio = TipoServicioAutobus.LOCAL
        ),
        LineaAutobus(
            id = 4,
            nombre = "ADO GL",
            descripcion = "Servicio ejecutivo de lujo con asientos reclinables",
            descripcionEn = "Executive luxury service with reclining seats",
            sitioWeb = "https://www.ado.com.mx",
            tipoServicio = TipoServicioAutobus.EJECUTIVO
        )
    )

    private val rutas = listOf(
        RutaAutobus(
            id = 1,
            origen = "Campeche",
            destino = "Mérida",
            duracionAprox = "2.5 hrs aprox.",
            duracionAproxEn = "approx. 2.5 hrs"
        ),
        RutaAutobus(
            id = 2,
            origen = "Campeche",
            destino = "Ciudad del Carmen",
            duracionAprox = "3 hrs aprox.",
            duracionAproxEn = "approx. 3 hrs"
        ),
        RutaAutobus(
            id = 3,
            origen = "Campeche",
            destino = "Villahermosa",
            duracionAprox = "6 hrs aprox.",
            duracionAproxEn = "approx. 6 hrs"
        ),
        RutaAutobus(
            id = 4,
            origen = "Campeche",
            destino = "Cancún",
            duracionAprox = "6-7 hrs aprox.",
            duracionAproxEn = "approx. 6-7 hrs"
        ),
        RutaAutobus(
            id = 5,
            origen = "Campeche",
            destino = "Chetumal",
            duracionAprox = "7-8 hrs aprox.",
            duracionAproxEn = "approx. 7-8 hrs"
        ),
        RutaAutobus(
            id = 6,
            origen = "Campeche",
            destino = "Palenque",
            duracionAprox = "5-6 hrs aprox.",
            duracionAproxEn = "approx. 5-6 hrs"
        )
    )

    fun getTerminales(): Flow<List<TerminalAutobuses>> = flowOf(terminales)

    fun getLineas(): Flow<List<LineaAutobus>> = flowOf(lineas)

    fun getRutas(): Flow<List<RutaAutobus>> = flowOf(rutas)

    fun getTerminalById(id: Int): TerminalAutobuses? = terminales.find { it.id == id }
}
