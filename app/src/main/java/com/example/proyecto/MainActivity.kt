package com.example.proyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.proyecto.components.BarraNavegacionInferior
import com.example.proyecto.screens.ListaTalleres
import com.example.proyecto.screens.PantallaDetalleLocal
import com.example.proyecto.screens.PantallaLogin
import com.example.proyecto.screens.PantallaMiLocal
import com.example.proyecto.screens.PantallaMiRuta
import com.example.proyecto.ui.theme.ProyectoTheme
import com.example.proyecto.viewmodel.AppViewModelProvider
import com.example.proyecto.viewmodel.BuscadorViewModel
import com.example.proyecto.viewmodel.DetalleLocalViewModel
import com.example.proyecto.viewmodel.LoginViewModel
import com.example.proyecto.viewmodel.MiLocalViewModel
import com.example.proyecto.viewmodel.MiRutaViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.proyecto.components.BarraNavegacionLateral
import com.example.proyecto.components.BarraNavegacionPermanente


enum class RutaPantalla {
    Login,
    Buscar,
    MiRuta,
    Detalle,
    MiLocal
}
enum class TipoPantalla {
    COMPACTA,  // < 600 dp (Celular vertical)
    MEDIANA,   // 600 - 839 dp (Celular horizontal / plegable / tablet chica)
    EXPANDIDA  // >= 840 dp (Tablet grande / escritorio / TV)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoTheme(darkTheme = false) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RutaTextilApp()
                }
            }
        }
    }
}

@Composable
fun RutaTextilApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    // Detección de las 3 clases de tamaño (Breakpoints oficiales de Material 3)
    val anchoPantallaDp = LocalConfiguration.current.screenWidthDp
    val tipoPantalla = when {
        anchoPantallaDp < 600 -> TipoPantalla.COMPACTA
        anchoPantallaDp < 840 -> TipoPantalla.MEDIANA
        else -> TipoPantalla.EXPANDIDA
    }

// En mediana (horizontal) y expandida (tablet/TV) se muestran 2 columnas
    val usarDosPaneles = tipoPantalla != TipoPantalla.COMPACTA

// En expandida le damos todavía más espacio al detalle y mapa
    val pesoPanelDetalle = if (tipoPantalla == TipoPantalla.EXPANDIDA) 1.5f else 1.15f

    val mostrarNavegacion = rutaActual != RutaPantalla.Login.name &&
            (usarDosPaneles || rutaActual != RutaPantalla.Detalle.name)

    val loginViewModel: LoginViewModel = viewModel(factory = AppViewModelProvider.Factory)

    val navegarA: (String) -> Unit = { destino ->
        if (destino == RutaPantalla.Login.name) {
            loginViewModel.cerrarSesion()
        }
        navController.navigate(destino) {
            popUpTo(RutaPantalla.Buscar.name) { saveState = true }
            launchSingleTop = true
        }
    }

    Scaffold(
        bottomBar = {
            // 1. COMPACTA (< 600dp): Barra inferior
            if (tipoPantalla == TipoPantalla.COMPACTA && mostrarNavegacion) {
                BarraNavegacionInferior(
                    rutaActual = rutaActual,
                    rolActual = loginViewModel.rolActual,
                    alNavegar = navegarA
                )
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // 2. MEDIANA (600-839dp): NavigationRail compacto
            // 3. EXPANDIDA (>= 840dp): PermanentDrawerSheet completo
            if (mostrarNavegacion) {
                when (tipoPantalla) {
                    TipoPantalla.MEDIANA -> {
                        BarraNavegacionLateral(
                            rutaActual = rutaActual,
                            rolActual = loginViewModel.rolActual,
                            alNavegar = navegarA
                        )
                    }
                    TipoPantalla.EXPANDIDA -> {
                        BarraNavegacionPermanente(
                            rutaActual = rutaActual,
                            rolActual = loginViewModel.rolActual,
                            alNavegar = navegarA
                        )
                    }
                    TipoPantalla.COMPACTA -> { /* Ya se dibuja en bottomBar */ }
                }
            }

            NavHost(
                navController = navController,
                startDestination = RutaPantalla.Login.name,
                modifier = Modifier.weight(1f)
            ) {
                composable(route = RutaPantalla.Login.name) {
                    PantallaLogin(
                        codigoError = loginViewModel.codigoError,
                        cargando = loginViewModel.cargando,
                        alLimpiarError = { loginViewModel.limpiarError() },
                        alIniciarSesion = { user, pass ->
                            loginViewModel.iniciarSesion(user, pass) {
                                navController.navigate(RutaPantalla.Buscar.name) {
                                    popUpTo(RutaPantalla.Login.name) { inclusive = true }
                                }
                            }
                        },
                        alRegistrarse = { user, pass, rol ->
                            loginViewModel.registrarCuenta(user, pass, rol) {
                                navController.navigate(RutaPantalla.Buscar.name) {
                                    popUpTo(RutaPantalla.Login.name) { inclusive = true }
                                }
                            }
                        }
                    )
                }

                composable(route = RutaPantalla.Buscar.name) {
                    val buscadorViewModel: BuscadorViewModel = viewModel(factory = AppViewModelProvider.Factory)
                    val locales by buscadorViewModel.listaLocalesState.collectAsState()
                    val productos by buscadorViewModel.listaProductosState.collectAsState()

                    if (usarDosPaneles) {
                        val detalleViewModel: DetalleLocalViewModel = viewModel(factory = AppViewModelProvider.Factory)

                        LaunchedEffect(locales) {
                            if (detalleViewModel.localActual == null && locales.isNotEmpty()) {
                                detalleViewModel.mostrarLocal(locales.first())
                            }
                        }

                        Row(modifier = Modifier.fillMaxSize()) {
                            Box(modifier = Modifier.weight(1f)) {
                                ListaTalleres(
                                    locales = locales,
                                    productos = productos,
                                    alSeleccionarLocal = { local -> detalleViewModel.mostrarLocal(local) },
                                    alAlternarRuta = { local -> buscadorViewModel.alternarLocalEnMiRuta(local) }
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(1.dp)
                                    .background(Color(0xFFE0E0E0))
                            )
                            Box(modifier = Modifier.weight(pesoPanelDetalle)) {
                                val localActual = detalleViewModel.localActual
                                if (localActual != null) {
                                    PantallaDetalleLocal(
                                        local = localActual,
                                        productosDelLocal = productos.filter { it.idLocal == localActual.id },
                                        textoApiRuta = detalleViewModel.resultadoApiRuta,
                                        alAlternarRuta = { detalleViewModel.alternarEnMiRuta() },
                                        alRegresar = {},
                                        mostrarBotonRegresar = false
                                    )
                                }
                            }
                        }
                    } else {
                        ListaTalleres(
                            locales = locales,
                            productos = productos,
                            alSeleccionarLocal = { local ->
                                buscadorViewModel.seleccionarLocalParaDetalle(local)
                                navController.navigate(RutaPantalla.Detalle.name)
                            },
                            alAlternarRuta = { local ->
                                buscadorViewModel.alternarLocalEnMiRuta(local)
                            }
                        )
                    }
                }

                composable(route = RutaPantalla.MiRuta.name) {
                    val miRutaViewModel: MiRutaViewModel = viewModel(factory = AppViewModelProvider.Factory)
                    val localesEnMiRuta by miRutaViewModel.localesEnMiRutaState.collectAsState()

                    if (usarDosPaneles) {
                        val detalleViewModel: DetalleLocalViewModel = viewModel(factory = AppViewModelProvider.Factory)
                        val productos by detalleViewModel.productosState.collectAsState()

                        LaunchedEffect(localesEnMiRuta) {
                            if (detalleViewModel.localActual == null && localesEnMiRuta.isNotEmpty()) {
                                detalleViewModel.mostrarLocal(localesEnMiRuta.first())
                            }
                        }

                        Row(modifier = Modifier.fillMaxSize()) {
                            Box(modifier = Modifier.weight(1f)) {
                                PantallaMiRuta(
                                    localesEnRuta = localesEnMiRuta,
                                    alSeleccionarLocal = { local -> detalleViewModel.mostrarLocal(local) },
                                    alQuitarDeRuta = { local -> miRutaViewModel.quitarDeMiRuta(local) }
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(1.dp)
                                    .background(Color(0xFFE0E0E0))
                            )
                            Box(modifier = Modifier.weight(pesoPanelDetalle)) {
                                val localActual = detalleViewModel.localActual
                                if (localActual != null) {
                                    PantallaDetalleLocal(
                                        local = localActual,
                                        productosDelLocal = productos.filter { it.idLocal == localActual.id },
                                        textoApiRuta = detalleViewModel.resultadoApiRuta,
                                        alAlternarRuta = { detalleViewModel.alternarEnMiRuta() },
                                        alRegresar = {},
                                        mostrarBotonRegresar = false
                                    )
                                }
                            }
                        }
                    } else {
                        PantallaMiRuta(
                            localesEnRuta = localesEnMiRuta,
                            alSeleccionarLocal = { local ->
                                miRutaViewModel.seleccionarLocalParaDetalle(local)
                                navController.navigate(RutaPantalla.Detalle.name)
                            },
                            alQuitarDeRuta = { local ->
                                miRutaViewModel.quitarDeMiRuta(local)
                            }
                        )
                    }
                }

                composable(route = RutaPantalla.Detalle.name) {
                    val detalleViewModel: DetalleLocalViewModel = viewModel(factory = AppViewModelProvider.Factory)
                    val productos by detalleViewModel.productosState.collectAsState()

                    LaunchedEffect(Unit) {
                        detalleViewModel.cargarDetalleYCalcularRutaApi()
                    }

                    val localActual = detalleViewModel.localActual
                    if (localActual != null) {
                        PantallaDetalleLocal(
                            local = localActual,
                            productosDelLocal = productos.filter { it.idLocal == localActual.id },
                            textoApiRuta = detalleViewModel.resultadoApiRuta,
                            alAlternarRuta = { detalleViewModel.alternarEnMiRuta() },
                            alRegresar = { navController.navigateUp() }
                        )
                    }
                }

                composable(route = RutaPantalla.MiLocal.name) {
                    val miLocalViewModel: MiLocalViewModel = viewModel(factory = AppViewModelProvider.Factory)
                    val locales by miLocalViewModel.localesState.collectAsState()
                    val productos by miLocalViewModel.productosState.collectAsState()

                    val miTienda = locales.firstOrNull()
                    if (miTienda != null) {
                        PantallaMiLocal(
                            miLocal = miTienda,
                            misProductos = productos.filter { it.idLocal == miTienda.id },
                            alGuardarCambios = { nombre, pasillo, horario, may, men, env, lat, lon, imgRuta ->
                                miLocalViewModel.actualizarDatosMiLocal(
                                    miTienda, nombre, pasillo, horario, may, men, env, lat, lon, imgRuta
                                )
                            },
                            alAgregarPrenda = { prenda, precio, imgRuta ->
                                miLocalViewModel.agregarPrendaEscaparate(prenda, precio, miTienda, imgRuta)
                            },
                            alEliminarPrenda = { productoABorrar ->
                                miLocalViewModel.eliminarPrendaEscaparate(productoABorrar)
                            }
                        )
                    }
                }
            }
        }
    }
}
