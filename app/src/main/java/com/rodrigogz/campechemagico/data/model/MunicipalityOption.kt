package com.rodrigogz.campechemagico.data.model

import androidx.annotation.StringRes

/**
 * Modelo de datos para las opciones de municipio en el onboarding
 * @param id Identificador único del municipio (usado para guardar en SharedPreferences)
 * @param nameResId Resource ID del string que contiene el nombre del municipio
 */
data class MunicipalityOption(
    val id: String,
    @StringRes val nameResId: Int
)
