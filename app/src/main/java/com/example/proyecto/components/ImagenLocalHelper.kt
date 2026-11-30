package com.example.proyecto.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.proyecto.R
import java.io.File
import java.io.FileOutputStream

// 1. Guarda la foto en la memoria interna del teléfono
fun guardarImagenEnInterno(context: Context, uri: Uri): String {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return ""
        val bitmapOriginal = BitmapFactory.decodeStream(inputStream)
        inputStream.close()
        if (bitmapOriginal == null) return ""

        // Redimensiona a máx. 800 px para cuidar la memoria del teléfono
        val maxLado = 800
        val escala = minOf(
            maxLado.toFloat() / bitmapOriginal.width,
            maxLado.toFloat() / bitmapOriginal.height,
            1f
        )
        val bitmapFinal = if (escala < 1f) {
            Bitmap.createScaledBitmap(
                bitmapOriginal,
                (bitmapOriginal.width * escala).toInt(),
                (bitmapOriginal.height * escala).toInt(),
                true
            )
        } else {
            bitmapOriginal
        }

        val archivo = File(context.filesDir, "foto_${System.currentTimeMillis()}.jpg")
        FileOutputStream(archivo).use { out ->
            bitmapFinal.compress(Bitmap.CompressFormat.JPEG, 85, out)
        }
        archivo.absolutePath
    } catch (_: Exception) {
        ""
    }
}

// 2. Muestra la imagen, y si no hay, pinta la verde genérica
@Composable
fun ImagenConRespaldo(
    rutaImagen: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val bitmap = remember(rutaImagen) {
        if (rutaImagen.isNotBlank() && File(rutaImagen).exists()) {
            BitmapFactory.decodeFile(rutaImagen)
        } else {
            null
        }
    }

    if (bitmap != null) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
    } else {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
    }
}
