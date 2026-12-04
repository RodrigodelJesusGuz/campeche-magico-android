package com.rodrigogz.campechemagico.utils

import android.content.Context
import android.content.Intent
import android.net.Uri

object IntentHelper {

    /**
     * Abre Google Maps con las coordenadas proporcionadas o URL directa
     * Usa URL directa de Google Maps para mejor compatibilidad
     *
     * @param context Contexto de Android
     * @param latitud Latitud del lugar (usada solo si googleMapsUrl es null)
     * @param longitud Longitud del lugar (usada solo si googleMapsUrl es null)
     * @param nombre Nombre del lugar
     * @param googleMapsUrl URL directa de Google Maps (opcional, tiene prioridad sobre coordenadas)
     */
    fun openGoogleMaps(
        context: Context,
        latitud: Double,
        longitud: Double,
        nombre: String,
        googleMapsUrl: String? = null
    ) {
        // Si hay URL directa de Google Maps, usarla (tiene prioridad)
        val mapsUrl = googleMapsUrl ?:
            // Si no, construir URL desde coordenadas
            "https://www.google.com/maps/dir/?api=1&destination=$latitud,$longitud&travelmode=driving"

        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(mapsUrl))

        // Intentar abrir en Google Maps primero
        intent.setPackage("com.google.android.apps.maps")

        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            // Si Google Maps no está instalado, abrir en el navegador sin especificar paquete
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(mapsUrl))
            context.startActivity(browserIntent)
        }
    }

    /**
     * Abre el marcador de teléfono con el número proporcionado
     */
    fun openDialer(context: Context, phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phoneNumber")
        }
        context.startActivity(intent)
    }

    /**
     * Comparte texto mediante el selector de compartir del sistema
     */
    fun shareText(context: Context, text: String, subject: String = "") {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
            if (subject.isNotEmpty()) {
                putExtra(Intent.EXTRA_SUBJECT, subject)
            }
        }
        context.startActivity(Intent.createChooser(intent, "Compartir"))
    }
}
