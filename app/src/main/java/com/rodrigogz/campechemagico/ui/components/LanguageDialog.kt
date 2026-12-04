package com.rodrigogz.campechemagico.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
fun LanguageDialog(
    isFirstTime: Boolean = false,
    onLanguageSelected: (String) -> Unit,
    onDismiss: () -> Unit = {}
) {
    Dialog(
        onDismissRequest = { if (!isFirstTime) onDismiss() },
        properties = DialogProperties(
            dismissOnBackPress = !isFirstTime,
            dismissOnClickOutside = false
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(if (isFirstTime) 0.95f else 0.85f)
                .padding(if (isFirstTime) 16.dp else 24.dp),
            shape = RoundedCornerShape(if (isFirstTime) 24.dp else 20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isFirstTime) Color.White else MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(if (isFirstTime) 32.dp else 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(if (isFirstTime) 20.dp else 16.dp)
            ) {
                // Ícono decorativo (solo primera vez)
                if (isFirstTime) {
                    Surface(
                        modifier = Modifier.size(72.dp),
                        shape = CircleShape,
                        color = Color(0xFF2196F3).copy(alpha = 0.1f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = null,
                                tint = Color(0xFF2196F3),
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                }

                // Título
                Text(
                    text = if (isFirstTime) "Selecciona tu idioma\nSelect your language" else "Cambiar idioma\nChange language",
                    style = if (isFirstTime) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = if (isFirstTime) Color(0xFF1A1A1A) else MaterialTheme.colorScheme.onSurface
                )

                // Mensaje informativo
                if (isFirstTime) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF4CAF50).copy(alpha = 0.1f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = null,
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Podrás cambiar el idioma después en Configuración\nYou can change the language later in Settings",
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Start,
                                color = Color(0xFF2E7D32),
                                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(if (isFirstTime) 8.dp else 4.dp))

                // Opción Español
                LanguageOption(
                    flag = "🇲🇽",
                    languageName = "Español",
                    isFirstTime = isFirstTime,
                    onClick = { onLanguageSelected("es") }
                )

                // Opción Inglés
                LanguageOption(
                    flag = "🇺🇸",
                    languageName = "English",
                    isFirstTime = isFirstTime,
                    onClick = { onLanguageSelected("en") }
                )

                if (!isFirstTime) {
                    Spacer(modifier = Modifier.height(4.dp))
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Cancelar / Cancel",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LanguageOption(
    flag: String,
    languageName: String,
    isFirstTime: Boolean = false,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(if (isFirstTime) 16.dp else 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isFirstTime) Color(0xFFF5F5F5) else MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isFirstTime) 4.dp else 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isFirstTime) 20.dp else 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = flag,
                style = if (isFirstTime) MaterialTheme.typography.displaySmall else MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(end = if (isFirstTime) 20.dp else 16.dp)
            )
            Text(
                text = languageName,
                style = if (isFirstTime) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (isFirstTime) Color(0xFF1A1A1A) else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
