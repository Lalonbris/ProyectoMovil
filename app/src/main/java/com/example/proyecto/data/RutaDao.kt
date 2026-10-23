package com.example.proyecto.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.ProductoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RutaDao {
    // 1. Obtener todos los locales
    @Query("SELECT * FROM tabla_locales")
    fun obtenerTodosLosLocales(): Flow<List<LocalEntity>>

    // 2. Obtener solo los locales que el comprador agregó a "Mi Ruta"
    @Query("SELECT * FROM tabla_locales WHERE enMiRuta = 1")
    fun obtenerLocalesEnMiRuta(): Flow<List<LocalEntity>>

    // 3. Obtener todos los productos del Escaparate Exprés
    @Query("SELECT * FROM tabla_productos")
    fun obtenerTodosLosProductos(): Flow<List<ProductoEntity>>

    // 4. Actualizar un local
    @Update
    suspend fun actualizarLocal(local: LocalEntity)

    // 5. Agregar un nuevo producto desde el Escaparate Exprés del vendedor
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProducto(producto: ProductoEntity)

    // 6. Funciones para precargar los datos de prueba
    @Query("SELECT COUNT(*) FROM tabla_locales")
    suspend fun contarLocales(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVariosLocales(locales: List<LocalEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVariosProductos(productos: List<ProductoEntity>)
}
