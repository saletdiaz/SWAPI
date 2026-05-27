package edu.saletdiaz.swapi.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle

@Dao
interface dao {

    /**FILM*/
    @Query("SELECT * FROM characters ORDER BY name")
    fun getAllCharacters(): Flow<List<Character>>

    @Query("SELECT * FROM films ORDER BY title")
    fun getAllFilms(): Flow<List<Film>>

    @Query("SELECT * FROM films WHERE idFilm = :idFilm")
    suspend fun getFilmById(idFilm: Int): Film?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFilms(films: Film)
    @Delete
    suspend fun deleteFilm(film: Film): Int



    @Query("SELECT * FROM starships ORDER BY name")
    fun getAllStarships(): Flow<List<Starships>>

    @Query("SELECT * FROM species ORDER BY name")
    fun getAllSpecies(): Flow<List<Species>>

    @Query("SELECT * FROM planets ORDER BY name")
    fun getAllPlanets(): Flow<List<Planet>>

    @Query("SELECT * FROM vehicles ORDER BY name")
    fun getAllVehicles(): Flow<List<Vehicle>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: Character)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStarships(starships: Starships)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSpecies(species: Species)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanets(planets: Planet)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicles(vehicles: Vehicle)

}