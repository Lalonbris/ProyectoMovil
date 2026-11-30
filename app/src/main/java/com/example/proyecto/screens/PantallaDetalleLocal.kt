package com.example.proyecto.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R
import com.example.proyecto.components.ImagenConRespaldo
import com.example.proyecto.components.MapaInteractivoOsm
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.ui.theme.*

@Composable
fun PantallaDetalleLocal(
    local: LocalEntity,
    productosDelLocal: List<ProductoEntity>,
    textoApiRuta: String,
    alAlternarRuta: () -> Unit,
    alRegresar: () -> Unit,
    mostrarBotonRegresar: Boolean = true
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSlate)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (mostrarBotonRegresar) {
                IconButton(onClick = alRegresar) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.regresar),
                        tint = PrimaryBlue
                    )
                }
            } else {
                Spacer(modifier = Modifier.width(48.dp))
            }

            Text(
                text = stringResource(R.string.detalle_local_titulo),
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                color = TextPrimaryDark
            )
            Spacer(modifier = Modifier.width(48.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = BadgeGreenBg,
                contentColor = BadgeGreenText
            ) {
                Text(
                    text = stringResource(R.string.abierto_hoy),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = BadgeAmberBg,
                contentColor = BadgeAmberText
            ) {
                Text(
                    text = local.pasilloCalle,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = local.nombre,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 26.sp,
            color = TextPrimaryDark
        )
        Text(
            text = local.descripcion,
            fontSize = 14.sp,
            color = TextSecondarySlate
        )

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = BadgeBlueBg,
            border = BorderStroke(1.dp, Color(0xFFC7D2FE))
        ) {
            Text(
                text = textoApiRuta,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = BadgeBlueText,
                modifier = Modifier.padding(14.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, BorderLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            ImagenConRespaldo(
                rutaImagen = local.imagenRuta,
                contentDescription = local.nombre,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                border = BorderStroke(1.dp, BorderLight),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(stringResource(R.string.horario), color = TextMutedGray, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(local.horario, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextPrimaryDark)
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                border = BorderStroke(1.dp, BorderLight),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(stringResource(R.string.ubicacion), color = TextMutedGray, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(local.pasilloCalle, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextPrimaryDark)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = stringResource(R.string.escaparate_expres),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = TextPrimaryDark
        )
        Spacer(modifier = Modifier.height(8.dp))

        if (productosDelLocal.isEmpty()) {
            Text(
                text = stringResource(R.string.detalle_sin_prendas),
                fontSize = 13.sp,
                color = TextMutedGray,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        } else {
            productosDelLocal.forEach { prenda ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ImagenConRespaldo(
                                rutaImagen = prenda.imagenRuta,
                                contentDescription = prenda.nombrePrenda,
                                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(8.dp))
                            )
                            Text(prenda.nombrePrenda, fontWeight = FontWeight.SemiBold, color = TextPrimaryDark)
                        }
                        Text(prenda.precioMayoreo, fontWeight = FontWeight.Bold, color = AccentEmerald)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = stringResource(R.string.mapa_recorrido),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = TextPrimaryDark
        )
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 2.dp,
            border = BorderStroke(1.dp, BorderLight)
        ) {
            MapaInteractivoOsm(
                locales = listOf(local),
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = alAlternarRuta,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (local.enMiRuta) AccentEmerald else PrimaryBlue
            ),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
        ) {
            Text(
                text = if (local.enMiRuta) stringResource(R.string.guardado_en_mi_ruta) else stringResource(R.string.agregar_a_mi_ruta),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Color.White
            )
        }
    }
}
