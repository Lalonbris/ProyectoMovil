package com.example.proyecto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto.data.RutaRepository
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BuscadorViewModel(private val rutaRepository: RutaRepository) : ViewModel() {

    val listaLocalesState: StateFlow<List<LocalEntity>> =
        rutaRepository.obtenerTodosLosLocalesStream()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    val listaProductosState: StateFlow<List<ProductoEntity>> =
        rutaRepository.obtenerTodosLosProductosStream()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    fun seleccionarLocalParaDetalle(local: LocalEntity) {
        rutaRepository.localSeleccionado = local
    }

    fun alternarLocalEnMiRuta(local: LocalEntity) {
        viewModelScope.launch {
            rutaRepository.actualizarLocal(local.copy(enMiRuta = !local.enMiRuta))
        }
    }
}