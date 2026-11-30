package com.example.proyecto.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R
import com.example.proyecto.components.ImagenConRespaldo
import com.example.proyecto.components.guardarImagenEnInterno
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.ui.theme.*

@Composable
fun PantallaMiLocal(
    miLocal: LocalEntity,
    misProductos: List<ProductoEntity>,
    alGuardarCambios: (String, String, String, Boolean, Boolean, Boolean, Double, Double, String) -> Unit,
    alAgregarPrenda: (String, String, String) -> Unit,
    alEliminarPrenda: (ProductoEntity) -> Unit
) {
    var nombre by remember(miLocal.id) { mutableStateOf(miLocal.nombre) }
    var pasillo by remember(miLocal.id) { mutableStateOf(miLocal.pasilloCalle) }
    var horario by remember(miLocal.id) { mutableStateOf(miLocal.horario) }
    var mayoreo by remember(miLocal.id) { mutableStateOf(miLocal.vendeMayoreo) }
    var menudeo by remember(miLocal.id) { mutableStateOf(miLocal.vendeMenudeo) }
    var envios by remember(miLocal.id) { mutableStateOf(miLocal.haceEnvios) }

    var nuevaPrendaNombre by remember { mutableStateOf("") }
    var nuevaPrendaPrecio by remember { mutableStateOf("") }
    var mensajeGuardado by remember { mutableStateOf(false) }

    val context = LocalContext.current
    var imagenLocalRuta by remember(miLocal.id) { mutableStateOf(miLocal.imagenRuta) }
    var nuevaPrendaImagenRuta by remember { mutableStateOf("") }

    val selectorFotoLocal = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            imagenLocalRuta = guardarImagenEnInterno(context, uri)
        }
    }

    val selectorFotoPrenda = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            nuevaPrendaImagenRuta = guardarImagenEnInterno(context, uri)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSlate)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.datos_mi_local),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = TextPrimaryDark
                    )
                    Text(
                        text = stringResource(R.string.gestion_mi_negocio),
                        color = TextSecondarySlate,
                        fontSize = 12.sp
                    )
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = BadgeAmberBg,
                    contentColor = BadgeAmberText
                ) {
                    Text(
                        text = stringResource(R.string.activo),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(R.string.informacion_basica), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextPrimaryDark)
                Spacer(modifier = Modifier.height(12.dp))

                Text(stringResource(R.string.nombre_del_local), fontWeight = FontWeight.SemiBold, color = TextPrimaryDark, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = SurfaceVariantLight,
                        focusedContainerColor = SurfaceWhite,
                        unfocusedBorderColor = BorderLight,
                        focusedBorderColor = PrimaryBlue
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(stringResource(R.string.numero_pasillo_calle), fontWeight = FontWeight.SemiBold, color = TextPrimaryDark, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = pasillo,
                    onValueChange = { pasillo = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = SurfaceVariantLight,
                        focusedContainerColor = SurfaceWhite,
                        unfocusedBorderColor = BorderLight,
                        focusedBorderColor = PrimaryBlue
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(stringResource(R.string.horario_de_atencion), fontWeight = FontWeight.SemiBold, color = TextPrimaryDark, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = horario,
                    onValueChange = { horario = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = SurfaceVariantLight,
                        focusedContainerColor = SurfaceWhite,
                        unfocusedBorderColor = BorderLight,
                        focusedBorderColor = PrimaryBlue
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))
                ImagenConRespaldo(
                    rutaImagen = imagenLocalRuta,
                    contentDescription = nombre,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        selectorFotoLocal.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Seleccionar Foto del Local")
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(R.string.novedades_escaparate), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextPrimaryDark)
                Text(stringResource(R.string.publica_prendas_ayuda), color = TextSecondarySlate, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = nuevaPrendaNombre,
                        onValueChange = { nuevaPrendaNombre = it },
                        placeholder = { Text("Ej. Sudadera Polar", color = TextMutedGray) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = SurfaceVariantLight,
                            focusedContainerColor = SurfaceWhite,
                            unfocusedBorderColor = BorderLight,
                            focusedBorderColor = PrimaryBlue
                        )
                    )
                    OutlinedTextField(
                        value = nuevaPrendaPrecio,
                        onValueChange = { nuevaPrendaPrecio = it },
                        placeholder = { Text("$150 MXN", color = TextMutedGray) },
                        modifier = Modifier.width(110.dp),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = SurfaceVariantLight,
                            focusedContainerColor = SurfaceWhite,
                            unfocusedBorderColor = BorderLight,
                            focusedBorderColor = PrimaryBlue
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (nuevaPrendaImagenRuta.isNotBlank()) {
                        ImagenConRespaldo(
                            rutaImagen = nuevaPrendaImagenRuta,
                            contentDescription = nuevaPrendaNombre,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            selectorFotoPrenda.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            if (nuevaPrendaImagenRuta.isBlank()) "Agregar Foto de la Prenda" else "✓ Foto lista (Cambiar)"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        alAgregarPrenda(nuevaPrendaNombre, nuevaPrendaPrecio, nuevaPrendaImagenRuta)
                        nuevaPrendaNombre = ""
                        nuevaPrendaPrecio = ""
                        nuevaPrendaImagenRuta = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(stringResource(R.string.publicar_prenda), fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(10.dp))
                misProductos.forEach { prod ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ImagenConRespaldo(
                                rutaImagen = prod.imagenRuta,
                                contentDescription = prod.nombrePrenda,
                                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp))
                            )
                            Text("${prod.nombrePrenda} (${prod.precioMayoreo})", fontSize = 13.sp, color = TextSecondarySlate)
                        }
                        TextButton(onClick = { alEliminarPrenda(prod) }) {
                            Text("Eliminar", color = Color.Red, fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(R.string.giros_servicios), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextPrimaryDark)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = mayoreo, onCheckedChange = { mayoreo = it })
                    Text(stringResource(R.string.venta_mayoreo), fontSize = 14.sp, color = TextPrimaryDark)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = menudeo, onCheckedChange = { menudeo = it })
                    Text(stringResource(R.string.menudeo), fontSize = 14.sp, color = TextPrimaryDark)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = envios, onCheckedChange = { envios = it })
                    Text(stringResource(R.string.envios_nacionales), fontSize = 14.sp, color = TextPrimaryDark)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (mensajeGuardado) {
            Text(
                text = stringResource(R.string.cambios_guardados),
                color = BadgeGreenText,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Button(
            onClick = {
                alGuardarCambios(nombre, pasillo, horario, mayoreo, menudeo, envios, miLocal.latitud, miLocal.longitud, imagenLocalRuta)
                mensajeGuardado = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
        ) {
            Text(stringResource(R.string.guardar_cambios), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}
