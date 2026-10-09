package com.example.proyecto.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R

@Composable
fun TarjetaTaller(
    nombre: String,
    descripcion: String,
    distancia: String,
    alHacerClic: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp)
            .background(
                color = Color(0xFFF3F4F6),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(12.dp)
            .clickable(onClick = alHacerClic)
    ) {
        // Imagen del taller
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = "Imagen del taller",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(80.dp)
                .background(
                    color = Color.LightGray,
                    shape = RoundedCornerShape(8.dp)
                )
                .clip(RoundedCornerShape(8.dp))
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Información principal
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = nombre,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF00236F)
            )
            Text(
                text = descripcion,
                fontSize = 14.sp,
                color = Color.DarkGray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Etiqueta de distancia
            Box(
                modifier = Modifier
                    .background(
                        color = Color(0xFFE5E7EB),
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = distancia,
                    fontSize = 12.sp,
                    color = Color.Black
                )
            }
        }
    }
}
