package edu.saletdiaz.swapi.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import edu.saletdiaz.swapi.MainViewModel
import edu.saletdiaz.swapi.screens.CaracteristicsPlanetScreen
import edu.saletdiaz.swapi.screens.CaracteristicsScreen
import edu.saletdiaz.swapi.screens.CaracteristicsSpeciesScreen
import edu.saletdiaz.swapi.screens.CaracteristicsVehicleScreen
import edu.saletdiaz.swapi.screens.CaracteristicsStarshipScreen
import edu.saletdiaz.swapi.screens.DetailScreen
import edu.saletdiaz.swapi.screens.MainScreen

@Composable
fun NavigationHost(navController: NavHostController = rememberNavController()) {
    val sharedViewModel: MainViewModel = viewModel();
    NavHost(
        navController = navController,
        startDestination = NavScreens.NavMainScreen.ruta
    ) {
        /**Lista de peliculas*/
        composable(NavScreens.NavMainScreen.ruta) {
            MainScreen(
                viewModel = sharedViewModel,
                onGoDetail = { episodeId ->
                    val ruta = NavScreens.NavDetailScreen.createRoute(episodeId)
                    navController.navigate(ruta)
                }
            )
        }
        /**Detalle de la película seleccinoada*/
        composable (NavScreens.NavDetailScreen.ruta){ backStackEntry ->
             val filmId = backStackEntry.arguments?.getString("episodeId")?.toIntOrNull() ?: 1
            DetailScreen(filmId = filmId,
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() },
                onNavigateToCharacter = { nombre ->
                    navController.navigate(NavScreens.NavCharacterScreen.createRoute(nombre))
                },
                onNavigateToPlanet = { nombre ->
                    navController.navigate(NavScreens.NavPlanetScreen.createRoute(nombre))
                },
                onNavigateToSpecies = { nombre ->
                    navController.navigate(NavScreens.NavSpeciesScreen.createRoute(nombre))
                },
                onNavigateToVehicle = { nombre ->
                    navController.navigate(NavScreens.NavVehicleScreen.createRoute(nombre))
                },
                onNavigateToStarship = { nombre ->
                    navController.navigate(NavScreens.NavStarshipScreen.createRoute(nombre))
                }
            )
        }
        /**Detalle del personaje*/
        composable(
            route = NavScreens.NavCharacterScreen.ruta,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ){ backStackEntry ->
            val characterName = backStackEntry.arguments?.getString("name") ?: ""
            CaracteristicsScreen(
                name = characterName,
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        /**Detalle del planeta*/
        composable(
            route = NavScreens.NavPlanetScreen.ruta,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ){ backStackEntry ->
            val planetName = backStackEntry.arguments?.getString("name") ?: ""
            CaracteristicsPlanetScreen(
                name = planetName,
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        /**etalle de la especie*/
        composable(
            route = NavScreens.NavSpeciesScreen.ruta,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ){ backStackEntry ->
            val speciesName = backStackEntry.arguments?.getString("name") ?: ""
            CaracteristicsSpeciesScreen(
                name = speciesName,
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        /** Detalle del vehículo*/
        composable(
            route = NavScreens.NavVehicleScreen.ruta,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ){ backStackEntry ->
            val vehicleName = backStackEntry.arguments?.getString("name") ?: ""
            CaracteristicsVehicleScreen(
                name = vehicleName,
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        /** Detalle de la nave espacial*/
        composable(
            route = NavScreens.NavStarshipScreen.ruta,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ){ backStackEntry ->
            val starshipName = backStackEntry.arguments?.getString("name") ?: ""
            CaracteristicsStarshipScreen(
                name = starshipName,
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}