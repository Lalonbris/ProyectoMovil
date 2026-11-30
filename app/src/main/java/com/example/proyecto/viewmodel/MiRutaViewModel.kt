package com.example.proyecto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto.data.RutaRepository
import com.example.proyecto.model.LocalEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MiRutaViewModel(private val rutaRepository: RutaRepository) : ViewModel() {

    val localesEnMiRutaState: StateFlow<List<LocalEntity>> =
        rutaRepository.obtenerLocalesEnMiRutaStream()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    fun seleccionarLocalParaDetalle(local: LocalEntity) {
        rutaRepository.localSeleccionado = local
    }

    fun quitarDeMiRuta(local: LocalEntity) {
        viewModelScope.launch {
            rutaRepository.actualizarLocal(local.copy(enMiRuta = false))
        }
    }
}