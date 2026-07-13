package com.cockpitpro.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cockpitpro.app.data.CockpitRepository
import com.cockpitpro.app.ui.destinations.DestinationsScreen
import com.cockpitpro.app.ui.drivers.DriversScreen
import com.cockpitpro.app.ui.gestures.GesturesScreen
import com.cockpitpro.app.ui.home.HomeScreen
import com.cockpitpro.app.ui.settings.CarSettingsScreen
import com.cockpitpro.app.viewmodel.CarSettingsViewModel
import com.cockpitpro.app.viewmodel.DestinationsViewModel
import com.cockpitpro.app.viewmodel.DriverViewModel
import com.cockpitpro.app.viewmodel.GestureViewModel
import com.cockpitpro.app.viewmodel.SeatMemoryViewModel
import com.cockpitpro.app.viewmodel.ViewModelFactory

@Composable
fun CockpitNavGraph(repository: CockpitRepository) {
    val navController: NavHostController = rememberNavController()
    val factory = ViewModelFactory(repository)
    val driverViewModel: DriverViewModel = viewModel(factory = factory)
    val carSettingsViewModel: CarSettingsViewModel = viewModel(factory = factory)
    val gestureViewModel: GestureViewModel = viewModel(factory = factory)
    val seatMemoryViewModel: SeatMemoryViewModel = viewModel(factory = factory)
    val destinationsViewModel: DestinationsViewModel = viewModel(factory = factory)

    NavHost(navController = navController, startDestination = CockpitDestinations.HOME) {
        composable(CockpitDestinations.HOME) {
            HomeScreen(
                driverViewModel = driverViewModel,
                onNavigate = { navController.navigate(it) }
            )
        }
        composable(CockpitDestinations.DRIVERS) {
            DriversScreen(
                driverViewModel = driverViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(CockpitDestinations.CAR_SETTINGS) {
            CarSettingsScreen(
                driverViewModel = driverViewModel,
                carSettingsViewModel = carSettingsViewModel,
                seatMemoryViewModel = seatMemoryViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(CockpitDestinations.GESTURES) {
            GesturesScreen(
                gestureViewModel = gestureViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(CockpitDestinations.DESTINATIONS) {
            DestinationsScreen(
                driverViewModel = driverViewModel,
                destinationsViewModel = destinationsViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
