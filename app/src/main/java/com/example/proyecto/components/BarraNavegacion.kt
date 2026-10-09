package com.example.proyecto.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun BarraNavegacionInferior(
    pantallaActual: String,              // Recibe la pantalla visible actual
    onCambiarPantalla: (String) -> Unit  // Función para avisar qué pantalla se seleccionó
) {
    NavigationBar(
        containerColor = Color.White
    ) {
        // Botón 1: Buscar
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            label = { Text("Buscar") },
            // Se resalta el botón solo si estamos en la pantalla "buscador"
            selected = pantallaActual == "buscador",
            // Al presionar, envía la orden "buscador" a la pantalla principal
            onClick = { onCambiarPantalla("buscador") }
        )

        // Botón 2: Mi Local
        NavigationBarItem(
            icon = { Icon(Icons.Default.Store, contentDescription = "Mi Local") },
            label = { Text("Mi Local") },
            // Se resalta el botón solo si estamos en la pantalla "mi_local"
            selected = pantallaActual == "mi_local",
            // Al presionar, envía la orden "mi_local" a la pantalla principal
            onClick = { onCambiarPantalla("mi_local") }
        )
    }
}
