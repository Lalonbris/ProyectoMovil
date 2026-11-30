package com.example.proyecto.data

import android.content.Context
import com.example.proyecto.network.MapasApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.proyecto.network.FirebaseApiService

interface AppContainer {
    val localRutaRepository: LocalRutaRepository
    val remoteRutaRepository: RemoteRutaRepository
    val rutaRepository: RutaRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val baseUrl = "https://router.project-osrm.org/"
    private val firebaseBaseUrl = "https://rutatextil-default-rtdb.firebaseio.com/"

    // Configuración del cliente Retrofit para OSRM (Mapas)
    private val retrofitMapas: Retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(baseUrl)
        .build()

    private val retrofitMapasService: MapasApiService by lazy {
        retrofitMapas.create(MapasApiService::class.java)
    }

    // Configuración del cliente Retrofit para Firebase
    private val firebaseRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(firebaseBaseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val firebaseApiService: FirebaseApiService by lazy {
        firebaseRetrofit.create(FirebaseApiService::class.java)
    }

    // Instancia del Repository de almacenamiento local (Room - SQLite)
    override val localRutaRepository: LocalRutaRepository by lazy {
        LocalRutaRepository(AppDatabase.obtenerBaseDeDatos(context).rutaDao())
    }

    // Instancia del Repository remoto (OSRM + Firebase)
    override val remoteRutaRepository: RemoteRutaRepository by lazy {
        RemoteRutaRepository(
            mapasApiService = retrofitMapasService,
            firebaseApiService = firebaseApiService
        )
    }

    // Repository principal con estrategia de datos unificada (Local + Remote)
    override val rutaRepository: RutaRepository by lazy {
        OfflineYRedRutaRepository(
            localRepository = localRutaRepository,
            remoteRepository = remoteRutaRepository
        )
    }
}
