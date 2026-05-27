package edu.saletdiaz.swapi.data

import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle
import kotlinx.coroutines.flow.Flow

class LocalDataSource (private val dao: dao){
    val currentFilms: Flow<List<Film>> = dao.getAllFilms()
    val currentCharacters: Flow<List<Character>> = dao.getAllCharacters()
    val currentStarships: Flow<List<Starships>> = dao.getAllStarships()
    val currentSpecies: Flow<List<Species>> = dao.getAllSpecies()
    val currentPlanets: Flow<List<Planet>> = dao.getAllPlanets()
    val currentVehicles: Flow<List<Vehicle>> = dao.getAllVehicles()

    /**film*/
    suspend fun saveFilms(film: Film) { dao.insertFilms(film) }
    suspend fun getFilmById(idFilm: Int): Film? { return dao.getFilmById(idFilm) }

    suspend fun deleteFilmm(idFilm: Film): Int { return dao.deleteFilm(idFilm) }

    /*
    suspend fun saveCharacters(character: Character) {
        dao.insertCharacters(character)
    }

    suspend fun saveStarships(starship: Starships) {
        dao.insertStarships(starship)
    }

    suspend fun saveSpecies(specie: Species) {
        dao.insertSpecies(specie)
    }

    suspend fun savePlanets(planet: Planet) {
        dao.insertPlanets(planet)
    }

    suspend fun saveVehicles(vehicle: Vehicle) {
        dao.insertVehicles(vehicle)
    }
*/

}