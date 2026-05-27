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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.saletdiaz.swapi.MainViewModel
import edu.saletdiaz.swapi.components.AppScaffold
import edu.saletdiaz.swapi.R

@Composable
fun CaracteristicsPlanetScreen(name: String, viewModel: MainViewModel = viewModel(), onBack: () -> Unit) {
    val entity = remember(name) {
        viewModel.getPlanetByName(name)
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
                Text(stringResource(R.string.planet_not_found), style = MaterialTheme.typography.bodyMedium)
            } else {
                Text(text = "Name: ${entity.name}", color = Color.White, fontSize = 16.sp)
                Text(text = "Rotation period: ${entity.rotationPeriod}", color = Color.White, fontSize = 16.sp)
                Text(text = "Orbital period: ${entity.orbitalPeriod}", color = Color.White, fontSize = 16.sp)
                Text(text = "Diameter: ${entity.diameter}", color = Color.White, fontSize = 16.sp)
                Text(text = "Climate: ${entity.climate}", color = Color.White, fontSize = 16.sp)
                Text(text = "Gravity: ${entity.gravity}", color = Color.White, fontSize = 16.sp)
                Text(text = "Terrain: ${entity.terrain}", color = Color.White, fontSize = 16.sp)
                Text(text = "Surface water: ${entity.surfaceWater}", color = Color.White, fontSize = 16.sp)
                Text(text = "Population: ${entity.population}", color = Color.White, fontSize = 16.sp)

                /**characters*/
                Text(
                    text = "Residentes:",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                if (entity.residents.isEmpty()) {
                    Text(
                        text = "- No residents available",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                } else {
                    entity.residents.forEach { residentUrl ->
                        val resident = viewModel.getCharacterByUrl(residentUrl)
                        Text(
                            text = "- ${resident?.name ?: "Unknown Character"}",
                            color = Color.LightGray,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))

                /**films*/
                Text(text = "Films:", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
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