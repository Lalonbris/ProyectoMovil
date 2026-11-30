package com.example.proyecto

import android.app.Application
import com.example.proyecto.data.AppContainer
import com.example.proyecto.data.DefaultAppContainer
import org.osmdroid.config.Configuration

class RutaTextilApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        // Inicialización del contenedor de dependencias (AppContainer)
        container = DefaultAppContainer(this)

        // Configuración para descargar mapa
        Configuration.getInstance().userAgentValue = "RutaTextilApp/1.0"
    }
}
