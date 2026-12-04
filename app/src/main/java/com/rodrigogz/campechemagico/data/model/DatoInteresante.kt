package com.rodrigogz.campechemagico.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class DatoInteresante(
    val id: Int,
    val titulo: String,
    val tituloEn: String,
    val dato: String,
    val datoEn: String,
    val icono: String // nombre del ícono
)
