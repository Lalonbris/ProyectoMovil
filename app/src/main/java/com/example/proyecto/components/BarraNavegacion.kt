package com.example.proyecto.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BarraNavegacionInferior(navController: NavController) {
    // Detecta la ruta activa para resaltar el botón correspondiente
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = Color.White
    ) {
        // Botón 1: Buscar
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            label = { Text("Buscar") },
            selected = rutaActual == "lista",
            onClick = {
                navController.navigate("lista") {
                    popUpTo("lista") { inclusive = true }
                }
            }
        )

        // Botón 2: Mi Local
        NavigationBarItem(
            icon = { Icon(Icons.Default.Store, contentDescription = "Mi Local") },
            label = { Text("Mi Local") },
            selected = rutaActual == "mi_local",
            onClick = {
                navController.navigate("mi_local") {
                    popUpTo("lista")
                }
            }
        )
    }
}
