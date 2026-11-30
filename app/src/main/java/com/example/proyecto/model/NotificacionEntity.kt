package com.example.proyecto.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_notificaciones")
data class NotificacionEntity(
    @PrimaryKey(autoGenerate = true) val idNotificacion: Int = 0,
    val titulo: String,
    val mensaje: String
)
