package com.example.proyecto.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.R
import com.example.proyecto.ui.theme.*

@Composable
fun PantallaLogin(
    codigoError: String?,
    cargando: Boolean,
    alLimpiarError: () -> Unit,
    alIniciarSesion: (String, String) -> Unit,
    alRegistrarse: (String, String, String) -> Unit
) {
    var modoRegistro by remember { mutableStateOf(false) }
    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rolRegistro by remember { mutableStateOf("COMPRADOR") }

    val textoError = when (codigoError) {
        "CAMPOS_VACIOS" -> stringResource(R.string.login_error_vacios)
        "PASSWORD_CORTA" -> stringResource(R.string.login_error_password)
        "CREDENCIALES_INVALIDAS" -> stringResource(R.string.login_error_credenciales)
        "USUARIO_EXISTE" -> stringResource(R.string.login_error_existe)
        else -> null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(Color(0xFF4CAE4F), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = stringResource(R.string.app_name),
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(stringResource(R.string.app_name), fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(
            text = if (modoRegistro) {
                stringResource(R.string.login_crear_cuenta)
            } else {
                stringResource(R.string.login_iniciar)
            },
            fontSize = 14.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEDEDED), RoundedCornerShape(28.dp))
                .padding(24.dp)
        ) {
            Text(stringResource(R.string.login_usuario), fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = usuario,
                onValueChange = {
                    usuario = it
                    alLimpiarError()
                },
                placeholder = { Text("comprador / vendedor") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(stringResource(R.string.login_password), fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    alLimpiarError()
                },
                placeholder = { Text("••••") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            if (modoRegistro) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(stringResource(R.string.login_tipo_cuenta), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilterChip(
                        selected = rolRegistro == "COMPRADOR",
                        onClick = { rolRegistro = "COMPRADOR" },
                        label = { Text(stringResource(R.string.rol_comprador)) },
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = rolRegistro == "VENDEDOR",
                        onClick = { rolRegistro = "VENDEDOR" },
                        label = { Text(stringResource(R.string.rol_vendedor)) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (textoError != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = textoError,
                    color = Color(0xFFBA1A1A),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (modoRegistro) {
                        alRegistrarse(usuario, password, rolRegistro)
                    } else {
                        alIniciarSesion(usuario, password)
                    }
                },
                enabled = !cargando,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00236F)),
                shape = RoundedCornerShape(24.dp)
            ) {
                if (cargando) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text(
                        text = if (modoRegistro) {
                            stringResource(R.string.login_crear_cuenta)
                        } else {
                            stringResource(R.string.login_iniciar)
                        },
                        fontSize = 15.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = {
                    modoRegistro = !modoRegistro
                    alLimpiarError()
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = if (modoRegistro) {
                        stringResource(R.string.login_con_cuenta)
                    } else {
                        stringResource(R.string.login_sin_cuenta)
                    },
                    color = Color(0xFF00236F),
                    fontSize = 13.sp
                )
            }
        }
    }
}
