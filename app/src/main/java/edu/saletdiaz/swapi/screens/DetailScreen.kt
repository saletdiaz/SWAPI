package edu.saletdiaz.swapi.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Rocket
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.saletdiaz.swapi.MainViewModel
import edu.saletdiaz.swapi.components.AppScaffold
import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle

@Composable
fun DetailScreen(
    filmId: Int,
    viewModel: MainViewModel = viewModel(),
    onBack: () -> Unit,
    onNavigateToCharacter: (String) -> Unit,
    onNavigateToPlanet: (String) -> Unit,
    onNavigateToSpecies: (String) -> Unit,
    onNavigateToVehicle: (String) -> Unit,
    onNavigateToStarship: (String) -> Unit
) {
    val film = viewModel.getFilmById(filmId)
    val allCharacters by viewModel.currentCharacter.collectAsState()
    val allPlanets by viewModel.currentPlanet.collectAsState()
    val allSpecies by viewModel.currentSpecies.collectAsState()
    val allVehicles by viewModel.currentVehicle.collectAsState()
    val allStarships by viewModel.currentStarship.collectAsState()

    AppScaffold(title = "SWAPI", onBack = onBack) {innerPadding ->
        if (film == null) {
            Text(
                text = "Film not found",
                color = Color.Red,
                modifier = Modifier.padding(innerPadding).padding(16.dp)
            )
        } else {
            DetailContent(
                film = film,
                characters = allCharacters.filter { film.characters.contains(it.url) },
                planets = allPlanets.filter { film.planets.contains(it.url) },
                species = allSpecies.filter { film.species.contains(it.url) },
                vehicles = allVehicles.filter { film.vehicles.contains(it.url) },
                starships = allStarships.filter { film.starships.contains(it.url) },
                innerPadding = innerPadding,
                onNavigateToCharacter = onNavigateToCharacter,
                onNavigateToPlanet = onNavigateToPlanet,
                onNavigateToSpecies = onNavigateToSpecies,
                onNavigateToVehicle = onNavigateToVehicle,
                onNavigateToStarship = onNavigateToStarship
            )
        }
    }
}
@Composable
fun DetailContent(
    film: Film,
    characters: List<Character>,
    planets: List<Planet>,
    species: List<Species>,
    vehicles: List<Vehicle>,
    starships: List<Starships>,
    innerPadding: PaddingValues,
    onNavigateToCharacter: (String) -> Unit,
    onNavigateToPlanet: (String) -> Unit,
    onNavigateToSpecies: (String) -> Unit,
    onNavigateToVehicle: (String) -> Unit,
    onNavigateToStarship: (String) -> Unit
)
{
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Color.Black)
            .padding(8.dp)
        /**Añadir fondo negro*/
    ) {
        Card(
            modifier = Modifier.fillMaxWidth()
                .fillMaxSize()
                .padding(8.dp)
                .verticalScroll(rememberScrollState()),
            border = BorderStroke(2.dp, Color.White),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black
            )
            /**Aqui tendria que añadir el borde blanco */
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    /*Titulo*/
                    Text(
                        text = film.title,
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    /*Episodio*/
                    Text(
                        text = "Episode: ${film.episode_id}",
                        color = Color.White,
                        fontSize = 16.sp,
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                /*Opening Crawl*/
                Text(
                    text = "Opening Crawl:",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                /**Contenido del Opening Crawl*/
                Text(
                    text = film.opening_crawl,
                    color = Color.White,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                /**Director*/
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Director: ",
                        color =Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = film.director,
                        color = Color.White,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                /**Producer*/
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Producer: ",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = film.producer,
                        color = Color.White,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                /**Release_date*/
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Release date: ",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = film.release_date,
                        color = Color.White,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
                /**Characters*/
                Spacer(modifier = Modifier.height(8.dp))
                ListasScrolleables(
                    title = "Characters",
                    items = characters.map { it.name },
                    onItemClick = {
                        onNavigateToCharacter(it)
                    }
                )
                /**Planets*/
                Spacer(modifier = Modifier.height(8.dp))
                ListasScrolleables(
                    title = "Planets",
                    items = planets.map { it.name },
                    icon = Icons.Default.Public,
                    onItemClick = {
                        onNavigateToPlanet(it)
                    }
                )

                /**Starships*/
                Spacer(modifier = Modifier.height(8.dp))
                ListasScrolleables(
                    title = "Starships",
                    items = starships.map { it.name },
                    icon = Icons.Default.Rocket,
                    onItemClick = { onNavigateToStarship(it) }
                )
                /**Vehicles*/
                Spacer(modifier = Modifier.height(8.dp))
                ListasScrolleables(
                    title = "Vehicles",
                    items = vehicles.map { it.name },
                    icon = Icons.Default.DirectionsCar,
                    onItemClick = { onNavigateToVehicle(it) }
                )
                /**Species*/
                Spacer(modifier = Modifier.height(8.dp))
                ListasScrolleables(
                    title = "Species",
                    items = species.map { it.name },
                    icon = Icons.Default.Star,
                    onItemClick = { onNavigateToSpecies(it) }
                )
            }
        }
    }
}

@Composable
fun ListasScrolleables(
    title: String,
    items: List<String>,
    icon: ImageVector? = null,
    onItemClick: (String) -> Unit
){
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Text(
            text = title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(start = 8.dp, bottom = 12.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 8.dp)
        ) {
            items(items) { item ->
                if (icon != null) {
                    ItemIcon(name = item, icon = icon, onClick = { onItemClick(item) })
                } else {
                    CharacterCard(name = item, onClick = { onItemClick(item) })
                }
            }
        }
    }
}

@Composable
fun CharacterCard(name: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        border = BorderStroke(1.dp, Color.White),
        color = Color.Black,
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = name,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

@Composable
fun ItemIcon(name: String, icon: ImageVector, onClick: () -> Unit){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(90.dp)
            .padding(4.dp)
            .clickable { onClick() }
    ) {
        Surface (
            shape = CircleShape,
            color = Color.DarkGray,
            border = BorderStroke(1.dp, Color.White),
            modifier = Modifier.size(60.dp)
        ){
            Icon(
                imageVector = icon,
                contentDescription = name,
                tint = Color.White,
                modifier = Modifier.padding(12.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = name,
            color = Color.White,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}
