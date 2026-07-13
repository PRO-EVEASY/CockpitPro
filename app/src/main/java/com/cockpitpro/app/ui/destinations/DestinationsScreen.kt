package com.cockpitpro.app.ui.destinations

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.cockpitpro.app.data.SavedDestination
import com.cockpitpro.app.viewmodel.DestinationsViewModel
import com.cockpitpro.app.viewmodel.DriverViewModel

@Composable
fun DestinationsScreen(
    driverViewModel: DriverViewModel,
    destinationsViewModel: DestinationsViewModel,
    onBack: () -> Unit
) {
    val activeDriver by driverViewModel.activeDriver.collectAsState()
    val destinations by destinationsViewModel.destinations.collectAsState()
    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }

    LaunchedEffect(activeDriver?.id) {
        activeDriver?.id?.let { destinationsViewModel.observeFor(it) }
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                Spacer(Modifier.width(8.dp))
                Text("Saved Destinations", style = MaterialTheme.typography.headlineMedium)
            }
        },
        floatingActionButton = {
            if (activeDriver != null) {
                FloatingActionButton(onClick = { showAddDialog = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Add destination")
                }
            }
        }
    ) { padding ->
        val driver = activeDriver
        if (driver == null) {
            Text(
                "Select a driver first to manage their saved destinations.",
                modifier = Modifier.padding(padding).padding(24.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        } else if (destinations.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text(
                    "No saved destinations yet, e.g. Home or Work.",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(32.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(destinations, key = { it.id }) { destination ->
                    DestinationRow(
                        destination = destination,
                        onOpen = {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("geo:0,0?q=" + Uri.encode(destination.address))
                            )
                            context.startActivity(intent)
                        },
                        onDelete = { destinationsViewModel.delete(destination) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        activeDriver?.let { driver ->
            AddDestinationDialog(
                onDismiss = { showAddDialog = false },
                onConfirm = { label, address ->
                    destinationsViewModel.add(driver.id, label, address)
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
private fun DestinationRow(destination: SavedDestination, onOpen: () -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(destination.label, style = MaterialTheme.typography.titleLarge)
            Text(
                destination.address,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
        IconButton(onClick = onOpen) {
            Icon(Icons.Filled.Navigation, contentDescription = "Navigate to ${destination.label}")
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Delete, contentDescription = "Delete ${destination.label}")
        }
    }
}

@Composable
private fun AddDestinationDialog(onDismiss: () -> Unit, onConfirm: (String, String) -> Unit) {
    var label by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add destination") },
        text = {
            Column {
                OutlinedTextField(value = label, onValueChange = { label = it }, label = { Text("Label (e.g. Home, Work)") })
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address") })
            }
        },
        confirmButton = {
            TextButton(
                enabled = label.isNotBlank() && address.isNotBlank(),
                onClick = { onConfirm(label.trim(), address.trim()) }
            ) { Text("Add") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
