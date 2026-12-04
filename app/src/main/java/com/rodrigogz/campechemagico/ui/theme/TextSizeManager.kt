package com.rodrigogz.campechemagico.ui.theme

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Gestor global del tamaño de texto para funcionalidad de zoom
 * Permite a los usuarios ajustar el tamaño del texto en pantallas de detalle
 */
object TextSizeManager {

    // Niveles de zoom disponibles
    enum class TextSizeLevel(val sp: Float) {
        VERY_SMALL(12f),  // Nivel 1
        SMALL(14f),       // Nivel 2
        NORMAL(16f),      // Nivel 3 (default)
        LARGE(18f),       // Nivel 4
        VERY_LARGE(20f)   // Nivel 5
    }

    // Estado actual del tamaño de texto
    private val _currentLevel = MutableStateFlow(TextSizeLevel.NORMAL)
    val currentLevel: StateFlow<TextSizeLevel> = _currentLevel.asStateFlow()

    // Preferencias para persistencia
    private const val PREFS_NAME = "text_size_preferences"
    private const val KEY_TEXT_SIZE_LEVEL = "text_size_level"

    /**
     * Inicializa el gestor cargando la preferencia guardada
     */
    fun initialize(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedLevel = prefs.getInt(KEY_TEXT_SIZE_LEVEL, 2) // Default: nivel 3 (índice 2)
        _currentLevel.value = TextSizeLevel.entries[savedLevel.coerceIn(0, 4)]
    }

    /**
     * Aumenta el tamaño del texto un nivel (máximo VERY_LARGE)
     * @return true si se pudo aumentar, false si ya está en el máximo
     */
    fun increaseTextSize(context: Context): Boolean {
        val currentIndex = _currentLevel.value.ordinal
        if (currentIndex < TextSizeLevel.entries.size - 1) {
            _currentLevel.value = TextSizeLevel.entries[currentIndex + 1]
            savePreference(context)
            return true
        }
        return false // Ya está en el nivel máximo
    }

    /**
     * Reduce el tamaño del texto un nivel (mínimo VERY_SMALL)
     * @return true si se pudo reducir, false si ya está en el mínimo
     */
    fun decreaseTextSize(context: Context): Boolean {
        val currentIndex = _currentLevel.value.ordinal
        if (currentIndex > 0) {
            _currentLevel.value = TextSizeLevel.entries[currentIndex - 1]
            savePreference(context)
            return true
        }
        return false // Ya está en el nivel mínimo
    }

    /**
     * Obtiene el tamaño actual del texto en sp
     */
    fun getTextSizeInSp(): Float {
        return _currentLevel.value.sp
    }

    /**
     * Obtiene el tamaño actual del texto como TextUnit
     */
    fun getTextSize(): TextUnit {
        return _currentLevel.value.sp.sp
    }

    /**
     * Verifica si se puede aumentar más el tamaño
     */
    fun canIncrease(): Boolean {
        return _currentLevel.value.ordinal < TextSizeLevel.entries.size - 1
    }

    /**
     * Verifica si se puede reducir más el tamaño
     */
    fun canDecrease(): Boolean {
        return _currentLevel.value.ordinal > 0
    }

    /**
     * Guarda la preferencia actual en SharedPreferences
     */
    private fun savePreference(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_TEXT_SIZE_LEVEL, _currentLevel.value.ordinal).apply()
    }

    /**
     * Obtiene el nombre del nivel actual para UI
     */
    fun getCurrentLevelName(): String {
        return when (_currentLevel.value) {
            TextSizeLevel.VERY_SMALL -> "Muy pequeño"
            TextSizeLevel.SMALL -> "Pequeño"
            TextSizeLevel.NORMAL -> "Normal"
            TextSizeLevel.LARGE -> "Grande"
            TextSizeLevel.VERY_LARGE -> "Muy grande"
        }
    }
}

/**
 * Composable helper para observar el tamaño de texto actual
 */
@Composable
fun rememberTextSize(): TextUnit {
    val level by TextSizeManager.currentLevel.collectAsState()
    return level.sp.sp
}
