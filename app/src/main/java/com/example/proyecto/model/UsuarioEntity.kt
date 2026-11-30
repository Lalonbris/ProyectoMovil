package com.example.proyecto.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_usuarios")
data class UsuarioEntity(
    @PrimaryKey val usuario: String,
    val password: String,
    val rol: String // "COMPRADOR" o "VENDEDOR"
)
