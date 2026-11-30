package com.example.proyecto.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.MultimediaEntity
import com.example.proyecto.model.NotificacionEntity
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.model.UsuarioEntity

@Database(
    entities = [
        LocalEntity::class,
        ProductoEntity::class,
        MultimediaEntity::class,
        NotificacionEntity::class,
        UsuarioEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun rutaDao(): RutaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerBaseDeDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ruta_textil_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        suspend fun precargarDatosIniciales(dao: RutaDao) {
            if (dao.contarLocales() == 0) {
                val localesIniciales = listOf(
                    LocalEntity(
                        id = 1,
                        nombre = "Creaciones El Sur",
                        descripcion = "Suéter tejido fino, cárdigans y mayoreo escolar.",
                        pasilloCalle = "Pasillo 4, Local 118",
                        horario = "08:00 AM - 04:00 PM",
                        distanciaTexto = "A 5 min caminando",
                        latitud = 20.1418,
                        longitud = -101.1792,
                        enMiRuta = true,
                        vendeMayoreo = true,
                        vendeMenudeo = true,
                        haceEnvios = false
                    ),
                    LocalEntity(
                        id = 2,
                        nombre = "Pantalones Uriangato",
                        descripcion = "Mezclilla stretch, gabardina industrial y bermudas.",
                        pasilloCalle = "Local 42, Zona Centro",
                        horario = "08:00 AM - 05:00 PM",
                        distanciaTexto = "A 8 min (450 m)",
                        latitud = 20.1435,
                        longitud = -101.1770,
                        enMiRuta = false
                    ),
                    LocalEntity(
                        id = 3,
                        nombre = "Tejidos Moroleón",
                        descripcion = "Chalecos jacquard, cuellos de tortuga y ensambles.",
                        pasilloCalle = "Pasaje 3, Av. Morelos",
                        horario = "09:00 AM - 04:30 PM",
                        distanciaTexto = "A 12 min caminando",
                        latitud = 20.1398,
                        longitud = -101.1825,
                        enMiRuta = true
                    )
                )

                val productosIniciales = listOf(
                    ProductoEntity(1, 1, "Suéter Tejido Fino Dama", "Creaciones El Sur", "$145 MXN"),
                    ProductoEntity(2, 1, "Cárdigan Escolar Azul", "Creaciones El Sur", "$120 MXN"),
                    ProductoEntity(3, 2, "Pantalón Mezclilla Stretch", "Pantalones Uriangato", "$190 MXN"),
                    ProductoEntity(4, 3, "Chaleco Jacquard Invierno", "Tejidos Moroleón", "$160 MXN")
                )

                dao.insertarVariosLocales(localesIniciales)
                dao.insertarVariosProductos(productosIniciales)
            }
        }
    }
}
