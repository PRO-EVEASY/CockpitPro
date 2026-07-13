package com.cockpitpro.app.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cockpitpro.app.data.CarSettings
import com.cockpitpro.app.data.SeatMemoryPreset
import com.cockpitpro.app.viewmodel.CarSettingsViewModel
import com.cockpitpro.app.viewmodel.DriverViewModel
import com.cockpitpro.app.viewmodel.SeatMemoryViewModel

private val PhevModes = listOf("SMART", "INITIAL", "FORCED")

@Composable
fun CarSettingsScreen(
    driverViewModel: DriverViewModel,
    carSettingsViewModel: CarSettingsViewModel,
    seatMemoryViewModel: SeatMemoryViewModel,
    onBack: () -> Unit
) {
    val activeDriver by driverViewModel.activeDriver.collectAsState()
    val persisted by carSettingsViewModel.settings.collectAsState()
    val presets by seatMemoryViewModel.presets.collectAsState()

    LaunchedEffect(activeDriver?.id) {
        activeDriver?.id?.let {
            carSettingsViewModel.observeFor(it)
            seatMemoryViewModel.observeFor(it)
        }
    }

    // Local draft used when auto-save is off; otherwise mirrors `persisted`.
    var draft by remember { mutableStateOf<CarSettings?>(null) }
    LaunchedEffect(persisted) { draft = persisted }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
            Spacer(Modifier.width(8.dp))
            Text("Car Settings", style = MaterialTheme.typography.headlineMedium)
        }

        val driver = activeDriver
        if (driver == null) {
            Text(
                "Select a driver first to edit their car settings.",
                modifier = Modifier.padding(24.dp),
                style = MaterialTheme.typography.bodyLarge
            )
            return@Column
        }

        val current = draft
        if (current == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            return@Column
        }

        val autoSave = driver.autoSaveSettings
        fun apply(update: CarSettings) {
            draft = update
            if (autoSave) carSettingsViewModel.save(update)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Auto-save settings for this driver", style = MaterialTheme.typography.bodyLarge)
                Switch(
                    checked = autoSave,
                    onCheckedChange = { driverViewModel.updateDriver(driver.copy(autoSaveSettings = it)) }
                )
            }

            SliderSetting(
                label = "AC Temperature: ${current.acTempCelsius}°C",
                value = current.acTempCelsius.toFloat(),
                range = 16f..30f,
                onChange = { apply(current.copy(acTempCelsius = it.toInt())) }
            )
            SliderSetting(
                label = "Fan Speed: ${current.fanSpeed}",
                value = current.fanSpeed.toFloat(),
                range = 0f..5f,
                onChange = { apply(current.copy(fanSpeed = it.toInt())) }
            )
            ToggleSetting(
                label = "Rear AC Locked",
                checked = current.rearAcLocked,
                onChange = { apply(current.copy(rearAcLocked = it)) }
            )
            SliderSetting(
                label = "Seat Heat Level: ${current.seatHeatLevel}",
                value = current.seatHeatLevel.toFloat(),
                range = 0f..3f,
                onChange = { apply(current.copy(seatHeatLevel = it.toInt())) }
            )
            SliderSetting(
                label = "Seat Ventilation Level: ${current.seatVentilationLevel}",
                value = current.seatVentilationLevel.toFloat(),
                range = 0f..3f,
                onChange = { apply(current.copy(seatVentilationLevel = it.toInt())) }
            )
            ToggleSetting(
                label = "Steering Wheel Heat",
                checked = current.steeringWheelHeat,
                onChange = { apply(current.copy(steeringWheelHeat = it)) }
            )
            ToggleSetting(
                label = "Sunroof Open",
                checked = current.sunroofOpen,
                onChange = { apply(current.copy(sunroofOpen = it)) }
            )
            ToggleSetting(
                label = "Lane Departure Warning",
                checked = current.laneDepartureWarning,
                onChange = { apply(current.copy(laneDepartureWarning = it)) }
            )
            PhevModeSetting(
                selected = current.phevMode,
                onSelect = { apply(current.copy(phevMode = it)) }
            )

            SeatMemorySection(
                presets = presets,
                current = current,
                onSave = { slot ->
                    seatMemoryViewModel.save(
                        SeatMemoryPreset(
                            driverId = driver.id,
                            slot = slot,
                            acTempCelsius = current.acTempCelsius,
                            fanSpeed = current.fanSpeed,
                            seatHeatLevel = current.seatHeatLevel,
                            seatVentilationLevel = current.seatVentilationLevel,
                            steeringWheelHeat = current.steeringWheelHeat
                        )
                    )
                },
                onRecall = { preset ->
                    apply(
                        current.copy(
                            acTempCelsius = preset.acTempCelsius,
                            fanSpeed = preset.fanSpeed,
                            seatHeatLevel = preset.seatHeatLevel,
                            seatVentilationLevel = preset.seatVentilationLevel,
                            steeringWheelHeat = preset.steeringWheelHeat
                        )
                    )
                }
            )

            if (!autoSave) {
                Button(
                    onClick = { carSettingsViewModel.save(current) },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Save Settings") }
            }

            Text(
                "These are app-level preferences only — they are not wired to the vehicle's electronics.",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SeatMemorySection(
    presets: List<SeatMemoryPreset>,
    current: CarSettings,
    onSave: (Int) -> Unit,
    onRecall: (SeatMemoryPreset) -> Unit
) {
    Column {
        Text("Seat Memory", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            (1..3).forEach { slot ->
                val preset = presets.firstOrNull { it.slot == slot }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Preset $slot", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        OutlinedButton(onClick = { onSave(slot) }) { Text("Save") }
                        Button(onClick = { preset?.let(onRecall) }, enabled = preset != null) { Text("Recall") }
                    }
                }
            }
        }
    }
}

@Composable
private fun SliderSetting(label: String, value: Float, range: ClosedFloatingPointRange<Float>, onChange: (Float) -> Unit) {
    Column {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Slider(value = value, onValueChange = onChange, valueRange = range, steps = (range.endInclusive - range.start).toInt() - 1)
    }
}

@Composable
private fun ToggleSetting(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun PhevModeSetting(selected: String, onSelect: (String) -> Unit) {
    Column {
        Text("PHEV / EV Mode", style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PhevModes.forEach { mode ->
                FilterChip(
                    selected = mode == selected,
                    onClick = { onSelect(mode) },
                    label = { Text(mode) }
                )
            }
        }
    }
}
