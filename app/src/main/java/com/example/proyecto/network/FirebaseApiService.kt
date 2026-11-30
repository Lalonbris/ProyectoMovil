package com.example.proyecto.network

import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.model.UsuarioEntity
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface FirebaseApiService {

    @GET("locales.json")
    suspend fun obtenerLocales(): Map<String, LocalEntity>?

    @PUT("locales/local_{id}.json")
    suspend fun guardarLocal(
        @Path("id") id: Int,
        @Body local: LocalEntity
    ): LocalEntity

    @GET("productos.json")
    suspend fun obtenerProductos(): Map<String, ProductoEntity>?

    @POST("productos.json")
    suspend fun publicarProducto(
        @Body producto: ProductoEntity
    ): Map<String, String>

    @DELETE("productos/{firebaseKey}.json")
    suspend fun eliminarProducto(
        @Path("firebaseKey") firebaseKey: String
    )

    @GET("usuarios.json")
    suspend fun obtenerUsuarios(): Map<String, UsuarioEntity>?

    @PUT("usuarios/{usuario}.json")
    suspend fun guardarUsuario(
        @Path("usuario") usuario: String,
        @Body datos: UsuarioEntity
    ): UsuarioEntity
}
