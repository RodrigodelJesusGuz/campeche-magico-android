package com.rodrigogz.campechemagico.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * Helper class para gestionar las preferencias del onboarding
 * Guarda si el usuario ya completó el onboarding y el municipio seleccionado
 */
object OnboardingPreferences {
    private const val PREFS_NAME = "onboarding_prefs"
    private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
    private const val KEY_SELECTED_MUNICIPALITY = "selected_municipality"

    private fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Verifica si el usuario ya completó el onboarding
     */
    fun isOnboardingCompleted(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_ONBOARDING_COMPLETED, false)
    }

    /**
     * Marca el onboarding como completado
     */
    fun setOnboardingCompleted(context: Context, completed: Boolean = true) {
        getPreferences(context).edit()
            .putBoolean(KEY_ONBOARDING_COMPLETED, completed)
            .apply()
    }

    /**
     * Obtiene el municipio seleccionado por el usuario
     * @return El nombre del municipio o null si no se ha seleccionado
     */
    fun getSelectedMunicipality(context: Context): String? {
        return getPreferences(context).getString(KEY_SELECTED_MUNICIPALITY, null)
    }

    /**
     * Guarda el municipio seleccionado por el usuario
     * @param municipality El nombre del municipio o "not_in_campeche" si no está en Campeche
     */
    fun setSelectedMunicipality(context: Context, municipality: String) {
        getPreferences(context).edit()
            .putString(KEY_SELECTED_MUNICIPALITY, municipality)
            .apply()
    }

    /**
     * Resetea todas las preferencias del onboarding (útil para testing)
     */
    fun resetOnboarding(context: Context) {
        getPreferences(context).edit()
            .clear()
            .apply()
    }
}
