package com.example.proyecto.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto.data.RutaRepository
import kotlinx.coroutines.launch

class LoginViewModel(
    private val rutaRepository: RutaRepository
) : ViewModel() {

    var rolActual by mutableStateOf("COMPRADOR")
        private set

    var usuarioActual by mutableStateOf("")
        private set

    var codigoError by mutableStateOf<String?>(null)
        private set

    var cargando by mutableStateOf(false)
        private set

    fun iniciarSesion(
        usuario: String,
        password: String,
        alExito: (String) -> Unit
    ) {
        val userLimpio = usuario.trim().lowercase()
        if (userLimpio.isBlank() || password.isBlank()) {
            codigoError = "CAMPOS_VACIOS"
            return
        }

        viewModelScope.launch {
            cargando = true
            codigoError = null
            val encontrado = rutaRepository.iniciarSesion(userLimpio, password)
            cargando = false

            if (encontrado != null) {
                usuarioActual = encontrado.usuario
                rolActual = encontrado.rol
                alExito(encontrado.rol)
            } else {
                codigoError = "CREDENCIALES_INVALIDAS"
            }
        }
    }

    fun registrarCuenta(
        usuario: String,
        password: String,
        rolElegido: String,
        alExito: (String) -> Unit
    ) {
        val userLimpio = usuario.trim().lowercase()
        if (userLimpio.isBlank() || password.isBlank()) {
            codigoError = "CAMPOS_VACIOS"
            return
        }
        if (password.length < 4) {
            codigoError = "PASSWORD_CORTA"
            return
        }

        viewModelScope.launch {
            cargando = true
            codigoError = null
            val creado = rutaRepository.registrarUsuario(userLimpio, password, rolElegido)
            cargando = false

            if (creado) {
                usuarioActual = userLimpio
                rolActual = rolElegido
                alExito(rolElegido)
            } else {
                codigoError = "USUARIO_EXISTE"
            }
        }
    }

    fun cerrarSesion() {
        usuarioActual = ""
        codigoError = null
    }

    fun limpiarError() {
        codigoError = null
    }
}
