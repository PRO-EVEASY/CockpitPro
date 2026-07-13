package com.cockpitpro.app.ui.drivers

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.cockpitpro.app.data.Driver
import com.cockpitpro.app.viewmodel.DriverViewModel

private val AvatarChoices = listOf("🧑", "👩", "👨", "🧔", "👱", "🧑‍🦱")
private val ColorChoices = listOf(0xFF00E5A8, 0xFF3E8BFF, 0xFFFF7A59, 0xFFB983FF, 0xFFFFC94D)

@Composable
fun DriversScreen(driverViewModel: DriverViewModel, onBack: () -> Unit) {
    val drivers by driverViewModel.drivers.collectAsState()
    val activeDriver by driverViewModel.activeDriver.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                Spacer(Modifier.width(8.dp))
                Text("Drivers", style = MaterialTheme.typography.headlineMedium)
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Add driver")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(drivers, key = { it.id }) { driver ->
                DriverRow(
                    driver = driver,
                    isActive = driver.id == activeDriver?.id,
                    onSelect = { driverViewModel.selectDriver(driver.id) },
                    onDelete = { driverViewModel.deleteDriver(driver) }
                )
            }
        }
    }

    if (showAddDialog) {
        AddDriverDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { name, color, emoji ->
                driverViewModel.addDriver(name, color, emoji)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun DriverRow(driver: Driver, isActive: Boolean, onSelect: () -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (isActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface,
                RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onSelect)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(driver.colorHex.toColorInt()), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(driver.avatarEmoji, style = MaterialTheme.typography.headlineMedium)
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(driver.name, style = MaterialTheme.typography.titleLarge)
            if (isActive) {
                Text("Active", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            }
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Delete, contentDescription = "Delete ${driver.name}")
        }
    }
}

@Composable
private fun AddDriverDialog(onDismiss: () -> Unit, onConfirm: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var selectedColor by remember { mutableStateOf(ColorChoices.first()) }
    var selectedEmoji by remember { mutableStateOf(AvatarChoices.first()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add driver") },
        text = {
            Column {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                Spacer(Modifier.height(16.dp))
                Text("Avatar")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AvatarChoices.forEach { emoji ->
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    if (emoji == selectedEmoji) MaterialTheme.colorScheme.primary.copy(alpha = 0.3f) else Color.Transparent,
                                    CircleShape
                                )
                                .clickable { selectedEmoji = emoji },
                            contentAlignment = Alignment.Center
                        ) { Text(emoji) }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Color")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ColorChoices.forEach { colorLong ->
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(Color(colorLong), CircleShape)
                                .clickable { selectedColor = colorLong }
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank(),
                onClick = {
                    val hex = "#" + Integer.toHexString(Color(selectedColor).toArgb()).takeLast(6)
                    onConfirm(name.trim(), hex, selectedEmoji)
                }
            ) { Text("Add") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

private fun String.toColorInt(): Int = android.graphics.Color.parseColor(this)
