package edu.saletdiaz.swapi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.saletdiaz.swapi.MainViewModel
import edu.saletdiaz.swapi.components.AppScaffold
import edu.saletdiaz.swapi.model.Character

@Composable
fun CaracteristicsScreen(name: String, viewModel: MainViewModel = viewModel(), onBack: () -> Unit) {
    val entity = remember(name){
        viewModel.getCharacterByName(name)
    }

    AppScaffold(title = name, onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.Black)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())) {
            if (entity == null) {
                Text(text = "Character not found", style = MaterialTheme.typography.bodyMedium)
            } else {
                when (entity) {
                    is Character -> {
                        Text(text = "Name: ${entity.name}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Height: ${entity.height}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Mass: ${entity.mass}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Hair Color: ${entity.hair_color}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Skin Color: ${entity.skin_color}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Eye Color: ${entity.eye_color}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Birth Year: ${entity.birth_year}", color = Color.White, fontSize = 16.sp)
                        Text(text = "Gender: ${entity.gender}", color = Color.White, fontSize = 16.sp)

                        val planeta = viewModel.getPlanetByUrl(entity.homeworld)
                        Text(text = "HomeWorld: ${planeta?.name ?: "Unknown Planet"}", color = Color.White, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(8.dp))

                        /**Películas*/
                        Text(text = "Films:", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        entity.films.forEach { filmUrl ->
                            val film = viewModel.getFilmByUrl(filmUrl)
                            Text(text = "- ${film?.title ?: "Unknown Film"}", color = Color.LightGray, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        /**Especies*/
                        Text(
                            text = "Species:",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        if (entity.species.isEmpty()) {
                            Text(text = "- No species available", color = Color.Gray, fontSize = 14.sp)
                        } else {
                            entity.species.forEach { speciesUrl ->
                                val species = viewModel.getSpeciesByUrl(speciesUrl)
                                Text(text = "- ${species?.name ?: "Unknown Species"}", color = Color.LightGray, fontSize = 14.sp)
                            }
                        }
                        /**Vehiculos*/
                        Text(
                            text = "Vehicles:",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        if (entity.vehicles.isEmpty()) {
                            Text(text = "- No vehicles available", color = Color.Gray, fontSize = 14.sp)
                        } else {
                            entity.vehicles.forEach { vehicleUrl ->
                                val vehicle = viewModel.getVehicleByUrl(vehicleUrl)
                                Text(text = "- ${vehicle?.name ?: "Unknown Vehicle"}", color = Color.LightGray, fontSize = 14.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        /**Naves espaciales*/
                        Text(
                            text = "Starships:",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        if (entity.starships.isEmpty()) {
                            Text(text = "- No starships available", color = Color.Gray, fontSize = 14.sp)
                        } else {
                            entity.starships.forEach { starshipUrl ->
                                val starship = viewModel.getStarshipByUrl(starshipUrl)
                                Text(text = "- ${starship?.name ?: "Unknown Starship"}", color = Color.LightGray, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}