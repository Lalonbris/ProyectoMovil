package com.example.proyecto.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.MultimediaEntity
import com.example.proyecto.model.NotificacionEntity
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.model.UsuarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RutaDao {
    @Query("SELECT * FROM tabla_locales")
    fun obtenerTodosLosLocales(): Flow<List<LocalEntity>>

    @Query("SELECT * FROM tabla_locales WHERE enMiRuta = 1")
    fun obtenerLocalesEnMiRuta(): Flow<List<LocalEntity>>

    @Query("SELECT * FROM tabla_productos")
    fun obtenerTodosLosProductos(): Flow<List<ProductoEntity>>

    @Update
    suspend fun actualizarLocal(local: LocalEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProducto(producto: ProductoEntity)

    @Query("SELECT COUNT(*) FROM tabla_locales")
    suspend fun contarLocales(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVariosLocales(locales: List<LocalEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVariosProductos(productos: List<ProductoEntity>)

    @Delete
    suspend fun eliminarProducto(producto: ProductoEntity)

    @Query("SELECT * FROM tabla_multimedia WHERE idLocal = :idLocal")
    fun obtenerMultimediaDeLocal(idLocal: Int): Flow<List<MultimediaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarMultimedia(multimedia: MultimediaEntity)

    @Delete
    suspend fun eliminarMultimedia(multimedia: MultimediaEntity)

    @Query("SELECT * FROM tabla_notificaciones")
    fun obtenerTodasLasNotificaciones(): Flow<List<NotificacionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarNotificacion(notificacion: NotificacionEntity)

    @Delete
    suspend fun eliminarNotificacion(notificacion: NotificacionEntity)

    @Query("SELECT * FROM tabla_locales")
    suspend fun obtenerLocalesDirecto(): List<LocalEntity>

    @Query("SELECT * FROM tabla_productos")
    suspend fun obtenerProductosDirecto(): List<ProductoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarOActualizarLocal(local: LocalEntity)

    @Query("SELECT * FROM tabla_usuarios WHERE usuario = :usuario AND password = :password LIMIT 1")
    suspend fun iniciarSesion(usuario: String, password: String): UsuarioEntity?

    @Query("SELECT * FROM tabla_usuarios WHERE usuario = :usuario LIMIT 1")
    suspend fun buscarUsuario(usuario: String): UsuarioEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun registrarUsuario(usuario: UsuarioEntity)

    @Query("SELECT COUNT(*) FROM tabla_usuarios")
    suspend fun contarUsuarios(): Int
}
