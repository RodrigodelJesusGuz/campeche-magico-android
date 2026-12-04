package com.rodrigogz.campechemagico.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Municipios : Screen("municipios")
    object Sitios : Screen("sitios?tab={tab}") {
        fun createRoute(tab: Int = 0) = "sitios?tab=$tab"
    }
    object Info : Screen("info?tab={tab}") {
        fun createRoute(tab: Int = 0) = "info?tab=$tab"
    }
    object Movilidad : Screen("movilidad")

    // Detail screens
    object MunicipioDetail : Screen("municipio/{municipioId}") {
        fun createRoute(municipioId: Int) = "municipio/$municipioId"
    }
    object SitioDetail : Screen("sitio/{sitioId}") {
        fun createRoute(sitioId: Int) = "sitio/$sitioId"
    }
    object PlayaDetail : Screen("playa/{playaId}") {
        fun createRoute(playaId: Int) = "playa/$playaId"
    }
    object EpocaDetail : Screen("epoca/{epocaId}") {
        fun createRoute(epocaId: Int) = "epoca/$epocaId"
    }
    object RutaDetail : Screen("ruta/{rutaId}") {
        fun createRoute(rutaId: Int) = "ruta/$rutaId"
    }
    object ArtesaniaDetail : Screen("artesania/{artesaniaId}") {
        fun createRoute(artesaniaId: Int) = "artesania/$artesaniaId"
    }

    // Other screens
    object About : Screen("about")
}
