package com.rodrigogz.campechemagico.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.rodrigogz.campechemagico.ui.screens.home.HomeScreen
import com.rodrigogz.campechemagico.ui.screens.info.InfoScreen
import com.rodrigogz.campechemagico.ui.screens.movilidad.MovilidadScreen
import com.rodrigogz.campechemagico.ui.screens.municipios.MunicipioDetailScreen
import com.rodrigogz.campechemagico.ui.screens.municipios.MunicipiosScreen
import com.rodrigogz.campechemagico.ui.screens.sitios.ArtesaniaDetailScreen
import com.rodrigogz.campechemagico.ui.screens.sitios.EpocaDetailScreen
import com.rodrigogz.campechemagico.ui.screens.sitios.PlayaDetailScreen
import com.rodrigogz.campechemagico.ui.screens.sitios.RutaDetailScreen
import com.rodrigogz.campechemagico.ui.screens.sitios.SitioDetailScreen
import com.rodrigogz.campechemagico.ui.screens.sitios.SitiosScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Municipios.route) {
            MunicipiosScreen(
                onMunicipioClick = { municipioId ->
                    navController.navigate(Screen.MunicipioDetail.createRoute(municipioId))
                }
            )
        }
        composable(
            route = Screen.Sitios.route,
            arguments = listOf(
                navArgument("tab") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { backStackEntry ->
            val initialTab = backStackEntry.arguments?.getInt("tab") ?: 0
            SitiosScreen(
                initialTab = initialTab,
                onSitioClick = { sitioId ->
                    navController.navigate(Screen.SitioDetail.createRoute(sitioId))
                },
                onPlayaClick = { playaId ->
                    navController.navigate(Screen.PlayaDetail.createRoute(playaId))
                },
                onEpocaClick = { epocaId ->
                    navController.navigate(Screen.EpocaDetail.createRoute(epocaId))
                },
                onRutaClick = { rutaId ->
                    navController.navigate(Screen.RutaDetail.createRoute(rutaId))
                }
            )
        }
        composable(
            route = Screen.Info.route,
            arguments = listOf(
                navArgument("tab") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { backStackEntry ->
            val initialTab = backStackEntry.arguments?.getInt("tab") ?: 0
            InfoScreen(
                initialTab = initialTab,
                onArtesaniaClick = { artesaniaId ->
                    navController.navigate(Screen.ArtesaniaDetail.createRoute(artesaniaId))
                }
            )
        }
        composable(Screen.Movilidad.route) {
            MovilidadScreen()
        }

        // Detail screens
        composable(
            route = Screen.MunicipioDetail.route,
            arguments = listOf(navArgument("municipioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val municipioId = backStackEntry.arguments?.getInt("municipioId") ?: return@composable
            MunicipioDetailScreen(
                municipioId = municipioId,
                onBack = { navController.popBackStack() },
                onSitioClick = { sitioId ->
                    navController.navigate(Screen.SitioDetail.createRoute(sitioId))
                }
            )
        }

        composable(
            route = Screen.SitioDetail.route,
            arguments = listOf(navArgument("sitioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val sitioId = backStackEntry.arguments?.getInt("sitioId") ?: return@composable
            SitioDetailScreen(
                sitioId = sitioId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.PlayaDetail.route,
            arguments = listOf(navArgument("playaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val playaId = backStackEntry.arguments?.getInt("playaId") ?: return@composable
            PlayaDetailScreen(
                playaId = playaId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EpocaDetail.route,
            arguments = listOf(navArgument("epocaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val epocaId = backStackEntry.arguments?.getInt("epocaId") ?: return@composable
            EpocaDetailScreen(
                epocaId = epocaId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.RutaDetail.route,
            arguments = listOf(navArgument("rutaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val rutaId = backStackEntry.arguments?.getInt("rutaId") ?: return@composable
            RutaDetailScreen(
                rutaId = rutaId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.ArtesaniaDetail.route,
            arguments = listOf(navArgument("artesaniaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val artesaniaId = backStackEntry.arguments?.getInt("artesaniaId") ?: return@composable
            ArtesaniaDetailScreen(
                artesaniaId = artesaniaId,
                onBack = { navController.popBackStack() }
            )
        }

        // Other screens
        composable(Screen.About.route) {
            com.rodrigogz.campechemagico.ui.screens.about.AboutScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
