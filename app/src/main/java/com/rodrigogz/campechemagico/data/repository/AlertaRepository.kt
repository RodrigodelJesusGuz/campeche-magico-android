package com.rodrigogz.campechemagico.data.repository

import android.content.Context
import android.util.Log
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.rodrigogz.campechemagico.data.model.Alerta
import com.rodrigogz.campechemagico.data.model.TipoAlerta
import com.rodrigogz.campechemagico.utils.AlertaCacheHelper
import com.rodrigogz.campechemagico.utils.NetworkHelper
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map

class AlertaRepository(private val context: Context) {
    private val database = FirebaseDatabase.getInstance()
    private val alertasRef = database.getReference("alertas")

    private companion object {
        const val TAG = "AlertaRepository"
    }

    /**
     * Obtiene todas las alertas desde Firebase Realtime Database
     * con actualizaciones en tiempo real y sistema de caché
     */
    private fun getAllAlertasFlow(): Flow<List<Alerta>> = callbackFlow {
        // Verificar conexión a internet
        val hasNetwork = NetworkHelper.isNetworkAvailable(context)

        // Si no hay conexión, cargar desde caché
        if (!hasNetwork) {
            Log.w(TAG, "Sin conexión a internet, cargando alertas desde caché")
            val cachedAlertas = AlertaCacheHelper.getAlertas(context)
            trySend(cachedAlertas)

            // No cerrar el flow, seguir escuchando cambios de red
        }

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val alertas = mutableListOf<Alerta>()

                snapshot.children.forEach { child ->
                    try {
                        // Extraer campos de Firebase
                        val id = child.child("id").getValue(Int::class.java) ?: 0
                        val tipoString = child.child("tipo").getValue(String::class.java) ?: "CLIMA"
                        val titulo = child.child("titulo").getValue(String::class.java) ?: ""
                        val tituloEn = child.child("tituloEn").getValue(String::class.java) ?: ""
                        val mensaje = child.child("mensaje").getValue(String::class.java) ?: ""
                        val mensajeEn = child.child("mensajeEn").getValue(String::class.java) ?: ""
                        val fecha = child.child("fecha").getValue(String::class.java) ?: ""
                        val activa = child.child("activa").getValue(Boolean::class.java) ?: false
                        val esUrgente = child.child("esUrgente").getValue(Boolean::class.java) ?: false

                        // Convertir String a enum TipoAlerta
                        val tipo = try {
                            TipoAlerta.valueOf(tipoString)
                        } catch (e: IllegalArgumentException) {
                            Log.w(TAG, "Tipo de alerta desconocido: $tipoString, usando CLIMA por defecto")
                            TipoAlerta.CLIMA
                        }

                        // Crear objeto Alerta
                        val alerta = Alerta(
                            id = id,
                            tipo = tipo,
                            titulo = titulo,
                            tituloEn = tituloEn,
                            mensaje = mensaje,
                            mensajeEn = mensajeEn,
                            fecha = fecha,
                            activa = activa,
                            esUrgente = esUrgente
                        )

                        alertas.add(alerta)
                    } catch (e: Exception) {
                        Log.e(TAG, "Error al convertir alerta con key ${child.key}: ${e.message}")
                    }
                }

                Log.d(TAG, "Alertas recibidas de Firebase: ${alertas.size}")

                // Guardar en caché
                AlertaCacheHelper.saveAlertas(context, alertas)
                Log.d(TAG, "Alertas guardadas en caché")

                trySend(alertas)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e(TAG, "Error al leer alertas de Firebase: ${error.message}")

                // Si falla Firebase, intentar cargar desde caché
                val cachedAlertas = AlertaCacheHelper.getAlertas(context)
                if (cachedAlertas.isNotEmpty()) {
                    Log.d(TAG, "Cargando ${cachedAlertas.size} alertas desde caché")
                    trySend(cachedAlertas)
                } else {
                    trySend(emptyList())
                }
            }
        }

        alertasRef.addValueEventListener(listener)

        awaitClose {
            alertasRef.removeEventListener(listener)
            Log.d(TAG, "Listener de alertas removido")
        }
    }

    /**
     * Observa el estado de la conexión a internet
     */
    fun observeNetworkStatus(): Flow<Boolean> {
        return NetworkHelper.observeNetworkConnection(context)
    }

    /**
     * Obtiene todas las alertas activas
     */
    fun getAlertas(): Flow<List<Alerta>> = getAllAlertasFlow().map { lista ->
        lista.filter { it.activa }.also {
            Log.d(TAG, "Alertas activas: ${it.size}")
        }
    }

    /**
     * Obtiene solo las alertas urgentes y activas
     */
    fun getAlertasUrgentes(): Flow<List<Alerta>> = getAllAlertasFlow().map { lista ->
        lista.filter { alerta ->
            alerta.activa && alerta.esUrgente
        }.also {
            Log.d(TAG, "Alertas urgentes: ${it.size}")
        }
    }

    /**
     * Obtiene avisos informativos (no urgentes, excluyendo eventos)
     */
    fun getAvisos(): Flow<List<Alerta>> = getAllAlertasFlow().map { lista ->
        lista.filter { alerta ->
            alerta.activa && !alerta.esUrgente && alerta.tipo != TipoAlerta.EVENTO
        }.also {
            Log.d(TAG, "Avisos informativos: ${it.size}")
        }
    }

    /**
     * Obtiene eventos especiales (tipo EVENTO, no urgentes)
     */
    fun getEventosInformativos(): Flow<List<Alerta>> = getAllAlertasFlow().map { lista ->
        lista.filter { alerta ->
            alerta.activa && !alerta.esUrgente && alerta.tipo == TipoAlerta.EVENTO
        }.also {
            Log.d(TAG, "Eventos informativos: ${it.size}")
        }
    }

    /**
     * Obtiene alertas por tipo específico
     */
    fun getAlertasByTipo(tipo: TipoAlerta): Flow<List<Alerta>> = getAllAlertasFlow().map { lista ->
        lista.filter { alerta ->
            alerta.tipo == tipo && alerta.activa
        }.also {
            Log.d(TAG, "Alertas de tipo $tipo: ${it.size}")
        }
    }
}
