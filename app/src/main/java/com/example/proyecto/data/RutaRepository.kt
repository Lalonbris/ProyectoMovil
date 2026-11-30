package com.example.proyecto.data

import com.example.proyecto.model.LocalEntity
import com.example.proyecto.model.OsrmResponse
import com.example.proyecto.model.ProductoEntity
import com.example.proyecto.model.UsuarioEntity
import com.example.proyecto.network.FirebaseApiService
import com.example.proyecto.network.MapasApiService
import kotlinx.coroutines.flow.Flow

class LocalRutaRepository(private val rutaDao: RutaDao) {

    fun obtenerTodosLosLocalesStream(): Flow<List<LocalEntity>> =
        rutaDao.obtenerTodosLosLocales()

    fun obtenerLocalesEnMiRutaStream(): Flow<List<LocalEntity>> =
        rutaDao.obtenerLocalesEnMiRuta()

    fun obtenerTodosLosProductosStream(): Flow<List<ProductoEntity>> =
        rutaDao.obtenerTodosLosProductos()

    suspend fun actualizarLocal(local: LocalEntity) =
        rutaDao.actualizarLocal(local)

    suspend fun insertarProducto(producto: ProductoEntity) =
        rutaDao.insertarProducto(producto)

    suspend fun eliminarProducto(producto: ProductoEntity) =
        rutaDao.eliminarProducto(producto)

    suspend fun precargarDatosSiVacio() {
        AppDatabase.precargarDatosIniciales(rutaDao)
        if (rutaDao.contarUsuarios() == 0) {
            rutaDao.registrarUsuario(UsuarioEntity("comprador", "1234", "COMPRADOR"))
            rutaDao.registrarUsuario(UsuarioEntity("vendedor", "1234", "VENDEDOR"))
        }
    }

    suspend fun obtenerLocalesDirecto(): List<LocalEntity> =
        rutaDao.obtenerLocalesDirecto()

    suspend fun obtenerProductosDirecto(): List<ProductoEntity> =
        rutaDao.obtenerProductosDirecto()

    suspend fun insertarOActualizarLocal(local: LocalEntity) =
        rutaDao.insertarOActualizarLocal(local)
        
    suspend fun iniciarSesion(usuario: String, password: String) = 
        rutaDao.iniciarSesion(usuario, password)
        
    suspend fun buscarUsuario(usuario: String) = 
        rutaDao.buscarUsuario(usuario)
        
    suspend fun registrarUsuario(usuario: UsuarioEntity) = 
        rutaDao.registrarUsuario(usuario)
}

class RemoteRutaRepository(
    private val mapasApiService: MapasApiService,
    private val firebaseApiService: FirebaseApiService
) {
    suspend fun calcularRutaCaminando(coordenadas: String): OsrmResponse {
        return mapasApiService.obtenerRutaCaminando(coordenadas)
    }

    suspend fun obtenerLocalesNube(): List<LocalEntity> {
        return firebaseApiService.obtenerLocales()?.values?.toList() ?: emptyList()
    }

    suspend fun guardarLocalNube(local: LocalEntity) {
        firebaseApiService.guardarLocal(local.id, local)
    }

    suspend fun obtenerProductosNube(): List<ProductoEntity> {
        return firebaseApiService.obtenerProductos()?.values?.toList() ?: emptyList()
    }

    suspend fun publicarProductoNube(producto: ProductoEntity) {
        firebaseApiService.publicarProducto(producto)
    }

    suspend fun eliminarProductoNube(producto: ProductoEntity) {
        val mapaProductos = firebaseApiService.obtenerProductos() ?: return
        val llaveEncontrada = mapaProductos.entries.firstOrNull { (_, prodNube) ->
            prodNube.nombrePrenda == producto.nombrePrenda && prodNube.idLocal == producto.idLocal
        }?.key

        if (llaveEncontrada != null) {
            firebaseApiService.eliminarProducto(llaveEncontrada)
        }
    }
    
    suspend fun obtenerUsuariosNube(): List<UsuarioEntity> {
        return firebaseApiService.obtenerUsuarios()?.values?.toList() ?: emptyList()
    }

    suspend fun guardarUsuarioNube(usuario: UsuarioEntity) {
        firebaseApiService.guardarUsuario(usuario.usuario, usuario)
    }
}

interface RutaRepository {
    var rolActual: String
    var localSeleccionado: LocalEntity?

    fun obtenerTodosLosLocalesStream(): Flow<List<LocalEntity>>
    fun obtenerLocalesEnMiRutaStream(): Flow<List<LocalEntity>>
    fun obtenerTodosLosProductosStream(): Flow<List<ProductoEntity>>
    suspend fun actualizarLocal(local: LocalEntity)
    suspend fun insertarProducto(producto: ProductoEntity)
    suspend fun eliminarProducto(producto: ProductoEntity)
    suspend fun inicializarDatosSiEsNecesario()
    suspend fun calcularRutaEntrePuntos(
        latOrigen: Double, lonOrigen: Double,
        latDestino: Double, lonDestino: Double
    ): OsrmResponse
    
    suspend fun iniciarSesion(usuario: String, password: String): UsuarioEntity?
    suspend fun registrarUsuario(usuario: String, password: String, rol: String): Boolean
}

class OfflineYRedRutaRepository(
    private val localRepository: LocalRutaRepository,
    private val remoteRepository: RemoteRutaRepository
) : RutaRepository {

    override var rolActual: String = "COMPRADOR"
    override var localSeleccionado: LocalEntity? = null

    override fun obtenerTodosLosLocalesStream(): Flow<List<LocalEntity>> =
        localRepository.obtenerTodosLosLocalesStream()

    override fun obtenerLocalesEnMiRutaStream(): Flow<List<LocalEntity>> =
        localRepository.obtenerLocalesEnMiRutaStream()

    override fun obtenerTodosLosProductosStream(): Flow<List<ProductoEntity>> =
        localRepository.obtenerTodosLosProductosStream()

    override suspend fun inicializarDatosSiEsNecesario() {
        localRepository.precargarDatosSiVacio()

        try {
            val localesNube = remoteRepository.obtenerLocalesNube()
            if (localesNube.isEmpty()) {
                localRepository.obtenerLocalesDirecto().forEach { local ->
                    remoteRepository.guardarLocalNube(local)
                }
                localRepository.obtenerProductosDirecto().forEach { prod ->
                    remoteRepository.publicarProductoNube(prod)
                }
            } else {
                localesNube.forEach { localRepository.insertarOActualizarLocal(it) }
            }
        } catch (_: Exception) {
        }
    }

    override suspend fun actualizarLocal(local: LocalEntity) {
        localRepository.actualizarLocal(local)
        try {
            remoteRepository.guardarLocalNube(local)
        } catch (_: Exception) { }
    }

    override suspend fun insertarProducto(producto: ProductoEntity) {
        localRepository.insertarProducto(producto)
        try {
            remoteRepository.publicarProductoNube(producto)
        } catch (_: Exception) { }
    }

    override suspend fun eliminarProducto(producto: ProductoEntity) {
        localRepository.eliminarProducto(producto)
        try {
            remoteRepository.eliminarProductoNube(producto)
        } catch (_: Exception) { }
    }

    override suspend fun calcularRutaEntrePuntos(
        latOrigen: Double, lonOrigen: Double,
        latDestino: Double, lonDestino: Double
    ): OsrmResponse {
        val coordenadasFormateadas = "$lonOrigen,$latOrigen;$lonDestino,$latDestino"
        return remoteRepository.calcularRutaCaminando(coordenadasFormateadas)
    }
    
    override suspend fun iniciarSesion(usuario: String, password: String): UsuarioEntity? {
        localRepository.precargarDatosSiVacio()
    
        val usuarioLocal = localRepository.iniciarSesion(usuario, password)
        if (usuarioLocal != null) return usuarioLocal
    
        return try {
            val usuariosNube = remoteRepository.obtenerUsuariosNube()
            usuariosNube.forEach { localRepository.registrarUsuario(it) }
            localRepository.iniciarSesion(usuario, password)
        } catch (_: Exception) {
            null
        }
    }
    
    override suspend fun registrarUsuario(usuario: String, password: String, rol: String): Boolean {
        localRepository.precargarDatosSiVacio()
    
        if (localRepository.buscarUsuario(usuario) != null) {
            return false
        }
    
        val nuevoUsuario = UsuarioEntity(usuario = usuario, password = password, rol = rol)
        localRepository.registrarUsuario(nuevoUsuario)
        try {
            remoteRepository.guardarUsuarioNube(nuevoUsuario)
        } catch (_: Exception) { }
        return true
    }
}
