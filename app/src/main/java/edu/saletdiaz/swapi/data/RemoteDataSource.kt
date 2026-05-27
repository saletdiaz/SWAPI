package edu.saletdiaz.swapi.data

import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle
import retrofit2.Response

/**Recibe todos los datos
class RemoteDataSource {
    private val apiService = RetrofitClient.apiService
    suspend fun getFilms() = apiService.getFilms()
    suspend fun getCharacter(id: Int): Response<Character> = apiService.getCharacterById(id)
    suspend fun getPlanet(id: Int): Response<Planet> = apiService.getPlanetById(id)
    suspend fun getSpecies(id: Int): Response<Species> = apiService.getSpeciesById(id)
    suspend fun getVehicle(id: Int): Response<Vehicle> = apiService.getVehicleById(id)
    suspend fun getStarship(id: Int): Response<Starships> = apiService.getStarshipById(id)
}*/