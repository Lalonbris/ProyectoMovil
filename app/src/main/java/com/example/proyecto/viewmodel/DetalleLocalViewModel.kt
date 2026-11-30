package com.example.proyecto.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto.data.RutaRepository
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.roundToInt

class DetalleLocalViewModel(private val rutaRepository: RutaRepository) : ViewModel() {

    var localActual by mutableStateOf(rutaRepository.localSeleccionado)
    var resultadoApiRuta by mutableStateOf("Consultando API de mapas...")

    val productosState: StateFlow<List<ProductoEntity>> =
        rutaRepository.obtenerTodosLosProductosStream()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    // Usado en pantalla grande (2 paneles) para actualizar el panel derecho al tocar un local
    fun mostrarLocal(local: LocalEntity) {
        rutaRepository.localSeleccionado = local
        cargarDetalleYCalcularRutaApi()
    }

    // Cálculo asíncrono de ruta consultando la API web dentro de corrutina
    fun cargarDetalleYCalcularRutaApi() {
        val local = rutaRepository.localSeleccionado ?: return
        localActual = local

        val esIngles = Locale.getDefault().language == "en"
        resultadoApiRuta = if (esIngles) "Calculating route..." else "Consultando API de mapas..."

        viewModelScope.launch {
            try {
                val respuesta = rutaRepository.calcularRutaEntrePuntos(
                    latOrigen = 20.1405, lonOrigen = -101.1800,
                    latDestino = local.latitud, lonDestino = local.longitud
                )
                val primeraRuta = respuesta.rutas.firstOrNull()
                if (primeraRuta != null) {
                    val metros = primeraRuta.distanciaMetros.roundToInt()
                    val minutos = (primeraRuta.duracionSegundos / 60.0).roundToInt().coerceAtLeast(1)
                    resultadoApiRuta = if (esIngles) {
                        "$minutos min walk ($metros m from main entrance)"
                    } else {
                        "A $minutos min caminando ($metros m desde el acceso principal)"
                    }
                } else {
                    resultadoApiRuta = if (esIngles) {
                        local.distanciaTexto.replace("A ", "").replace("caminando", "walk")
                    } else {
                        local.distanciaTexto
                    }
                }
            } catch (e: Exception) {
                resultadoApiRuta = if (esIngles) {
                    "${local.distanciaTexto.replace("A ", "").replace("caminando", "walk")} (Offline mode)"
                } else {
                    "${local.distanciaTexto} (Modo sin conexión)"
                }
            }
        }
    }

    fun alternarEnMiRuta() {
        val local = localActual ?: return
        viewModelScope.launch {
            val actualizado = local.copy(enMiRuta = !local.enMiRuta)
            rutaRepository.actualizarLocal(actualizado)
            rutaRepository.localSeleccionado = actualizado
            localActual = actualizado
        }
    }
}
