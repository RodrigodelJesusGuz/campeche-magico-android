package com.rodrigogz.campechemagico.data.model

data class Alerta(
    val id: Int,
    val tipo: TipoAlerta,
    val titulo: String,
    val tituloEn: String,
    val mensaje: String,
    val mensajeEn: String,
    val fecha: String,
    val activa: Boolean = true,
    val esUrgente: Boolean = false // true = Alerta, false = Aviso
)

enum class TipoAlerta {
    CLIMA,          // Lluvia, tormentas
    MAREA,          // Marea alta/baja
    SEGURIDAD,      // Avisos de seguridad
    EVENTO,         // Eventos especiales
    TRANSPORTE,     // Cierres de carretera, etc.
    SALUD           // Alertas sanitarias
}
