package com.santheconnect.app.ui.screens

import android.graphics.drawable.ColorDrawable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.ui.components.ErrorScreen
import com.santheconnect.app.ui.components.LoadingScreen
import com.santheconnect.app.ui.theme.KarnatakaGold
import com.santheconnect.app.ui.theme.SandBeige
import com.santheconnect.app.ui.theme.Terracotta
import com.santheconnect.app.viewmodel.LocationViewModel
import com.santheconnect.app.viewmodel.UiState
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(viewModel: LocationViewModel) {
    val locationsState by viewModel.locationsState.collectAsState()
    val context = LocalContext.current
    val locationPermission = rememberPermissionState(
        android.Manifest.permission.ACCESS_FINE_LOCATION
    )

    LaunchedEffect(Unit) {
        Configuration.getInstance().userAgentValue = context.packageName
        if (!locationPermission.status.isGranted) {
            locationPermission.launchPermissionRequest()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Explore Map") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaGold.copy(alpha = 0.15f)
                )
            )
        },
        containerColor = SandBeige
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = locationsState) {
                is UiState.Loading -> LoadingScreen("Loading map...")
                is UiState.Error -> ErrorScreen(
                    message = state.message,
                    onRetry = { viewModel.loadLocations() }
                )
                is UiState.Success -> {
                    OsmMapView(locations = state.data)
                }
            }
        }
    }
}

@Composable
fun OsmMapView(locations: List<Location>) {

    AndroidView(

        modifier = Modifier.fillMaxSize(),

        factory = { ctx ->

            MapView(ctx).apply {

                setTileSource(TileSourceFactory.MAPNIK)

                setMultiTouchControls(true)

                isTilesScaledToDpi = true

                minZoomLevel = 5.0
                maxZoomLevel = 19.0

                // Karnataka default center
                val karnataka = GeoPoint(15.3173, 75.7139)

                controller.setZoom(7.5)

                controller.setCenter(karnataka)
            }
        },

        update = { mapView ->

            mapView.overlays.clear()

            locations.forEach { location ->

                if (
                    location.latitude != 0.0 &&
                    location.longitude != 0.0
                ) {

                    val marker = Marker(mapView).apply {

                        position = GeoPoint(
                            location.latitude,
                            location.longitude
                        )

                        title = location.name

                        snippet =
                            "${location.category} • ${location.village}"

                        setAnchor(
                            Marker.ANCHOR_CENTER,
                            Marker.ANCHOR_BOTTOM
                        )

                        // Default OSMDroid marker
                        icon = null
                    }

                    mapView.overlays.add(marker)
                }
            }

            mapView.invalidate()
        }
    )
}