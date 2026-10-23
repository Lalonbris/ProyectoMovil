package com.example.proyecto.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.proyecto.components.Buscador
import com.example.proyecto.components.TarjetaTaller

@Composable
fun ListaTalleres(navController: NavController) {
    // Lista principal de talleres
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 40.dp)
    ) {
        // Campo de búsqueda
        item {
            Buscador(modifier = Modifier)
        }

        // Tarjeta de taller
        item {
            TarjetaTaller(
                nombre = "Creaciones",
                descripcion = "Suéter tejido fino, cárdigans...",
                distancia = "A 5 min caminando",
                alHacerClic = { navController.navigate("detalle") }
            )
        }
    }
}
