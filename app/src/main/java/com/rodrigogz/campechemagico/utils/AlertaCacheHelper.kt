package com.rodrigogz.campechemagico.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.rodrigogz.campechemagico.data.model.Alerta

object AlertaCacheHelper {
    private const val PREFS_NAME = "alerta_cache_prefs"
    private const val KEY_ALERTAS = "cached_alertas"
    private const val KEY_LAST_UPDATE = "last_update_timestamp"

    private fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Guarda las alertas en caché local
     */
    fun saveAlertas(context: Context, alertas: List<Alerta>) {
        val prefs = getPreferences(context)
        val gson = Gson()
        val json = gson.toJson(alertas)

        prefs.edit().apply {
            putString(KEY_ALERTAS, json)
            putLong(KEY_LAST_UPDATE, System.currentTimeMillis())
            apply()
        }
    }

    /**
     * Obtiene las alertas desde el caché local
     */
    fun getAlertas(context: Context): List<Alerta> {
        val prefs = getPreferences(context)
        val json = prefs.getString(KEY_ALERTAS, null) ?: return emptyList()

        return try {
            val gson = Gson()
            val type = object : TypeToken<List<Alerta>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Obtiene el timestamp de la última actualización
     */
    fun getLastUpdateTimestamp(context: Context): Long {
        return getPreferences(context).getLong(KEY_LAST_UPDATE, 0L)
    }

    /**
     * Verifica si hay alertas en caché
     */
    fun hasCachedAlertas(context: Context): Boolean {
        return getPreferences(context).contains(KEY_ALERTAS)
    }

    /**
     * Limpia el caché de alertas
     */
    fun clearCache(context: Context) {
        getPreferences(context).edit().clear().apply()
    }
}
