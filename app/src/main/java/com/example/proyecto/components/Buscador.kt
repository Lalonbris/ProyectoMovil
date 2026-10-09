package com.example.proyecto.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R

@Composable
fun Buscador(modifier: Modifier = Modifier) {
    // Campo de búsqueda
    TextField(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(50.dp)
            )
            .padding(horizontal = 16.dp, vertical = 8.dp),
        value = "",
        onValueChange = {},
        singleLine = true,
        label = {
            Text(
                stringResource(R.string.Buscar),
                color = Color.Gray,
                fontSize = 16.sp
            )
        }
    )
}
