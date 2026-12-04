package com.rodrigogz.campechemagico.ui.screens.onboarding

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.ui.viewmodel.OnboardingViewModel

/**
 * Sealed class que define las diferentes pantallas del onboarding
 */
sealed class OnboardingStep {
    object Welcome : OnboardingStep()
    object MunicipalitySelection : OnboardingStep()
    object AssistanceQuestion : OnboardingStep()
    data class Recommendations(val assistanceType: AssistanceType) : OnboardingStep()
    object Final : OnboardingStep()
}

/**
 * Composable principal que maneja la navegación del onboarding
 */
@Composable
fun OnboardingFlow(
    onOnboardingComplete: () -> Unit,
    viewModel: OnboardingViewModel = viewModel()
) {
    val context = LocalContext.current
    var currentStep by remember { mutableStateOf<OnboardingStep>(OnboardingStep.Welcome) }
    val selectedMunicipality by viewModel.selectedMunicipality.collectAsState()
    val selectedAssistance by viewModel.selectedAssistance.collectAsState()

    when (currentStep) {
        is OnboardingStep.Welcome -> {
            WelcomeScreen(
                onContinue = {
                    currentStep = OnboardingStep.MunicipalitySelection
                },
                onSkip = {
                    // Saltar directamente al final
                    viewModel.completeOnboarding(context)
                    onOnboardingComplete()
                }
            )
        }

        is OnboardingStep.MunicipalitySelection -> {
            MunicipalitySelectionScreen(
                onNext = { municipalityId ->
                    viewModel.setSelectedMunicipality(municipalityId)
                    currentStep = OnboardingStep.AssistanceQuestion
                },
                onSkip = {
                    // Completar onboarding sin asistencia
                    viewModel.completeOnboarding(context)
                    onOnboardingComplete()
                }
            )
        }

        is OnboardingStep.AssistanceQuestion -> {
            AssistanceQuestionScreen(
                onAssistanceSelected = { assistanceType ->
                    viewModel.setSelectedAssistance(assistanceType)

                    if (assistanceType == AssistanceType.NO_HELP) {
                        // Usuario no necesita ayuda, ir directo al final
                        currentStep = OnboardingStep.Final
                    } else {
                        // Mostrar recomendaciones
                        currentStep = OnboardingStep.Recommendations(assistanceType)
                    }
                }
            )
        }

        is OnboardingStep.Recommendations -> {
            val recommendationsStep = currentStep as OnboardingStep.Recommendations

            RecommendationsScreen(
                assistanceType = recommendationsStep.assistanceType,
                municipalityId = selectedMunicipality ?: "campeche",
                onContinue = {
                    // Ir a la pantalla final
                    currentStep = OnboardingStep.Final
                }
            )
        }

        is OnboardingStep.Final -> {
            FinalOnboardingScreen(
                onFinish = {
                    // Completar el onboarding y marcar como completado
                    viewModel.completeOnboarding(context)
                    onOnboardingComplete()
                }
            )
        }
    }
}
