package com.example.proyecto.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto.RutaTextilApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RutaTextilApplication)
            LoginViewModel(app.container.rutaRepository)
        }
        initializer {
            val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RutaTextilApplication)
            BuscadorViewModel(app.container.rutaRepository)
        }
        initializer {
            val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RutaTextilApplication)
            MiRutaViewModel(app.container.rutaRepository)
        }
        initializer {
            val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RutaTextilApplication)
            DetalleLocalViewModel(app.container.rutaRepository)
        }
        initializer {
            val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RutaTextilApplication)
            MiLocalViewModel(app.container.rutaRepository)
        }
    }
}
