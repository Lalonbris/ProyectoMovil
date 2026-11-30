package com.example.proyecto.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R
import com.example.proyecto.components.ImagenConRespaldo
import com.example.proyecto.components.MapaInteractivoOsm
import com.example.proyecto.components.TarjetaTaller
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.ui.theme.*

@Composable
fun ListaTalleres(
    locales: List<LocalEntity>,
    productos: List<ProductoEntity>,
    alSeleccionarLocal: (LocalEntity) -> Unit,
    alAlternarRuta: (LocalEntity) -> Unit
) {
    var textoBusqueda by remember { mutableStateOf("") }
    var apartadoActivo by remember { mutableStateOf("LOCALES") }

    val localesFiltrados = locales.filter {
        it.nombre.contains(textoBusqueda, ignoreCase = true) ||
                it.descripcion.contains(textoBusqueda, ignoreCase = true)
    }

    val productosFiltrados = productos.filter {
        it.nombrePrenda.contains(textoBusqueda, ignoreCase = true) ||
                it.nombreLocal.contains(textoBusqueda, ignoreCase = true)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSlate)
            .padding(top = 16.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "Ruta Textil • MGL - URI",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 22.sp,
                    color = TextPrimaryDark
                )
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = textoBusqueda,
                    onValueChange = { textoBusqueda = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(stringResource(R.string.buscar_placeholder), color = TextMutedGray) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = stringResource(R.string.Buscar), tint = TextSecondarySlate) },
                    trailingIcon = {
                        if (textoBusqueda.isNotEmpty()) {
                            IconButton(onClick = { textoBusqueda = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Limpiar", tint = TextSecondarySlate)
                            }
                        }
                    },
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = SurfaceWhite,
                        focusedContainerColor = SurfaceWhite,
                        unfocusedBorderColor = BorderLight,
                        focusedBorderColor = PrimaryBlue
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = apartadoActivo == "LOCALES",
                        onClick = { apartadoActivo = "LOCALES" },
                        label = {
                            Text(
                                "${stringResource(R.string.locales_tab)} (${localesFiltrados.size})",
                                fontWeight = if (apartadoActivo == "LOCALES") FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = SurfaceWhite,
                            containerColor = SurfaceWhite,
                            labelColor = TextSecondarySlate
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = BorderLight,
                            selectedBorderColor = PrimaryBlue,
                            enabled = true,
                            selected = apartadoActivo == "LOCALES"
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )

                    FilterChip(
                        selected = apartadoActivo == "PRODUCTOS",
                        onClick = { apartadoActivo = "PRODUCTOS" },
                        label = {
                            Text(
                                "${stringResource(R.string.productos_tab)} (${productosFiltrados.size})",
                                fontWeight = if (apartadoActivo == "PRODUCTOS") FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = SurfaceWhite,
                            containerColor = SurfaceWhite,
                            labelColor = TextSecondarySlate
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = BorderLight,
                            selectedBorderColor = PrimaryBlue,
                            enabled = true,
                            selected = apartadoActivo == "PRODUCTOS"
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        if (apartadoActivo == "LOCALES") {
            items(localesFiltrados, key = { it.id }) { local ->
                TarjetaTaller(
                    nombre = local.nombre,
                    descripcion = local.descripcion,
                    distancia = local.distanciaTexto,
                    enMiRuta = local.enMiRuta,
                    imagenRuta = local.imagenRuta,
                    alHacerClicTarjeta = { alSeleccionarLocal(local) },
                    alHacerClicRuta = { alAlternarRuta(local) }
                )
            }
        } else {
            items(productosFiltrados, key = { it.idProducto }) { producto ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp, horizontal = 16.dp)
                        .clickable {
                            val localDuenio = locales.find { it.id == producto.idLocal } ?: locales.firstOrNull()
                            if (localDuenio != null) alSeleccionarLocal(localDuenio)
                        },
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ImagenConRespaldo(
                                rutaImagen = producto.imagenRuta,
                                contentDescription = producto.nombrePrenda,
                                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp))
                            )
                            Column {
                                Text(
                                    text = producto.nombrePrenda,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = TextPrimaryDark
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = stringResource(R.string.vendido_por, producto.nombreLocal),
                                    fontSize = 13.sp,
                                    color = TextSecondarySlate
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = BadgeGreenBg,
                            contentColor = BadgeGreenText
                        ) {
                            Text(
                                text = producto.precioMayoreo,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaMiRuta(
    localesEnRuta: List<LocalEntity>,
    alSeleccionarLocal: (LocalEntity) -> Unit,
    alQuitarDeRuta: (LocalEntity) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSlate)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.mi_ruta_titulo),
            fontWeight = FontWeight.ExtraBold,
            fontSize = 24.sp,
            color = TextPrimaryDark
        )
        Text(
            text = stringResource(R.string.mi_ruta_subtitulo, localesEnRuta.size),
            fontSize = 13.sp,
            color = TextSecondarySlate
        )
        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 2.dp,
            border = BorderStroke(1.dp, BorderLight)
        ) {
            if (localesEnRuta.isNotEmpty()) {
                MapaInteractivoOsm(
                    locales = localesEnRuta,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(SurfaceVariantLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.agregar_ruta_ayuda),
                        color = TextSecondarySlate,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(localesEnRuta, key = { it.id }) { local ->
                TarjetaTaller(
                    nombre = local.nombre,
                    descripcion = local.pasilloCalle,
                    distancia = local.distanciaTexto,
                    enMiRuta = true,
                    imagenRuta = local.imagenRuta,
                    alHacerClicTarjeta = { alSeleccionarLocal(local) },
                    alHacerClicRuta = { alQuitarDeRuta(local) }
                )
            }
        }
    }
}
