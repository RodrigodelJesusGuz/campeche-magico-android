package com.rodrigogz.campechemagico.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.utils.ThemePreferences

/**
 * Contenido completo del Navigation Drawer
 * Incluye header, navegación, configuración, redes sociales y contacto
 */
@Composable
fun DrawerContent(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onLanguageChange: (String) -> Unit,
    onThemeChange: (ThemePreferences.ThemeMode) -> Unit,
    onCloseDrawer: () -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = com.rodrigogz.campechemagico.utils.LocaleHelper.getLanguage(context)
    val currentTheme = ThemePreferences.getThemeMode(context)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Header del Drawer
        DrawerHeader()

        // Contenido scrolleable
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 8.dp)
        ) {
            // Navegación Principal
            DrawerSection(title = null) {
                DrawerNavigationItem(
                    icon = Icons.Default.Home,
                    label = stringResource(R.string.drawer_nav_home),
                    selected = currentRoute == "home",
                    onClick = {
                        onNavigate("home")
                        onCloseDrawer()
                    }
                )
                DrawerNavigationItem(
                    icon = Icons.Default.LocationOn,
                    label = stringResource(R.string.drawer_nav_municipalities),
                    selected = currentRoute?.startsWith("municipios") == true,
                    onClick = {
                        onNavigate("municipios")
                        onCloseDrawer()
                    }
                )
                DrawerNavigationItem(
                    icon = Icons.Default.Place,
                    label = stringResource(R.string.drawer_nav_sites),
                    selected = currentRoute?.startsWith("sitios") == true,
                    onClick = {
                        onNavigate("sitios")
                        onCloseDrawer()
                    }
                )
                DrawerNavigationItem(
                    icon = Icons.Default.ShoppingBag,
                    label = stringResource(R.string.drawer_nav_travel),
                    selected = currentRoute?.startsWith("info") == true,
                    onClick = {
                        onNavigate("info")
                        onCloseDrawer()
                    }
                )
                DrawerNavigationItem(
                    icon = Icons.Default.DirectionsBus,
                    label = stringResource(R.string.drawer_nav_mobility),
                    selected = currentRoute?.startsWith("movilidad") == true,
                    onClick = {
                        onNavigate("movilidad")
                        onCloseDrawer()
                    }
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Atención Ciudadana de Campeche
            DrawerSection(title = stringResource(R.string.drawer_citizen_attention)) {
                // Emergencias (destacado)
                DrawerPhoneItem(
                    icon = Icons.Default.LocalHospital,
                    label = stringResource(R.string.drawer_emergency),
                    phone = stringResource(R.string.drawer_emergency_number),
                    highlighted = true,
                    onClick = { dialPhone(context, "911") }
                )

                // Ministerio Público (destacado)
                DrawerPhoneItem(
                    icon = Icons.Default.Gavel,
                    label = stringResource(R.string.drawer_public_ministry),
                    phone = stringResource(R.string.drawer_public_ministry_number),
                    highlighted = true,
                    onClick = { dialPhone(context, "9818118000") }
                )

                // Turismo de Campeche
                DrawerPhoneItem(
                    icon = Icons.Default.Luggage,
                    label = stringResource(R.string.drawer_tourism),
                    phone = stringResource(R.string.drawer_tourism_number),
                    highlighted = false,
                    onClick = { dialPhone(context, "9811273300") }
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Redes Sociales (fila horizontal)
            DrawerSection(title = stringResource(R.string.drawer_follow_us)) {
                SocialMediaRow(context)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Configuración
            DrawerSection(title = stringResource(R.string.drawer_settings)) {
                // Idioma
                var showLanguageMenu by remember { mutableStateOf(false) }
                DrawerNavigationItem(
                    icon = Icons.Default.Language,
                    label = stringResource(R.string.drawer_language),
                    selected = false,
                    trailingContent = {
                        Text(
                            text = if (currentLanguage == "es") "ES" else "EN",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    onClick = { showLanguageMenu = true }
                )

                // Menú desplegable de idioma
                DropdownMenu(
                    expanded = showLanguageMenu,
                    onDismissRequest = { showLanguageMenu = false }
                ) {
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(stringResource(R.string.language_spanish))
                                if (currentLanguage == "es") {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        onClick = {
                            showLanguageMenu = false
                            onLanguageChange("es")
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(stringResource(R.string.language_english))
                                if (currentLanguage == "en") {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        onClick = {
                            showLanguageMenu = false
                            onLanguageChange("en")
                        }
                    )
                }

                // Tema
                var showThemeMenu by remember { mutableStateOf(false) }
                DrawerNavigationItem(
                    icon = Icons.Default.DarkMode,
                    label = stringResource(R.string.drawer_theme),
                    selected = false,
                    trailingContent = {
                        Text(
                            text = when (currentTheme) {
                                ThemePreferences.ThemeMode.LIGHT -> "☀️"
                                ThemePreferences.ThemeMode.DARK -> "🌙"
                                ThemePreferences.ThemeMode.GUINDA -> "🍷" // Oculto temporalmente
                                ThemePreferences.ThemeMode.SYSTEM -> "📱"
                            },
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    onClick = { showThemeMenu = true }
                )

                // Menú desplegable de tema
                DropdownMenu(
                    expanded = showThemeMenu,
                    onDismissRequest = { showThemeMenu = false }
                ) {
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("☀️ ${stringResource(R.string.theme_light)}")
                                if (currentTheme == ThemePreferences.ThemeMode.LIGHT) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        onClick = {
                            showThemeMenu = false
                            onThemeChange(ThemePreferences.ThemeMode.LIGHT)
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("🌙 ${stringResource(R.string.theme_dark)}")
                                if (currentTheme == ThemePreferences.ThemeMode.DARK) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        onClick = {
                            showThemeMenu = false
                            onThemeChange(ThemePreferences.ThemeMode.DARK)
                        }
                    )
                    // Tema Guinda - Oculto temporalmente para pruebas
                    /*
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("🍷 ${stringResource(R.string.theme_guinda)}")
                                if (currentTheme == ThemePreferences.ThemeMode.GUINDA) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        onClick = {
                            showThemeMenu = false
                            onThemeChange(ThemePreferences.ThemeMode.GUINDA)
                        }
                    )
                    */
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("📱 ${stringResource(R.string.theme_system)}")
                                if (currentTheme == ThemePreferences.ThemeMode.SYSTEM) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        onClick = {
                            showThemeMenu = false
                            onThemeChange(ThemePreferences.ThemeMode.SYSTEM)
                        }
                    )
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Contacto y Legal
            DrawerSection(title = null) {
                DrawerNavigationItem(
                    icon = Icons.Default.Email,
                    label = stringResource(R.string.drawer_contact),
                    selected = false,
                    onClick = {
                        sendEmail(context)
                        onCloseDrawer()
                    }
                )
                DrawerNavigationItem(
                    icon = Icons.Default.Info,
                    label = stringResource(R.string.drawer_about),
                    selected = currentRoute == "about",
                    onClick = {
                        onNavigate("about")
                        onCloseDrawer()
                    }
                )
            }
        }

        // Versión en el footer
        Text(
            text = stringResource(R.string.drawer_version, "1.0.0"),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

/**
 * Header del Navigation Drawer con logo y tagline
 */
@Composable
private fun DrawerHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        // Imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.drawer_header_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Gradiente overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.6f),
                            Color.Black.copy(alpha = 0.8f)
                        )
                    )
                )
        )

        // Contenido del header
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "🏛️",
                style = MaterialTheme.typography.displaySmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = stringResource(R.string.drawer_tagline),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}

/**
 * Sección del drawer con título opcional
 */
@Composable
private fun DrawerSection(
    title: String?,
    content: @Composable () -> Unit
) {
    Column {
        title?.let {
            Text(
                text = it.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
        content()
    }
}

/**
 * Ítem de navegación del drawer
 */
@Composable
private fun DrawerNavigationItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    trailingContent: @Composable (() -> Unit)? = null
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        color = if (selected) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.12f)
        } else {
            Color.Transparent
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onClick)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                color = if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.weight(1f)
            )

            trailingContent?.invoke()
        }
    }
}

/**
 * Ítem con número de teléfono en el drawer
 */
@Composable
private fun DrawerPhoneItem(
    icon: ImageVector,
    label: String,
    phone: String,
    highlighted: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        color = if (highlighted) {
            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
        } else {
            Color.Transparent
        },
        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (highlighted) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                },
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = if (highlighted) FontWeight.Bold else FontWeight.Medium,
                    color = if (highlighted) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
                Text(
                    text = phone,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "Llamar",
                tint = if (highlighted) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                },
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * Fila horizontal de redes sociales
 */
@Composable
private fun SocialMediaRow(context: Context) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // Facebook
        SocialMediaButton(
            icon = Icons.Default.Facebook,
            contentDescription = "Facebook",
            onClick = {
                // Sin enlace - botón deshabilitado
            }
        )

        // Instagram
        SocialMediaButton(
            icon = Icons.Default.CameraAlt,
            contentDescription = "Instagram",
            onClick = {
                // Sin enlace - botón deshabilitado
            }
        )

        // X (Twitter)
        SocialMediaButton(
            icon = Icons.Default.Close, // Icono X
            contentDescription = "X (Twitter)",
            onClick = {
                // Sin enlace - botón deshabilitado
            }
        )
    }
}

/**
 * Botón circular para redes sociales
 */
@Composable
private fun SocialMediaButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .size(56.dp)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 2.dp
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

/**
 * Helper para marcar un número de teléfono
 */
private fun dialPhone(context: Context, number: String) {
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = Uri.parse("tel:$number")
    }
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // No se puede abrir el marcador
    }
}

/**
 * Helper para abrir URL en navegador
 */
private fun openUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // No se puede abrir el navegador
    }
}

/**
 * Helper para enviar email de contacto
 */
private fun sendEmail(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:")
        putExtra(Intent.EXTRA_EMAIL, arrayOf(context.getString(R.string.contact_email)))
        putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.contact_subject))
    }

    try {
        context.startActivity(
            Intent.createChooser(intent, context.getString(R.string.contact_chooser_title))
        )
    } catch (e: Exception) {
        // No hay app de email instalada
    }
}
