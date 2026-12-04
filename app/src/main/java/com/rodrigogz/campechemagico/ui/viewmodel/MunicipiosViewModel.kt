package com.rodrigogz.campechemagico.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.rodrigogz.campechemagico.data.model.Municipio
import com.rodrigogz.campechemagico.data.repository.MunicipioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MunicipiosViewModel : ViewModel() {

    private val municipioRepository = MunicipioRepository()

    private val _municipios = MutableStateFlow<List<Municipio>>(emptyList())
    val municipios: StateFlow<List<Municipio>> = _municipios.asStateFlow()

    init {
        loadMunicipios()
    }

    private fun loadMunicipios() {
        _municipios.value = municipioRepository.getAllMunicipios()
    }

    fun getMunicipioById(id: Int): Municipio? {
        return municipioRepository.getMunicipioById(id)
    }
}
