package com.rodrigogz.campechemagico.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * Helper class para gestionar las preferencias de tema de la aplicación
 * Guarda y recupera el tema seleccionado por el usuario
 */
object ThemePreferences {
    private const val PREFS_NAME = "theme_prefs"
    private const val KEY_THEME_MODE = "theme_mode"

    /**
     * Modos de tema disponibles
     */
    enum class ThemeMode {
        LIGHT,   // Tema claro
        DARK,    // Tema oscuro
        GUINDA,  // Tema guinda
        SYSTEM   // Seguir el tema del sistema (opcional)
    }

    private fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Obtiene el modo de tema seleccionado
     * @return ThemeMode actual (por defecto: LIGHT)
     */
    fun getThemeMode(context: Context): ThemeMode {
        val themeName = getPreferences(context).getString(KEY_THEME_MODE, ThemeMode.LIGHT.name)
        return try {
            ThemeMode.valueOf(themeName ?: ThemeMode.LIGHT.name)
        } catch (e: IllegalArgumentException) {
            ThemeMode.LIGHT
        }
    }

    /**
     * Guarda el modo de tema seleccionado
     * @param themeMode El modo de tema a guardar
     */
    fun setThemeMode(context: Context, themeMode: ThemeMode) {
        getPreferences(context).edit()
            .putString(KEY_THEME_MODE, themeMode.name)
            .apply()
    }

    /**
     * Verifica si el tema actual es oscuro
     * @return true si el tema es oscuro, false si es claro
     */
    fun isDarkTheme(context: Context): Boolean {
        return when (getThemeMode(context)) {
            ThemeMode.DARK -> true
            ThemeMode.LIGHT -> false
            ThemeMode.GUINDA -> false
            ThemeMode.SYSTEM -> {
                // Si es SYSTEM, verificar el tema del sistema
                val uiMode = context.resources.configuration.uiMode and
                    android.content.res.Configuration.UI_MODE_NIGHT_MASK
                uiMode == android.content.res.Configuration.UI_MODE_NIGHT_YES
            }
        }
    }
}
