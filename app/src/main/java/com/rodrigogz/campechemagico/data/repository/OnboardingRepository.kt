package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.MunicipalityOption

/**
 * Repository que proporciona los datos necesarios para el onboarding
 */
object OnboardingRepository {

    /**
     * Lista de municipios disponibles para seleccionar en el onboarding
     * El orden sigue la lista proporcionada en las especificaciones
     */
    fun getMunicipalityOptions(): List<MunicipalityOption> {
        return listOf(
            MunicipalityOption("campeche", R.string.municipality_campeche),
            MunicipalityOption("carmen", R.string.municipality_carmen),
            MunicipalityOption("calakmul", R.string.municipality_calakmul),
            MunicipalityOption("candelaria", R.string.municipality_candelaria),
            MunicipalityOption("champoton", R.string.municipality_champoton),
            MunicipalityOption("escarcega", R.string.municipality_escarcega),
            MunicipalityOption("hecelchakan", R.string.municipality_hecelchakan),
            MunicipalityOption("hopelchen", R.string.municipality_hopelchen),
            MunicipalityOption("palizada", R.string.municipality_palizada),
            MunicipalityOption("tenabo", R.string.municipality_tenabo),
            MunicipalityOption("calkini", R.string.municipality_calkini),
            MunicipalityOption("dzitbalche", R.string.municipality_dzitbalche),
            MunicipalityOption("seybaplaya", R.string.municipality_seybaplaya)
        )
    }

    /**
     * ID para la opción "No estoy en Campeche"
     */
    const val NOT_IN_CAMPECHE_ID = "not_in_campeche"
}
