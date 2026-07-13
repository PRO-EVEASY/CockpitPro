package com.cockpitpro.app.ui.home

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Gesture
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cockpitpro.app.ui.navigation.CockpitDestinations
import com.cockpitpro.app.viewmodel.DriverViewModel

@Composable
fun HomeScreen(driverViewModel: DriverViewModel, onNavigate: (String) -> Unit) {
    val activeDriver by driverViewModel.activeDriver.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
    ) {
        Text("Cockpit Pro", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(4.dp))
        Text(
            text = activeDriver?.let { "Driver: ${it.avatarEmoji} ${it.name}" } ?: "No driver selected",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )

        Spacer(Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(20.dp), modifier = Modifier.weight(1f)) {
            HomeCard(
                title = "Drivers",
                icon = Icons.Filled.People,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(CockpitDestinations.DRIVERS) }
            )
            HomeCard(
                title = "Car Settings",
                icon = Icons.Filled.AcUnit,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(CockpitDestinations.CAR_SETTINGS) }
            )
            HomeCard(
                title = "Gestures",
                icon = Icons.Filled.Gesture,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(CockpitDestinations.GESTURES) }
            )
            HomeCard(
                title = "Destinations",
                icon = Icons.Filled.Place,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(CockpitDestinations.DESTINATIONS) }
            )
        }

        Spacer(Modifier.height(20.dp))

        OutlinedButton(
            onClick = { context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) },
        ) {
            Icon(Icons.Filled.Accessibility, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Enable gesture service in Accessibility Settings")
        }
    }
}

@Composable
private fun HomeCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
        Spacer(Modifier.height(12.dp))
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
    }
}
