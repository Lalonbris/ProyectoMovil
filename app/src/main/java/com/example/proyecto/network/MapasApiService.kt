package com.example.proyecto.network

import com.example.proyecto.model.OsrmResponse
import com.example.proyecto.model.RegistroApiDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

// Definición del contrato REST con verbos HTTP (@GET, @POST, @PUT, @DELETE) de Retrofit
interface MapasApiService {

    // 1. RECUPERAR RUTA DEL MAPA (GET a la API de OSRM)
    @GET("route/v1/foot/{coordenadas}?overview=false")
    suspend fun obtenerRutaCaminando(
        @Path("coordenadas") coordenadas: String
    ): OsrmResponse

    // 2. LISTAR / VER REGISTROS DE LA WEB API (GET)
    @GET("https://jsonplaceholder.typicode.com/posts")
    suspend fun listarRegistrosWeb(): List<RegistroApiDto>

    // 3. AGREGAR UN REGISTRO A LA WEB API (POST)
    @POST("https://jsonplaceholder.typicode.com/posts")
    suspend fun agregarRegistroWeb(
        @Body nuevoRegistro: RegistroApiDto
    ): RegistroApiDto

    // 4. EDITAR UN REGISTRO EN LA WEB API (PUT)
    @PUT("https://jsonplaceholder.typicode.com/posts/{id}")
    suspend fun editarRegistroWeb(
        @Path("id") id: Int,
        @Body registroEditado: RegistroApiDto
    ): RegistroApiDto

    // 5. ELIMINAR UN REGISTRO EN LA WEB API (DELETE)
    @DELETE("https://jsonplaceholder.typicode.com/posts/{id}")
    suspend fun eliminarRegistroWeb(
        @Path("id") id: Int
    )
}
