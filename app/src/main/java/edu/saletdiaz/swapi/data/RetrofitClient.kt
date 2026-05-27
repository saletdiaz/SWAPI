package edu.saletdiaz.swapi.data

import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path


/**Busca todos los datos de la url
object RetrofitClient {
    private const val BASE_URL = "https://swapi.info/api/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

interface ApiService {
    @GET("films")
    suspend fun getFilms(): Response<List<Film>>

    @GET("people/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Response<Character>

    @GET("planets/{id}")
    suspend fun getPlanetById(@Path("id") id: Int): Response<Planet>

    @GET("species/{id}")
    suspend fun getSpeciesById(@Path("id") id: Int): Response<Species>

    @GET("vehicles/{id}")
    suspend fun getVehicleById(@Path("id") id: Int): Response<Vehicle>

    @GET("starships/{id}")
    suspend fun getStarshipById(@Path("id") id: Int): Response<Starships>
}*/