package edu.saletdiaz.swapi.data

import android.util.Log
import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle
import kotlinx.coroutines.flow.Flow

/**Organiza/Busca los datos
class Repository (private val remoteDataSource: RemoteDataSource){

    suspend fun getFilms(): List<Film>? {
        return try {
            val response = remoteDataSource.getFilms()
            if (response.isSuccessful) {
                val films = response.body() ?: emptyList()
                films
            } else {
                Log.e("Repository", "Error en la respuesta: ${response.code()} - ${response.message()}")
                emptyList()
            }
        } catch (e: Exception) {
            Log.e("Repository", "Error al obtener las películas: ${e.message}")
            throw e
        }
    }

    suspend fun getCharacter(id : Int): Character? {
        return try {
            val response = remoteDataSource.getCharacter(id)
            if (response.isSuccessful) {
                response.body()
            } else {
                Log.e("Repository", "Error en la respuesta: ${response.code()} - ${response.message()}")
                null
            }
        } catch (e: Exception) {
            Log.e("Repository", "Error al obtener el personaje: ${e.message}")
            throw e
        }
    }

    suspend fun getPlanet(id: Int): Planet? {
        return try {
            val response = remoteDataSource.getPlanet(id)
            if (response.isSuccessful) {
                response.body()
            } else {
                Log.e("Repository", "Error en la respuesta: ${response.code()} - ${response.message()}")
                null
            }
        } catch (e: Exception) {
            Log.e("Repository", "Error al obtener el planeta: ${e.message}")
            throw e
        }
    }

    suspend fun getSpecies(id: Int): Species? {
        return try {
            val response = remoteDataSource.getSpecies(id)
            if(response.isSuccessful){
                response.body()
            } else {
                Log.e("Repository", "Error en la respuesta: ${response.code()} - ${response.message()}")
                null
            }
        } catch (e: Exception) {
            Log.e("Repository", "Error al obtener la especie: ${e.message}")
            throw e
        }
    }

    suspend fun getVehicles(id: Int): Vehicle? {
        return try {
            val response = remoteDataSource.getVehicle(id)
            if(response.isSuccessful){
                response.body()
            } else {
                Log.e("Repository", "Error en la respuesta: ${response.code()} - ${response.message()}")
                null
            }
        } catch (e: Exception) {
            Log.e("Repository", "Error al obtener el vehículo: ${e.message}")
            throw e
        }
    }

    suspend fun getStarship(id: Int): Starships? {
        return try {
            val response = remoteDataSource.getStarship(id)
            if(response.isSuccessful){
                response.body()
            } else {
                Log.e("Repository", "Error en la respuesta: ${response.code()} - ${response.message()}")
                null
            }
        } catch (e: Exception) {
            Log.e("Repository", "Error al obtener la nave espacial: ${e.message}")
            throw e
        }
    }
}*/

class Repository(private val localDataSource: LocalDataSource) {

    val currentCharacter: Flow<List<Character>> = localDataSource.currentCharacters
    val currentPlanet: Flow<List<Planet>> = localDataSource.currentPlanets
    val currentSpecies: Flow<List<Species>> = localDataSource.currentSpecies
    val currentVehicles: Flow<List<Vehicle>> = localDataSource.currentVehicles
    val currentStarships: Flow<List<Starships>> = localDataSource.currentStarships
    val currentFilm: Flow<List<Film>> = localDataSource.currentFilms

    suspend fun saveFilm(film: Film) { return localDataSource.saveFilms(film) }
    suspend fun getFilmId(id: Int): Film? = localDataSource.getFilmById(id)
    suspend fun deleteFilm(film: Film): Int { return localDataSource.deleteFilmm(film) }



    /*suspend fun saveCharacter(character: Character) {
        return localDataSource.saveCharacters(character)
    }
    suspend fun savePlanet(planet: Planet) {
        return localDataSource.savePlanets(planet)
    }
    suspend fun saveSpecies(species: Species) {
        return localDataSource.saveSpecies(species)
    }
    suspend fun saveVehicle(vehicle: Vehicle) {
        return localDataSource.saveVehicles(vehicle)
    }
    suspend fun saveStarship(starship: Starships) {
        return localDataSource.saveStarships(starship)
    }
    */
}