package com.example.proyecto.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_locales")
data class LocalEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val descripcion: String,
    val pasilloCalle: String,
    val horario: String,
    val distanciaTexto: String,
    val latitud: Double,
    val longitud: Double,
    val enMiRuta: Boolean = false,
    val vendeMayoreo: Boolean = true,
    val vendeMenudeo: Boolean = true,
    val haceEnvios: Boolean = false,
    val imagenRuta: String = ""
)

@Entity(tableName = "tabla_productos")
data class ProductoEntity(
    @PrimaryKey(autoGenerate = true) val idProducto: Int = 0,
    val idLocal: Int,
    val nombrePrenda: String,
    val nombreLocal: String,
    val precioMayoreo: String,
    val imagenRuta: String = ""
)
