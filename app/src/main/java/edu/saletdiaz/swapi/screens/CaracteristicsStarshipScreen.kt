package edu.saletdiaz.swapi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.saletdiaz.swapi.MainViewModel
import edu.saletdiaz.swapi.components.AppScaffold

@Composable
fun CaracteristicsStarshipScreen(name: String, viewModel: MainViewModel = viewModel(), onBack: () -> Unit) {
    val entity = remember(name) {
        viewModel.getStarshipByName(name)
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
                Text(text = "Starship not found", style = MaterialTheme.typography.bodyMedium)
            } else {
                Text(text = "Name: ${entity.name}", color = Color.White, fontSize = 16.sp)
                Text(text = "Model: ${entity.model}", color = Color.White, fontSize = 16.sp)
                Text(text = "Manufacturer: ${entity.manufacturer}", color = Color.White, fontSize = 16.sp)
                Text(text = "Cost in Credits: ${entity.cost_in_credits}", color = Color.White, fontSize = 16.sp)
                Text(text = "Length: ${entity.length}", color = Color.White, fontSize = 16.sp)
                Text(text = "Max Speed: ${entity.max_atmosphering_speed}", color = Color.White, fontSize = 16.sp)
                Text(text = "Crew: ${entity.crew}", color = Color.White, fontSize = 16.sp)
                Text(text = "Passengers: ${entity.passengers}", color = Color.White, fontSize = 16.sp)
                Text(text = "Cargo Capacity: ${entity.cargo_capacity}", color = Color.White, fontSize = 16.sp)
                Text(text = "Consumables: ${entity.consumables}", color = Color.White, fontSize = 16.sp)
                Text(text = "Hyperdrive Rating: ${entity.hyperdrive_rating}", color = Color.White, fontSize = 16.sp)
                Text(text = "MGLT: ${entity.MGLT}", color = Color.White, fontSize = 16.sp)
                Text(text = "Starship Class: ${entity.starship_class}", color = Color.White, fontSize = 16.sp)

                /**films*/
                Text(
                    text = "Films:",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                if(entity.films.isEmpty()) {
                    Text(text = "- No films available", color = Color.Gray, fontSize = 14.sp)
                } else {
                    entity.films.forEach { filmUrl ->
                        val film = viewModel.getFilmByUrl(filmUrl)
                        Text(text = "- ${film?.title ?: "Unknown Film"}", color = Color.LightGray, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}
