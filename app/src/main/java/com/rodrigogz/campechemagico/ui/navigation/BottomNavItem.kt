package com.rodrigogz.campechemagico.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsTransit
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val route: String,
    val navigationRoute: String,
    val icon: ImageVector,
    val alternateIcon: ImageVector? = null, // Ícono alternativo para animación
    val labelEs: String,
    val labelEn: String
)

val bottomNavItems = listOf(
    BottomNavItem(
        route = "home",
        navigationRoute = Screen.Home.route,
        icon = Icons.Default.Home,
        labelEs = "Inicio",
        labelEn = "Home"
    ),
    BottomNavItem(
        route = "municipios",
        navigationRoute = Screen.Municipios.route,
        icon = Icons.Default.Explore,
        labelEs = "Explorar",
        labelEn = "Explore"
    ),
    BottomNavItem(
        route = "sitios",
        navigationRoute = Screen.Sitios.createRoute(tab = 0),
        icon = Icons.Default.Place,
        labelEs = "Sitios",
        labelEn = "Sites"
    ),
    BottomNavItem(
        route = "info",
        navigationRoute = Screen.Info.createRoute(tab = 0),
        icon = Icons.Default.Luggage,
        alternateIcon = Icons.Default.LocalCafe,
        labelEs = "Para Ti",
        labelEn = "For You"
    ),
    BottomNavItem(
        route = "movilidad",
        navigationRoute = Screen.Movilidad.route,
        icon = Icons.Default.DirectionsTransit,
        labelEs = "Movilidad",
        labelEn = "Mobility"
    )
)
