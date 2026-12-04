package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.data.model.Transporte
import com.rodrigogz.campechemagico.data.model.TipoTransporte
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class TransporteRepository {
    fun getTransportes(): Flow<List<Transporte>> = flowOf(transportes)

    fun getTransporteById(id: Int): Transporte? = transportes.find { it.id == id }

    private val transportes = listOf(
        Transporte(
            id = 1,
            tipo = TipoTransporte.AUTOBUS,
            nombre = "ADO - Autobuses de Oriente",
            nombreEn = "ADO - Eastern Buses",
            descripcion = "Servicio de autobuses de primera clase con rutas a Mérida, Ciudad del Carmen, Villahermosa, Cancún y otras ciudades de la península. Terminal en Av. Gobernadores.",
            descripcionEn = "First class bus service with routes to Merida, Ciudad del Carmen, Villahermosa, Cancun and other cities in the peninsula. Terminal on Av. Gobernadores.",
            costo = "$150 - $800 MXN según destino",
            horarios = "Salidas cada 1-2 horas, 5:00 - 23:00",
            telefono = "981-816-2802",
            sitioWeb = "www.ado.com.mx",
            recomendaciones = "Reservar con anticipación en temporada alta. Los autobuses tienen aire acondicionado, WiFi y sanitarios."
        ),
        Transporte(
            id = 2,
            tipo = TipoTransporte.TAXI,
            nombre = "Taxis Campeche",
            nombreEn = "Campeche Taxis",
            descripcion = "Servicio de taxi regulado en la ciudad. Tarifas fijas por zona. Disponibles en sitios oficiales y por aplicación móvil.",
            descripcionEn = "Regulated taxi service in the city. Fixed rates per zone. Available at official stands and mobile app.",
            costo = "$30 - $150 MXN en la ciudad",
            horarios = "24/7",
            telefono = "981-816-6666",
            recomendaciones = "Usar solo taxis de sitios autorizados o apps oficiales. Acordar tarifa antes de subir. Propina 10% sugerida."
        ),
        Transporte(
            id = 3,
            tipo = TipoTransporte.COLECTIVO,
            nombre = "Combis y Colectivos Urbanos",
            nombreEn = "Vans and Urban Shared Transport",
            descripcion = "Servicio de transporte público compartido que recorre las principales avenidas de Campeche. Económico y frecuente.",
            descripcionEn = "Shared public transport service covering main avenues in Campeche. Economical and frequent.",
            costo = "$8 - $12 MXN",
            horarios = "6:00 - 22:00",
            recomendaciones = "Llevar cambio exacto. Las rutas principales pasan cada 10-15 minutos. Preguntar al conductor el destino."
        ),
        Transporte(
            id = 4,
            tipo = TipoTransporte.BICICLETA,
            nombre = "BiciCampeche - Bicicletas Públicas",
            nombreEn = "BiciCampeche - Public Bicycles",
            descripcion = "Sistema de bicicletas públicas gratuitas para recorrer el centro histórico. Estaciones en puntos turísticos principales.",
            descripcionEn = "Free public bicycle system to tour the historic center. Stations at main tourist spots.",
            costo = "Gratuito (depósito reembolsable)",
            horarios = "7:00 - 21:00",
            sitioWeb = "bicicampeche.com",
            recomendaciones = "Llevar identificación oficial. Máximo 2 horas por préstamo. Ideal para recorrer el malecón y centro histórico."
        ),
        Transporte(
            id = 5,
            tipo = TipoTransporte.FERRY,
            nombre = "Ferry Lerma - Isla del Carmen",
            nombreEn = "Lerma Ferry - Carmen Island",
            descripcion = "Servicio de ferry que conecta Ciudad del Carmen con el continente. Transporta vehículos y pasajeros.",
            descripcionEn = "Ferry service connecting Ciudad del Carmen with the mainland. Transports vehicles and passengers.",
            costo = "$25 MXN peatón, $180 MXN auto",
            horarios = "Salidas cada 30 min, 6:00 - 22:00",
            telefono = "938-382-1055",
            recomendaciones = "Llegar 20 min antes. En temporada alta puede haber fila. Duración del trayecto: 15 minutos."
        ),
        Transporte(
            id = 6,
            tipo = TipoTransporte.RENTA_AUTO,
            nombre = "Renta de Autos",
            nombreEn = "Car Rental",
            descripcion = "Servicios de renta de autos en aeropuerto y centro de la ciudad. Hertz, Europcar, Budget y locales disponibles.",
            descripcionEn = "Car rental services at airport and city center. Hertz, Europcar, Budget and local companies available.",
            costo = "$400 - $1,200 MXN por día",
            horarios = "Aeropuerto: 24/7 | Ciudad: 8:00 - 20:00",
            telefono = "981-816-2233",
            recomendaciones = "Reservar en línea para mejores tarifas. Verificar seguro incluido. Gasolineras abundantes en la ciudad."
        ),
        Transporte(
            id = 7,
            tipo = TipoTransporte.AUTOBUS,
            nombre = "Tranvía Turístico",
            nombreEn = "Tourist Trolley",
            descripcion = "Recorrido guiado en tranvía por el centro histórico con paradas en principales atractivos. Guía bilingüe incluido.",
            descripcionEn = "Guided trolley tour through the historic center with stops at main attractions. Bilingual guide included.",
            costo = "$120 MXN adultos, $60 MXN niños",
            horarios = "Salidas: 9:00, 12:00, 17:00, 20:00",
            telefono = "981-127-3989",
            recomendaciones = "Comprar boleto en oficina de turismo o en línea. Duración: 45 minutos. Tour nocturno muy recomendado."
        )
    )
}
