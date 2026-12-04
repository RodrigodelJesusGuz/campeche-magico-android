package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.data.model.ContactoEmergencia
import com.rodrigogz.campechemagico.data.model.TipoEmergencia
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class EmergenciaRepository {
    fun getContactosEmergencia(): Flow<List<ContactoEmergencia>> = flowOf(contactos)

    fun getContactoById(id: Int): ContactoEmergencia? = contactos.find { it.id == id }

    private val contactos = listOf(
        ContactoEmergencia(
            id = 1,
            nombre = "Emergencias Generales",
            nombreEn = "General Emergencies",
            telefono = "911",
            descripcion = "Número único de emergencias para atención inmediata de policía, bomberos y ambulancia en todo México",
            descripcionEn = "Single emergency number for immediate police, fire and ambulance assistance throughout Mexico",
            icono = TipoEmergencia.POLICIA,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 2,
            nombre = "Policía Estatal Campeche",
            nombreEn = "Campeche State Police",
            telefono = "981-811-3260",
            descripcion = "Policía Estatal de Campeche para reportes, denuncias y asistencia policial",
            descripcionEn = "Campeche State Police for reports, complaints and police assistance",
            icono = TipoEmergencia.POLICIA,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 3,
            nombre = "Bomberos Campeche",
            nombreEn = "Campeche Fire Department",
            telefono = "981-816-2829",
            descripcion = "Cuerpo de Bomberos de Campeche para incendios y rescates",
            descripcionEn = "Campeche Fire Department for fires and rescues",
            icono = TipoEmergencia.BOMBEROS,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 4,
            nombre = "Cruz Roja Campeche",
            nombreEn = "Red Cross Campeche",
            telefono = "981-815-2411",
            descripcion = "Cruz Roja Mexicana delegación Campeche - Servicios de ambulancia y primeros auxilios",
            descripcionEn = "Mexican Red Cross Campeche delegation - Ambulance and first aid services",
            icono = TipoEmergencia.CRUZ_ROJA,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 5,
            nombre = "Protección Civil Campeche",
            nombreEn = "Civil Protection Campeche",
            telefono = "981-127-5100",
            descripcion = "Protección Civil del Estado de Campeche - Atención de desastres naturales y emergencias civiles",
            descripcionEn = "Campeche State Civil Protection - Natural disaster and civil emergency response",
            icono = TipoEmergencia.PROTECCION_CIVIL,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 6,
            nombre = "Ángeles Verdes - Asistencia Turística",
            nombreEn = "Green Angels - Tourist Assistance",
            telefono = "078",
            descripcion = "Asistencia vial gratuita para turistas en carreteras. Ayuda mecánica, primeros auxilios e información turística",
            descripcionEn = "Free roadside assistance for tourists on highways. Mechanical help, first aid and tourist information",
            icono = TipoEmergencia.TURISMO,
            disponibilidad = "8:00 - 18:00"
        ),
        ContactoEmergencia(
            id = 7,
            nombre = "Hospital General de Campeche",
            nombreEn = "Campeche General Hospital",
            telefono = "981-816-0957",
            descripcion = "Hospital General Dr. Manuel Campos - Urgencias médicas y atención hospitalaria",
            descripcionEn = "Dr. Manuel Campos General Hospital - Medical emergencies and hospital care",
            icono = TipoEmergencia.HOSPITAL,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 8,
            nombre = "Guardia Costera SEMAR",
            nombreEn = "Coast Guard SEMAR",
            telefono = "981-811-2330",
            descripcion = "Secretaría de Marina - Búsqueda, rescate y emergencias marítimas",
            descripcionEn = "Navy Department - Search, rescue and maritime emergencies",
            icono = TipoEmergencia.GUARDIA_COSTERA,
            disponibilidad = "24/7"
        ),
        ContactoEmergencia(
            id = 9,
            nombre = "Locatel Turístico Campeche",
            nombreEn = "Tourist Information Campeche",
            telefono = "981-127-3300",
            descripcion = "Información turística, orientación y asistencia al visitante",
            descripcionEn = "Tourist information, guidance and visitor assistance",
            icono = TipoEmergencia.TURISMO,
            disponibilidad = "9:00 - 18:00"
        )
    )
}
