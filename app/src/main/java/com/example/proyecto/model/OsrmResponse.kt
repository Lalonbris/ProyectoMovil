package com.example.proyecto.model

import com.google.gson.annotations.SerializedName

// Respuesta principal del JSON de la API OSRM
data class OsrmResponse(
        @SerializedName("routes") val rutas: List<RutaDto> = emptyList()
)

data class RutaDto(
        @SerializedName("distance") val distanciaMetros: Double,
        @SerializedName("duration") val duracionSegundos: Double
)
// Modelo JSON para enviar y recibir datos de locales/prendas en la Web API
data class RegistroApiDto(
        @SerializedName("id") val id: Int = 0,
        @SerializedName("title") val nombre: String,
        @SerializedName("body") val detalle: String,
        @SerializedName("userId") val idLocal: Int = 1
)