package com.example.proyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.proyecto.components.BarraNavegacionInferior
import com.example.proyecto.screens.ListaTalleres
import com.example.proyecto.screens.PantallaDetalleLocal
import com.example.proyecto.screens.PantallaMiLocal

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaPrincipal()
        }
    }
}

@Composable
fun PantallaPrincipal() {
    // 1. Variable de estado: Guarda el nombre de la pantalla visible actual
    var pantallaActual by remember { mutableStateOf("buscador") }

    Scaffold(
        // 2. Barra inferior: Muestra los botones y recibe la función para cambiar el estado
        bottomBar = {
            BarraNavegacionInferior(
                pantallaActual = pantallaActual,
                // Al hacer clic en un botón, actualiza el valor de pantallaActual
                onCambiarPantalla = { nuevaPantalla -> pantallaActual = nuevaPantalla }
            )
        }
    ) { paddingValues ->
        // 3. Contenedor principal: Decide qué pantalla mostrar según la variable pantallaActual
        Box(modifier = Modifier.padding(paddingValues)) {
            when (pantallaActual) {
                // Si vale "buscador", muestra la lista de talleres
                "buscador" -> ListaTalleres(onTallerClick = { pantallaActual = "detalle" })

                // Si vale "detalle", muestra la pantalla del detalle del local
                "detalle" -> PantallaDetalleLocal()

                // Si vale "mi_local", muestra la pantalla de mi local
                "mi_local" -> PantallaMiLocal()
            }
        }
    }
}
