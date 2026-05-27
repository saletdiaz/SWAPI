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
fun CaracteristicsSpeciesScreen(name: String, viewModel: MainViewModel = viewModel(), onBack: () -> Unit) {
    val entity = remember(name) {
        viewModel.getSpeciesByName(name)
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
                Text(text = "Species not found", color = Color.Red, style = MaterialTheme.typography.bodyMedium)
            } else {
                Text(text = "Name: ${entity.name}", color = Color.White, fontSize = 16.sp)
                Text(text = "Classification: ${entity.classification}", color = Color.White, fontSize = 16.sp)
                Text(text = "Average Height: ${entity.average_height}", color = Color.White, fontSize = 16.sp)
                Text(text = "Skin Colors: ${entity.skin_colors}", color = Color.White, fontSize = 16.sp)
                Text(text = "Hair Colors: ${entity.hair_colors}", color = Color.White, fontSize = 16.sp)
                Text(text = "Eye Color: ${entity.eye_color}", color = Color.White, fontSize = 16.sp)
                Text(text = "Average Lifespan: ${entity.average_lifespan}", color = Color.White, fontSize = 16.sp)
                Text(text = "Language: ${entity.language}", color = Color.White, fontSize = 16.sp)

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
