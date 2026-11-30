package com.example.proyecto.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_multimedia")
data class MultimediaEntity(
    @PrimaryKey(autoGenerate = true) val idMultimedia: Int = 0,
    val idLocal: Int,
    val urlImagen: String
)
