package com.rodrigogz.campechemagico.ui.screens.onboarding

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rodrigogz.campechemagico.R

/**
 * Tipos de asistencia que puede solicitar el usuario
 */
enum class AssistanceType {
    HOTEL,
    DINNER,
    CAFE,
    TAXI,
    ACTIVITIES,
    NO_HELP
}

/**
 * Pantalla 3 del Onboarding: Pregunta de Asistencia
 * Muestra opciones para que el usuario indique qué tipo de ayuda necesita
 */
@Composable
fun AssistanceQuestionScreen(
    onAssistanceSelected: (AssistanceType) -> Unit
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Título
            Text(
                text = stringResource(R.string.onboarding_assistance_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Subtítulo
            Text(
                text = stringResource(R.string.onboarding_assistance_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Opciones en tarjetas
            AssistanceOptionCard(
                emoji = "🏨",
                text = stringResource(R.string.onboarding_assistance_hotel),
                onClick = { onAssistanceSelected(AssistanceType.HOTEL) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            AssistanceOptionCard(
                emoji = "🍽️",
                text = stringResource(R.string.onboarding_assistance_dinner),
                onClick = { onAssistanceSelected(AssistanceType.DINNER) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            AssistanceOptionCard(
                emoji = "☕",
                text = stringResource(R.string.onboarding_assistance_cafe),
                onClick = { onAssistanceSelected(AssistanceType.CAFE) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            AssistanceOptionCard(
                emoji = "🚕",
                text = stringResource(R.string.onboarding_assistance_taxi),
                onClick = { onAssistanceSelected(AssistanceType.TAXI) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            AssistanceOptionCard(
                emoji = "🎉",
                text = stringResource(R.string.onboarding_assistance_activities),
                onClick = { onAssistanceSelected(AssistanceType.ACTIVITIES) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            AssistanceOptionCard(
                emoji = "❌",
                text = stringResource(R.string.onboarding_assistance_no_help),
                onClick = { onAssistanceSelected(AssistanceType.NO_HELP) },
                isSecondary = true
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun AssistanceOptionCard(
    emoji: String,
    text: String,
    onClick: () -> Unit,
    isSecondary: Boolean = false
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        colors = if (isSecondary) {
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        } else {
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 16.dp)
            )

            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (isSecondary) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                }
            )
        }
    }
}
