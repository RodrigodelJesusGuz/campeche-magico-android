package com.rodrigogz.campechemagico.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import com.rodrigogz.campechemagico.ui.screens.onboarding.AssistanceType
import com.rodrigogz.campechemagico.utils.OnboardingPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel para gestionar el estado del flujo de onboarding
 */
class OnboardingViewModel : ViewModel() {

    private val _selectedMunicipality = MutableStateFlow<String?>(null)
    val selectedMunicipality: StateFlow<String?> = _selectedMunicipality.asStateFlow()

    private val _selectedAssistance = MutableStateFlow<AssistanceType?>(null)
    val selectedAssistance: StateFlow<AssistanceType?> = _selectedAssistance.asStateFlow()

    /**
     * Establece el municipio seleccionado
     */
    fun setSelectedMunicipality(municipalityId: String) {
        _selectedMunicipality.value = municipalityId
    }

    /**
     * Establece el tipo de asistencia seleccionada
     */
    fun setSelectedAssistance(assistanceType: AssistanceType) {
        _selectedAssistance.value = assistanceType
    }

    /**
     * Completa el onboarding y guarda las preferencias
     */
    fun completeOnboarding(context: Context) {
        OnboardingPreferences.setOnboardingCompleted(context, true)
        _selectedMunicipality.value?.let {
            OnboardingPreferences.setSelectedMunicipality(context, it)
        }
    }

    /**
     * Verifica si el usuario necesita asistencia o puede saltar al final
     */
    fun shouldShowRecommendations(): Boolean {
        return _selectedAssistance.value != null &&
               _selectedAssistance.value != AssistanceType.NO_HELP
    }
}
