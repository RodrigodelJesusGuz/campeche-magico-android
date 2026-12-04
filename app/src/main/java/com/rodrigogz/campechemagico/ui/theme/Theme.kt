package com.rodrigogz.campechemagico.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = OcreMedium,
    secondary = CaribbeanBlueMedium,
    tertiary = JungleGreenMedium,
    background = Color(0xFF1C1916),
    surface = Color(0xFF2C2816),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black
)

private val LightColorScheme = lightColorScheme(
    primary = OcreDark,
    secondary = CaribbeanBlueDark,
    tertiary = JungleGreenDark,
    background = SandBeige,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)

private val GuindaColorScheme = lightColorScheme(
    primary = GuindaDark,
    secondary = ChampagneLight,
    tertiary = GuindaMedium,
    background = GuindaBackground,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    primaryContainer = GuindaMedium,
    onPrimaryContainer = Color.White,
    secondaryContainer = Color(0xFFFFE4D6),
    onSecondaryContainer = Color(0xFF2B1712)
)

@Composable
fun CampecheMagicoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    guindaTheme: Boolean = false,
    // Dynamic color is available on Android 12+
    // NOTA: dynamicColor se establece en false por defecto para mantener
    // los colores consistentes de Campeche
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        guindaTheme -> GuindaColorScheme
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}