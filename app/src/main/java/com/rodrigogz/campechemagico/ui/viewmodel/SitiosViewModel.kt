package com.rodrigogz.campechemagico.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rodrigogz.campechemagico.data.model.Artesania
import com.rodrigogz.campechemagico.data.model.EpocaHistorica
import com.rodrigogz.campechemagico.data.model.Playa
import com.rodrigogz.campechemagico.data.model.RutaTematica
import com.rodrigogz.campechemagico.data.model.Sitio
import com.rodrigogz.campechemagico.data.repository.ArtesaniaRepository
import com.rodrigogz.campechemagico.data.repository.HistoriaRepository
import com.rodrigogz.campechemagico.data.repository.PlayaRepository
import com.rodrigogz.campechemagico.data.repository.RutaRepository
import com.rodrigogz.campechemagico.data.repository.SitioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SitiosViewModel : ViewModel() {

    private val sitioRepository = SitioRepository()
    private val historiaRepository = HistoriaRepository()
    private val playaRepository = PlayaRepository()
    private val rutaRepository = RutaRepository()
    private val artesaniaRepository = ArtesaniaRepository()

    private val _sitios = MutableStateFlow<List<Sitio>>(emptyList())
    val sitios: StateFlow<List<Sitio>> = _sitios.asStateFlow()

    private val _epocasHistoricas = MutableStateFlow<List<EpocaHistorica>>(emptyList())
    val epocasHistoricas: StateFlow<List<EpocaHistorica>> = _epocasHistoricas.asStateFlow()

    private val _playas = MutableStateFlow<List<Playa>>(emptyList())
    val playas: StateFlow<List<Playa>> = _playas.asStateFlow()

    private val _rutas = MutableStateFlow<List<RutaTematica>>(emptyList())
    val rutas: StateFlow<List<RutaTematica>> = _rutas.asStateFlow()

    private val _artesanias = MutableStateFlow<List<Artesania>>(emptyList())
    val artesanias: StateFlow<List<Artesania>> = _artesanias.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _sitios.value = sitioRepository.getAllSitios()
            _epocasHistoricas.value = historiaRepository.getAllEpocas()
            _playas.value = playaRepository.getAllPlayas()

            rutaRepository.getRutas().collect { _rutas.value = it }
            artesaniaRepository.getArtesanias().collect { _artesanias.value = it }
        }
    }

    fun getSitioById(id: Int): Sitio? = sitioRepository.getSitioById(id)

    fun getEpocaById(id: Int): EpocaHistorica? = historiaRepository.getEpocaById(id)

    fun getPlayaById(id: Int): Playa? = playaRepository.getPlayaById(id)

    fun getRutaById(id: Int): RutaTematica? = rutaRepository.getRutaById(id)

    fun getArtesaniaById(id: Int): Artesania? = artesaniaRepository.getArtesaniaById(id)
}
