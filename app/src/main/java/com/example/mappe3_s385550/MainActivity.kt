package com.example.mappe3_s385550

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mappe3_s385550.ui.theme.Mappe3_s385550Theme
import com.example.mappe3_s385550.ui.viewmodels.MapViewModel
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.LatLng
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.CameraPosition

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Mappe3_s385550Theme {
                val mapViewModel: MapViewModel = viewModel()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MapView(mapViewModel = mapViewModel, innerPadding = innerPadding)
                }
            }
        }
    }
}

@Composable
fun MapView(mapViewModel: MapViewModel, innerPadding: PaddingValues) {
    var markers by remember { mutableStateOf(emptyList<LatLng>()) }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            LatLng(59.912766, 10.746189), // Oslo sentrum
            5f
        )
    }

    GoogleMap(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        cameraPositionState = cameraPositionState,
        onMapClick = { markers = markers + it }
    ) {
        markers.forEach { marker ->
            Marker(
                state = MarkerState(position = marker),
                title = "Min markør",
                snippet = "Min tekst"
            )
        }
    }
}
