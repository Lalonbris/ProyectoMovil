package com.example.proyecto.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabla 1: Guarda las tiendas y si están en el recorrido del comprador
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
    val enMiRuta: Boolean = false, // Controla el botón "+" de Armar Mi Ruta
    val vendeMayoreo: Boolean = true,
    val vendeMenudeo: Boolean = true,
    val haceEnvios: Boolean = false
)

// Tabla 2: Guarda las prendas para la búsqueda de productos
@Entity(tableName = "tabla_productos")
data class ProductoEntity(
    @PrimaryKey(autoGenerate = true) val idProducto: Int = 0,
    val idLocal: Int, // Conecta el producto con el ID de la tienda que lo vende
    val nombrePrenda: String,
    val nombreLocal: String,
    val precioMayoreo: String
)
