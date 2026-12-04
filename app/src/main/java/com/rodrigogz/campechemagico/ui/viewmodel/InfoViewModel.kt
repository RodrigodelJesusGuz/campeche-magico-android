package com.rodrigogz.campechemagico.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rodrigogz.campechemagico.data.model.ContactoEmergencia
import com.rodrigogz.campechemagico.data.model.Festividad
import com.rodrigogz.campechemagico.data.model.PlatoTipico
import com.rodrigogz.campechemagico.data.model.Transporte
import com.rodrigogz.campechemagico.data.repository.EmergenciaRepository
import com.rodrigogz.campechemagico.data.repository.FestividadRepository
import com.rodrigogz.campechemagico.data.repository.GastronomiaRepository
import com.rodrigogz.campechemagico.data.repository.TransporteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class InfoViewModel : ViewModel() {

    private val emergenciaRepository = EmergenciaRepository()
    private val transporteRepository = TransporteRepository()
    private val gastronomiaRepository = GastronomiaRepository()
    private val festividadRepository = FestividadRepository()

    private val _contactosEmergencia = MutableStateFlow<List<ContactoEmergencia>>(emptyList())
    val contactosEmergencia: StateFlow<List<ContactoEmergencia>> = _contactosEmergencia.asStateFlow()

    private val _transportes = MutableStateFlow<List<Transporte>>(emptyList())
    val transportes: StateFlow<List<Transporte>> = _transportes.asStateFlow()

    private val _platosTipicos = MutableStateFlow<List<PlatoTipico>>(emptyList())
    val platosTipicos: StateFlow<List<PlatoTipico>> = _platosTipicos.asStateFlow()

    private val _festividades = MutableStateFlow<List<Festividad>>(emptyList())
    val festividades: StateFlow<List<Festividad>> = _festividades.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            emergenciaRepository.getContactosEmergencia().collect {
                _contactosEmergencia.value = it
            }
        }
        viewModelScope.launch {
            transporteRepository.getTransportes().collect {
                _transportes.value = it
            }
        }
        viewModelScope.launch {
            gastronomiaRepository.getPlatosTipicos().collect {
                _platosTipicos.value = it
            }
        }
        viewModelScope.launch {
            festividadRepository.getFestividades().collect {
                _festividades.value = it
            }
        }
    }

    fun getContactoById(id: Int): ContactoEmergencia? = emergenciaRepository.getContactoById(id)

    fun getTransporteById(id: Int): Transporte? = transporteRepository.getTransporteById(id)

    fun getPlatoById(id: Int): PlatoTipico? = gastronomiaRepository.getPlatoById(id)

    fun getFestividadById(id: Int): Festividad? = festividadRepository.getFestividadById(id)
}
