package com.rodrigogz.campechemagico.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.rodrigogz.campechemagico.data.model.Alerta
import com.rodrigogz.campechemagico.data.model.DatoInteresante
import com.rodrigogz.campechemagico.data.model.Evento
import com.rodrigogz.campechemagico.data.model.Restaurante
import com.rodrigogz.campechemagico.data.repository.AlertaRepository
import com.rodrigogz.campechemagico.data.repository.DatoInteresanteRepository
import com.rodrigogz.campechemagico.data.repository.EventoRepository
import com.rodrigogz.campechemagico.data.repository.RestauranteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val eventoRepository = EventoRepository()
    private val restauranteRepository = RestauranteRepository()
    private val datoInteresanteRepository = DatoInteresanteRepository()
    private val alertaRepository = AlertaRepository(application.applicationContext)

    private val _eventos = MutableStateFlow<List<Evento>>(emptyList())
    val eventos: StateFlow<List<Evento>> = _eventos.asStateFlow()

    private val _restaurantes = MutableStateFlow<List<Restaurante>>(emptyList())
    val restaurantes: StateFlow<List<Restaurante>> = _restaurantes.asStateFlow()

    private val _datoInteresante = MutableStateFlow<DatoInteresante?>(null)
    val datoInteresante: StateFlow<DatoInteresante?> = _datoInteresante.asStateFlow()

    private val _alertasUrgentes = MutableStateFlow<List<Alerta>>(emptyList())
    val alertasUrgentes: StateFlow<List<Alerta>> = _alertasUrgentes.asStateFlow()

    private val _avisos = MutableStateFlow<List<Alerta>>(emptyList())
    val avisos: StateFlow<List<Alerta>> = _avisos.asStateFlow()

    private val _eventosInformativos = MutableStateFlow<List<Alerta>>(emptyList())
    val eventosInformativos: StateFlow<List<Alerta>> = _eventosInformativos.asStateFlow()

    private val _isNetworkAvailable = MutableStateFlow(true)
    val isNetworkAvailable: StateFlow<Boolean> = _isNetworkAvailable.asStateFlow()

    init {
        loadData()
        observeNetworkStatus()
    }

    private fun observeNetworkStatus() {
        viewModelScope.launch {
            alertaRepository.observeNetworkStatus().collect { isAvailable ->
                _isNetworkAvailable.value = isAvailable
            }
        }
    }

    private fun loadData() {
        _eventos.value = eventoRepository.getUpcomingEventos()
        _restaurantes.value = restauranteRepository.getFeaturedRestaurantes()

        // Obtener un solo dato aleatorio
        _datoInteresante.value = datoInteresanteRepository.getDatoAleatorio()

        // Obtener alertas urgentes
        viewModelScope.launch {
            alertaRepository.getAlertasUrgentes().collect {
                _alertasUrgentes.value = it
            }
        }

        // Obtener avisos informativos
        viewModelScope.launch {
            alertaRepository.getAvisos().collect {
                _avisos.value = it
            }
        }

        // Obtener eventos informativos (espectáculos, etc.)
        viewModelScope.launch {
            alertaRepository.getEventosInformativos().collect {
                _eventosInformativos.value = it
            }
        }
    }
}
