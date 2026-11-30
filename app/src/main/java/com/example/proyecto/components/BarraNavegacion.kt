package com.example.proyecto.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R
import com.example.proyecto.RutaPantalla
import com.example.proyecto.ui.theme.*

@Composable
fun BarraNavegacionInferior(
    rutaActual: String?,
    rolActual: String,
    alNavegar: (String) -> Unit
) {
    NavigationBar(
        containerColor = SurfaceWhite,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = stringResource(R.string.Buscar)) },
            label = { Text(stringResource(R.string.Buscar)) },
            selected = rutaActual == RutaPantalla.Buscar.name,
            onClick = { alNavegar(RutaPantalla.Buscar.name) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                indicatorColor = BadgeBlueBg,
                unselectedIconColor = TextSecondarySlate,
                unselectedTextColor = TextSecondarySlate
            )
        )

        if (rolActual == "COMPRADOR") {
            NavigationBarItem(
                icon = { Icon(Icons.Default.Map, contentDescription = stringResource(R.string.mi_ruta)) },
                label = { Text(stringResource(R.string.mi_ruta)) },
                selected = rutaActual == RutaPantalla.MiRuta.name,
                onClick = { alNavegar(RutaPantalla.MiRuta.name) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = PrimaryBlue,
                    selectedTextColor = PrimaryBlue,
                    indicatorColor = BadgeBlueBg,
                    unselectedIconColor = TextSecondarySlate,
                    unselectedTextColor = TextSecondarySlate
                )
            )
        } else {
            NavigationBarItem(
                icon = { Icon(Icons.Default.Store, contentDescription = stringResource(R.string.mi_local)) },
                label = { Text(stringResource(R.string.mi_local)) },
                selected = rutaActual == RutaPantalla.MiLocal.name,
                onClick = { alNavegar(RutaPantalla.MiLocal.name) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = PrimaryBlue,
                    selectedTextColor = PrimaryBlue,
                    indicatorColor = BadgeBlueBg,
                    unselectedIconColor = TextSecondarySlate,
                    unselectedTextColor = TextSecondarySlate
                )
            )
        }

        NavigationBarItem(
            icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = stringResource(R.string.nav_salir)) },
            label = { Text(stringResource(R.string.nav_salir)) },
            selected = false,
            onClick = { alNavegar(RutaPantalla.Login.name) },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = TextSecondarySlate,
                unselectedTextColor = TextSecondarySlate
            )
        )
    }
}

@Composable
fun BarraNavegacionLateral(
    rutaActual: String?,
    rolActual: String,
    alNavegar: (String) -> Unit
) {
    NavigationRail(
        containerColor = SurfaceWhite,
        header = {
            Text(
                text = "MGL",
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }
    ) {
        NavigationRailItem(
            icon = { Icon(Icons.Default.Search, contentDescription = stringResource(R.string.Buscar)) },
            label = { Text(stringResource(R.string.Buscar)) },
            selected = rutaActual == RutaPantalla.Buscar.name,
            onClick = { alNavegar(RutaPantalla.Buscar.name) }
        )

        if (rolActual == "COMPRADOR") {
            NavigationRailItem(
                icon = { Icon(imageVector = Icons.Default.Map, contentDescription = null) },
                label = { Text(stringResource(id = R.string.mi_ruta)) },
                selected = rutaActual == RutaPantalla.MiRuta.name,
                onClick = { alNavegar(RutaPantalla.MiRuta.name) }
            )
        } else {
            NavigationRailItem(
                icon = { Icon(imageVector = Icons.Default.Store, contentDescription = null) },
                label = { Text(stringResource(id = R.string.mi_local)) },
                selected = rutaActual == RutaPantalla.MiLocal.name,
                onClick = { alNavegar(RutaPantalla.MiLocal.name) }
            )
        }

        NavigationRailItem(
            icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = stringResource(R.string.nav_salir)) },
            label = { Text(stringResource(R.string.nav_salir)) },
            selected = false,
            onClick = { alNavegar(RutaPantalla.Login.name) }
        )
    }
}

@Composable
fun BarraNavegacionPermanente(
    rutaActual: String?,
    rolActual: String,
    alNavegar: (String) -> Unit
) {
    PermanentDrawerSheet(
        modifier = Modifier.width(220.dp),
        drawerContainerColor = Color.White
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.app_name),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color(0xFF00236F),
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )

        NavigationDrawerItem(
            icon = { Icon(Icons.Default.Search, contentDescription = null) },
            label = { Text(stringResource(R.string.Buscar)) },
            selected = rutaActual == RutaPantalla.Buscar.name,
            onClick = { alNavegar(RutaPantalla.Buscar.name) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        if (rolActual == "COMPRADOR") {
            NavigationDrawerItem(
                icon = { Icon(Icons.Default.Map, contentDescription = null) },
                label = { Text(stringResource(R.string.mi_ruta)) },
                selected = rutaActual == RutaPantalla.MiRuta.name,
                onClick = { alNavegar(RutaPantalla.MiRuta.name) },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        } else {
            NavigationDrawerItem(
                icon = { Icon(Icons.Default.Store, contentDescription = null) },
                label = { Text(stringResource(R.string.mi_local)) },
                selected = rutaActual == RutaPantalla.MiLocal.name,
                onClick = { alNavegar(RutaPantalla.MiLocal.name) },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        NavigationDrawerItem(
            icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_salir)) },
            selected = false,
            onClick = { alNavegar(RutaPantalla.Login.name) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
    }
}
