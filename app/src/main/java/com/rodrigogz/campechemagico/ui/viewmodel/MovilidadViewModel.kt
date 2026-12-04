package com.rodrigogz.campechemagico.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rodrigogz.campechemagico.data.model.AppTransporte
import com.rodrigogz.campechemagico.data.model.EstacionTrenMaya
import com.rodrigogz.campechemagico.data.model.LineaAutobus
import com.rodrigogz.campechemagico.data.model.RutaAutobus
import com.rodrigogz.campechemagico.data.model.SitioTaxi
import com.rodrigogz.campechemagico.data.model.TerminalAutobuses
import com.rodrigogz.campechemagico.data.repository.AutobusRepository
import com.rodrigogz.campechemagico.data.repository.TaxiRepository
import com.rodrigogz.campechemagico.data.repository.TrenMayaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovilidadViewModel : ViewModel() {

    private val trenMayaRepository = TrenMayaRepository()
    private val taxiRepository = TaxiRepository()
    private val autobusRepository = AutobusRepository()

    // Tren Maya
    private val _estacionesTrenMaya = MutableStateFlow<List<EstacionTrenMaya>>(emptyList())
    val estacionesTrenMaya: StateFlow<List<EstacionTrenMaya>> = _estacionesTrenMaya.asStateFlow()

    // Taxis
    private val _sitiosTaxi = MutableStateFlow<List<SitioTaxi>>(emptyList())
    val sitiosTaxi: StateFlow<List<SitioTaxi>> = _sitiosTaxi.asStateFlow()

    private val _appsTransporte = MutableStateFlow<List<AppTransporte>>(emptyList())
    val appsTransporte: StateFlow<List<AppTransporte>> = _appsTransporte.asStateFlow()

    // Autobuses
    private val _terminalesAutobuses = MutableStateFlow<List<TerminalAutobuses>>(emptyList())
    val terminalesAutobuses: StateFlow<List<TerminalAutobuses>> = _terminalesAutobuses.asStateFlow()

    private val _lineasAutobus = MutableStateFlow<List<LineaAutobus>>(emptyList())
    val lineasAutobus: StateFlow<List<LineaAutobus>> = _lineasAutobus.asStateFlow()

    private val _rutasAutobus = MutableStateFlow<List<RutaAutobus>>(emptyList())
    val rutasAutobus: StateFlow<List<RutaAutobus>> = _rutasAutobus.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        // Tren Maya
        viewModelScope.launch {
            trenMayaRepository.getEstaciones().collect {
                _estacionesTrenMaya.value = it
            }
        }

        // Taxis y Apps
        viewModelScope.launch {
            taxiRepository.getSitiosTaxi().collect {
                _sitiosTaxi.value = it
            }
        }
        viewModelScope.launch {
            taxiRepository.getAppsTransporte().collect {
                _appsTransporte.value = it
            }
        }

        // Autobuses
        viewModelScope.launch {
            autobusRepository.getTerminales().collect {
                _terminalesAutobuses.value = it
            }
        }
        viewModelScope.launch {
            autobusRepository.getLineas().collect {
                _lineasAutobus.value = it
            }
        }
        viewModelScope.launch {
            autobusRepository.getRutas().collect {
                _rutasAutobus.value = it
            }
        }
    }

    fun getEstacionById(id: Int): EstacionTrenMaya? = trenMayaRepository.getEstacionById(id)

    fun getTerminalById(id: Int): TerminalAutobuses? = autobusRepository.getTerminalById(id)

    fun getTotalEstacionesTrenMaya(): Int = trenMayaRepository.getTotalEstaciones()
}
