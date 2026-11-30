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

class MiLocalViewModel(private val rutaRepository: RutaRepository) : ViewModel() {

    val localesState: StateFlow<List<LocalEntity>> =
        rutaRepository.obtenerTodosLosLocalesStream()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    val productosState: StateFlow<List<ProductoEntity>> =
        rutaRepository.obtenerTodosLosProductosStream()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    fun actualizarDatosMiLocal(
        localActual: LocalEntity,
        nuevoNombre: String,
        nuevoPasillo: String,
        nuevoHorario: String,
        vendeMayoreo: Boolean,
        vendeMenudeo: Boolean,
        haceEnvios: Boolean,
        nuevaLatitud: Double,
        nuevaLongitud: Double,
        nuevaImagenRuta: String
    ) {
        viewModelScope.launch {
            val localEditado = localActual.copy(
                nombre = nuevoNombre,
                pasilloCalle = nuevoPasillo,
                horario = nuevoHorario,
                vendeMayoreo = vendeMayoreo,
                vendeMenudeo = vendeMenudeo,
                haceEnvios = haceEnvios,
                latitud = nuevaLatitud,
                longitud = nuevaLongitud,
                imagenRuta = nuevaImagenRuta
            )
            rutaRepository.actualizarLocal(localEditado)
        }
    }

    fun agregarPrendaEscaparate(
        nombrePrenda: String,
        precio: String,
        local: LocalEntity,
        imagenRuta: String = ""
    ) {
        if (nombrePrenda.isBlank() || precio.isBlank()) return
        viewModelScope.launch {
            val nuevaPrenda = ProductoEntity(
                idLocal = local.id,
                nombreLocal = local.nombre,
                nombrePrenda = nombrePrenda,
                precioMayoreo = precio,
                imagenRuta = imagenRuta
            )
            rutaRepository.insertarProducto(nuevaPrenda)
        }
    }

    fun eliminarPrendaEscaparate(producto: ProductoEntity) {
        viewModelScope.launch {
            rutaRepository.eliminarProducto(producto)
        }
    }
}
