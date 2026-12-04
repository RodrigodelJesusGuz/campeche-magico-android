package com.rodrigogz.campechemagico.utils

import android.content.Context
import android.content.SharedPreferences

object CuponPreferences {
    private const val PREFS_NAME = "cupon_prefs"
    private const val KEY_LAST_SHOWN_TIMESTAMP = "last_shown_timestamp"
    private const val EIGHT_HOURS_IN_MILLIS = 8 * 60 * 60 * 1000L // 8 horas en milisegundos

    private fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Verifica si han pasado 8 horas desde la última vez que se mostró el cupón
     */
    fun shouldShowCupon(context: Context): Boolean {
        val prefs = getPreferences(context)
        val lastShownTimestamp = prefs.getLong(KEY_LAST_SHOWN_TIMESTAMP, 0L)
        val currentTimestamp = System.currentTimeMillis()

        // Si es la primera vez o han pasado 8 horas
        return lastShownTimestamp == 0L || (currentTimestamp - lastShownTimestamp) >= EIGHT_HOURS_IN_MILLIS
    }

    /**
     * Actualiza el timestamp de la última vez que se mostró el cupón
     */
    fun updateLastShownTimestamp(context: Context) {
        val prefs = getPreferences(context)
        prefs.edit().putLong(KEY_LAST_SHOWN_TIMESTAMP, System.currentTimeMillis()).apply()
    }

    /**
     * Obtiene el tiempo restante en milisegundos hasta que se pueda mostrar el siguiente cupón
     */
    fun getTimeUntilNextCupon(context: Context): Long {
        val prefs = getPreferences(context)
        val lastShownTimestamp = prefs.getLong(KEY_LAST_SHOWN_TIMESTAMP, 0L)

        if (lastShownTimestamp == 0L) {
            return 0L // Puede mostrar inmediatamente
        }

        val currentTimestamp = System.currentTimeMillis()
        val elapsed = currentTimestamp - lastShownTimestamp
        val remaining = EIGHT_HOURS_IN_MILLIS - elapsed

        return if (remaining > 0) remaining else 0L
    }

    /**
     * Resetea el timestamp (útil para testing)
     */
    fun resetTimestamp(context: Context) {
        val prefs = getPreferences(context)
        prefs.edit().remove(KEY_LAST_SHOWN_TIMESTAMP).apply()
    }
}
