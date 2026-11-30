package com.example.proyecto.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocationAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.ui.theme.*

@Composable
fun TarjetaTaller(
    nombre: String,
    descripcion: String,
    distancia: String,
    enMiRuta: Boolean = false,
    imagenRuta: String = "",
    alHacerClicTarjeta: () -> Unit = {},
    alHacerClicRuta: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 16.dp)
            .clickable { alHacerClicTarjeta() },
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BorderLight)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ImagenConRespaldo(
                rutaImagen = imagenRuta,
                contentDescription = nombre,
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceVariantLight)
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = nombre,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = TextPrimaryDark
                )
                Text(
                    text = descripcion,
                    fontSize = 13.sp,
                    color = TextSecondarySlate,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = BadgeAmberBg,
                    contentColor = BadgeAmberText
                ) {
                    Text(
                        text = distancia,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            IconButton(
                onClick = alHacerClicRuta,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = if (enMiRuta) Icons.Default.CheckCircle else Icons.Default.AddLocationAlt,
                    contentDescription = "Agregar a Mi Ruta",
                    tint = if (enMiRuta) AccentEmerald else PrimaryBlue,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}
