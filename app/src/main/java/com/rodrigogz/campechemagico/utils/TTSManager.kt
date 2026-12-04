package com.rodrigogz.campechemagico.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.*

class TTSManager(private val context: Context) {

    private var textToSpeech: TextToSpeech? = null
    private var isInitialized = false

    fun initialize(onInitialized: (Boolean) -> Unit = {}) {
        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                // Usar el idioma de la app en lugar de Locale.getDefault()
                val appLanguage = LocaleHelper.getLanguage(context)
                val result = if (appLanguage == "es") {
                    textToSpeech?.setLanguage(Locale("es", "MX"))
                } else {
                    textToSpeech?.setLanguage(Locale.US)
                }

                isInitialized = result != TextToSpeech.LANG_MISSING_DATA &&
                               result != TextToSpeech.LANG_NOT_SUPPORTED
                onInitialized(isInitialized)
            } else {
                isInitialized = false
                onInitialized(false)
            }
        }
    }

    fun speak(text: String, languageCode: String = "es") {
        if (!isInitialized) {
            initialize { success ->
                if (success) {
                    speakText(text, languageCode)
                }
            }
        } else {
            speakText(text, languageCode)
        }
    }

    private fun speakText(text: String, languageCode: String) {
        val locale = when (languageCode) {
            "es" -> Locale("es", "MX")
            "en" -> Locale.US
            else -> Locale.getDefault()
        }

        textToSpeech?.language = locale
        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    fun stop() {
        textToSpeech?.stop()
    }

    fun shutdown() {
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        isInitialized = false
    }

    fun isSpeaking(): Boolean {
        return textToSpeech?.isSpeaking ?: false
    }

    /**
     * Actualiza el idioma del TTS según el idioma actual de la app.
     * Útil cuando el usuario cambia el idioma de la app.
     */
    fun updateLanguage() {
        if (!isInitialized) return

        val appLanguage = LocaleHelper.getLanguage(context)
        val locale = if (appLanguage == "es") {
            Locale("es", "MX")
        } else {
            Locale.US
        }
        textToSpeech?.language = locale
    }
}
