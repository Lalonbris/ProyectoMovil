package com.example.proyecto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.proyecto.R

@Composable
fun PantallaMiLocal(navController: NavController? = null) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9FB))
            .verticalScroll(rememberScrollState())
            .padding(top = 40.dp, bottom = 24.dp, start = 16.dp, end = 16.dp)
    ) {

        // Sección 1: Datos de mi local
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Datos de mi Local", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Gestión de punto de venta textil", color = Color.Gray, fontSize = 12.sp)
            }
            Box(
                modifier = Modifier
                    .background(Color(0xFFFFEDD5), RoundedCornerShape(16.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text("ACTIVO", color = Color(0xFF9A3412), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección 2: Catálogo e imagen
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_background),
                    contentDescription = "Imagen Local",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Text(
                    text = "Zona Centro Uriangato",
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp)
                        .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                        .padding(4.dp),
                    fontSize = 12.sp
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("ESTATUS DE CATÁLOGO", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("Visible en Ruta Textil", color = Color(0xFF1E3A8A), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Box(
                    modifier = Modifier
                        .background(Color(0xFFE5E7EB), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Cambiar", fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección 3: Información básica
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Text("Información Básica", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(12.dp))

            Text("Nombre del local", fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A), fontSize = 12.sp)
            OutlinedTextField(
                value = "Creaciones El Sur",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Text("Visible para compradores mayoristas", color = Color.Gray, fontSize = 10.sp)

            Spacer(modifier = Modifier.height(12.dp))

            Text("Número de pasillo o calle", fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A), fontSize = 12.sp)
            OutlinedTextField(
                value = "Pasillo 4, Local 118",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Text("Ubicación exacta para guiar en tianguis o ruta", color = Color.Gray, fontSize = 10.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección 4: Horario de atención
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Horario de Atención", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("08:00 AM - 04:00 PM", color = Color(0xFF1E3A8A), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF3F4F6), RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Column {
                    Text("Lunes a Domingo", color = Color(0xFF9A3412), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White, RoundedCornerShape(8.dp))
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Seleccionar Horario", color = Color(0xFF1E3A8A), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección 5: Giros y servicios rápidos
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Text("Giros y Servicios Rápidos", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Indica tus modalidades de venta", color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Checkbox(checked = true, onCheckedChange = {}, colors = CheckboxDefaults.colors(checkedColor = Color(0xFF1E3A8A)))
                Column {
                    Text("Venta por Mayoreo", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Precios especiales a partir de 6 o 12 piezas", color = Color.Gray, fontSize = 10.sp)
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Checkbox(checked = true, onCheckedChange = {}, colors = CheckboxDefaults.colors(checkedColor = Color(0xFF1E3A8A)))
                Column {
                    Text("Menudeo", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Venta individual abierta a visitantes", color = Color.Gray, fontSize = 10.sp)
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Checkbox(checked = false, onCheckedChange = {}, colors = CheckboxDefaults.colors(checkedColor = Color(0xFF1E3A8A)))
                Column {
                    Text("Envíos Nacionales", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Despacho desde terminal Moroleón", color = Color.Gray, fontSize = 10.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección 6: Botón guardar local
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1E3A8A), RoundedCornerShape(12.dp))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Guardar Local", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}
