package com.example.proyecto.components

import android.view.MotionEvent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.proyecto.model.LocalEntity
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker

@Composable
fun MapaInteractivoOsm(
    locales: List<LocalEntity>,
    modifier: Modifier = Modifier,
    alTocarMapa: ((Double, Double) -> Unit)? = null // Si le pasamos esta acción, permite mover el pin
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            Configuration.getInstance().userAgentValue = "RutaTextilApp/1.0"

            MapView(context).apply {
                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                controller.setZoom(17.0)

                // Evita que la pantalla se deslice hacia abajo cuando mueves el mapa con el dedo
                setOnTouchListener { vista, evento ->
                    if (evento.action == MotionEvent.ACTION_DOWN || evento.action == MotionEvent.ACTION_MOVE) {
                        vista.parent.requestDisallowInterceptTouchEvent(true)
                    }
                    false
                }
            }
        },
        update = { mapView ->
            mapView.overlays.clear()

            // 1. Si estamos en "Mi Local", escucha dónde toca el vendedor para mover el pin
            if (alTocarMapa != null) {
                val detectorDeToque = object : MapEventsReceiver {
                    override fun singleTapConfirmedHelper(puntoTocado: GeoPoint?): Boolean {
                        if (puntoTocado != null) {
                            alTocarMapa(puntoTocado.latitude, puntoTocado.longitude)
                        }
                        return true
                    }
                    override fun longPressHelper(p: GeoPoint?): Boolean = false
                }
                mapView.overlays.add(MapEventsOverlay(detectorDeToque))
            }

            // 2. Dibuja los pines en las coordenadas actuales
            if (locales.isNotEmpty()) {
                val primerLocal = locales.first()
                mapView.controller.setCenter(GeoPoint(primerLocal.latitud, primerLocal.longitud))

                locales.forEach { local ->
                    val marcador = Marker(mapView)
                    marcador.position = GeoPoint(local.latitud, local.longitud)
                    marcador.title = "${local.nombre} (${local.pasilloCalle})"
                    marcador.snippet = local.descripcion
                    marcador.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    mapView.overlays.add(marcador)
                }
            }
            mapView.invalidate()
        }
    )
}