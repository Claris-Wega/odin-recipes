package com.example.laikipiatravel.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.laikipiatravel.data.SeedData
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen(contentPadding: PaddingValues) {
    val center = LatLng(0.01, 37.0) // Nanyuki vicinity
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(center, 8.5f)
    }

    GoogleMap(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        cameraPositionState = cameraPositionState,
        uiSettings = MapUiSettings(myLocationButtonEnabled = false, zoomControlsEnabled = true)
    ) {
        SeedData.attractions.forEach { place ->
            val ll = place.location ?: return@forEach
            Marker(
                state = MarkerState(position = ll),
                title = place.name,
                snippet = place.description
            )
        }
        SeedData.hotels.forEach { hotel ->
            val ll = hotel.location ?: return@forEach
            Marker(
                state = MarkerState(position = ll),
                title = hotel.name,
                snippet = hotel.description
            )
        }
    }
}
