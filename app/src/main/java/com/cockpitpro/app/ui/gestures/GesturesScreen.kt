package com.cockpitpro.app.ui.gestures

import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.cockpitpro.app.data.GestureAction
import com.cockpitpro.app.data.GestureDirection
import com.cockpitpro.app.data.GestureMapping
import com.cockpitpro.app.viewmodel.GestureViewModel

@Composable
fun GesturesScreen(gestureViewModel: GestureViewModel, onBack: () -> Unit) {
    val gestures by gestureViewModel.gestures.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                Spacer(Modifier.width(8.dp))
                Text("Gestures", style = MaterialTheme.typography.headlineMedium)
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Add gesture")
            }
        }
    ) { padding ->
        if (gestures.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text(
                    "No gestures yet. Swipes are captured from the left, right and bottom screen edges.\nEnable the accessibility service from Home first.",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(32.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(gestures, key = { it.id }) { mapping ->
                    GestureRow(mapping = mapping, onDelete = { gestureViewModel.deleteGesture(mapping) })
                }
            }
        }
    }

    if (showAddDialog) {
        AddGestureDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { mapping ->
                gestureViewModel.addGesture(mapping)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun GestureRow(mapping: GestureMapping, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                "${mapping.fingerCount}-finger swipe ${mapping.direction.name.lowercase()}",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                mapping.action.name.lowercase().replace('_', ' ') +
                    (mapping.targetPackage?.let { " → $it" } ?: ""),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Delete, contentDescription = "Delete gesture")
        }
    }
}

@Composable
private fun AddGestureDialog(onDismiss: () -> Unit, onConfirm: (GestureMapping) -> Unit) {
    val context = LocalContext.current
    var fingerCount by remember { mutableIntStateOf(2) }
    var direction by remember { mutableStateOf(GestureDirection.LEFT) }
    var action by remember { mutableStateOf(GestureAction.BACK) }
    var targetPackage by remember { mutableStateOf<String?>(null) }

    val launchableApps = remember {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        pm.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)
            .map { it.activityInfo.packageName to it.loadLabel(pm).toString() }
            .distinctBy { it.first }
            .sortedBy { it.second }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add gesture") },
        text = {
            Column {
                Text("Fingers")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    (2..4).forEach { count ->
                        FilterChip(selected = fingerCount == count, onClick = { fingerCount = count }, label = { Text("$count") })
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Direction")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GestureDirection.entries.forEach { dir ->
                        FilterChip(selected = direction == dir, onClick = { direction = dir }, label = { Text(dir.name) })
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Action")
                Column {
                    GestureAction.entries.forEach { act ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { action = act }) {
                            RadioButton(selected = action == act, onClick = { action = act })
                            Text(act.name.lowercase().replace('_', ' '))
                        }
                    }
                }
                if (action == GestureAction.OPEN_APP) {
                    Spacer(Modifier.height(8.dp))
                    var expanded by remember { mutableStateOf(false) }
                    Box {
                        OutlinedButton(onClick = { expanded = true }) {
                            Text(targetPackage?.let { pkg -> launchableApps.firstOrNull { it.first == pkg }?.second ?: pkg } ?: "Choose app")
                        }
                        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            launchableApps.forEach { (pkg, label) ->
                                DropdownMenuItem(text = { Text(label) }, onClick = { targetPackage = pkg; expanded = false })
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = action != GestureAction.OPEN_APP || targetPackage != null,
                onClick = {
                    onConfirm(
                        GestureMapping(
                            fingerCount = fingerCount,
                            direction = direction,
                            action = action,
                            targetPackage = targetPackage
                        )
                    )
                }
            ) { Text("Add") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
