package com.example.proyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.proyecto.components.BarraNavegacionInferior
import com.example.proyecto.screens.ListaTalleres
import com.example.proyecto.screens.PantallaDetalleLocal
import com.example.proyecto.screens.PantallaLogin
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
    // 1. Controlador de navegación principal
    val navController = rememberNavController()

    // 2. Estado de la ruta actual para saber si ocultar la barra inferior en login
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    Scaffold(
        // Oculta la barra si estamos en la pantalla "login"
        bottomBar = {
            if (rutaActual != "login") {
                BarraNavegacionInferior(navController = navController)
            }
        }
    ) { paddingValues ->
        // 3. Mapa de rutas con NavHost
        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(paddingValues)
        ) {
            // Ruta 1: Login
            composable("login") {
                PantallaLogin(navController = navController)
            }

            // Ruta 2: Lista de talleres (Buscar)
            composable("lista") {
                ListaTalleres(navController = navController)
            }

            // Ruta 3: Detalle del local
            composable("detalle") {
                PantallaDetalleLocal(navController = navController)
            }

            // Ruta 4: Mi Local
            composable("mi_local") {
                PantallaMiLocal(navController = navController)
            }
        }
    }
}
