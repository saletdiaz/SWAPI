package edu.saletdiaz.swapi

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import edu.saletdiaz.swapi.data.AppDatabase
import edu.saletdiaz.swapi.data.LocalDataSource
import edu.saletdiaz.swapi.data.Repository
import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Character
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class MainViewModel(application: Application): AndroidViewModel(application) {
    private val repository: Repository
    private val localDataSource: LocalDataSource

    private val _currentFilms = MutableStateFlow<List<Film>>(emptyList())
    val currentFilms: StateFlow<List<Film>> = _currentFilms

    private val _currentCharacter = MutableStateFlow<List<Character>>(emptyList())
    val currentCharacter: StateFlow<List<Character>> = _currentCharacter

    private val _currentPlanet = MutableStateFlow<List<Planet>>(emptyList())
    val currentPlanet: StateFlow<List<Planet>> = _currentPlanet

    private val _currentSpecies = MutableStateFlow<List<Species>>(emptyList())
    val currentSpecies: StateFlow<List<Species>> = _currentSpecies

    private val _currentVehicle = MutableStateFlow<List<Vehicle>>(emptyList())
    val currentVehicle: StateFlow<List<Vehicle>> = _currentVehicle

    private val _currentStarship = MutableStateFlow<List<Starships>>(emptyList())
    val currentStarship: StateFlow<List<Starships>> = _currentStarship

    init {
        val database = AppDatabase.getInstance(application)
        val dao = database.swapiDao()
        localDataSource = LocalDataSource(dao)
        repository = Repository(localDataSource)

        /**Cargamos los datos*/
        loadFilms()
        loadCharacters()
        loadPlanets()
        loadSpecies()
        loadVehicles()
        loadStarships()
    }

    private fun loadFilms() {
        viewModelScope.launch {
            repository.currentFilm
                .catch { e -> e.printStackTrace() }
                .collect { films -> _currentFilms.value = films }
        }
    }
    fun getFilmById(id: Int): Film? {
        return _currentFilms.value.find {it.idFilm == id}
    }
    fun saveFilm(film: Film) {
        viewModelScope.launch {
            repository.saveFilm(film)
        }
    }
    fun deletefilm(film: Film) {
        viewModelScope.launch {
            repository.deleteFilm(film)
        }
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            repository.currentCharacter
                .catch { c -> c.printStackTrace() }
                .collect { characters -> _currentCharacter.value = characters }
        }
    }
    fun getCharacterByName(name: String): Character? {
        return _currentCharacter.value.find { it.name == name }
    }
    private fun loadPlanets() {
        viewModelScope.launch {
            repository.currentPlanet
                .catch { p -> p.printStackTrace() }
                .collect { planets -> _currentPlanet.value = planets }
        }
    }
    private fun loadSpecies() {
        viewModelScope.launch {
            repository.currentSpecies
                .catch { s -> s.printStackTrace() }
                .collect { species -> _currentSpecies.value = species }
        }
    }
    fun getSpeciesByName(name: String): Species? {
        return _currentSpecies.value.find { it.name == name }
    }
    private fun loadVehicles() {
        viewModelScope.launch {
            repository.currentVehicles
                .catch { v -> v.printStackTrace() }
                .collect { vehicles -> _currentVehicle.value = vehicles }
        }
    }
    fun getVehicleByName(name: String): Vehicle? {
        return _currentVehicle.value.find { it.name == name }
    }

    fun getFilmByUrl(url: String): Film? {
        return _currentFilms.value.find { it.url == url }
    }
    private fun loadStarships() {
        viewModelScope.launch {
            repository.currentStarships
                .catch { s -> s.printStackTrace() }
                .collect { starships -> _currentStarship.value = starships }
        }
    }
    fun getStarshipByName(name: String): Starships? {
        return _currentStarship.value.find { it.name == name }
    }
    fun getPlanetByUrl(url: String): Planet? {
        return _currentPlanet.value.find { it.url == url }
    }

    fun getSpeciesByUrl(url: String): Species? {
        return _currentSpecies.value.find { it.url == url }
    }

    fun getVehicleByUrl(url: String): Vehicle? {
        return _currentVehicle.value.find { it.url == url }
    }

    fun getStarshipByUrl(url: String): Starships? {
        return _currentStarship.value.find { it.url == url }
    }
    fun getPlanetByName(name: String): Planet? {
        return _currentPlanet.value.find { it.name == name }
    }

    fun getCharacterByUrl(url: String): Character? {
        return _currentCharacter.value.find { it.url == url }
    }

   /* fun saveCharacter(cha: Character) {
        viewModelScope.launch {
            repository.saveCharacter(cha)
        }
    }
    fun savePlanet(pla: Planet) {
        viewModelScope.launch {
            repository.savePlanet(pla)
        }
    }
    fun saveSpecies(sp: Species) {
        viewModelScope.launch {
            repository.saveSpecies(sp)
        }
    }
    fun saveVehicle(ve: Vehicle) {
        viewModelScope.launch {
            repository.saveVehicle(ve)
        }
    }
    fun saveStarship(st: Starships) {
        viewModelScope.launch {
            repository.saveStarship(st)
        }
    }

    private fun deleteFilm(film: Film): Deferred<Int> {
        return viewModelScope.async {
            repository.deleteFilm(film)
        }
    }
    */
}

    /*private val _characterDetails = MutableStateFlow<List<Character>>(emptyList())
    val characterDetails: StateFlow<List<Character>> = _characterDetails
    // SPECIES
    private val _speciesDetails = MutableStateFlow<List<Species>>(emptyList())
    val speciesDetails: StateFlow<List<Species>> = _speciesDetails
    //PLANETS
    private val _planetsDetails = MutableStateFlow<List<Planet>>(emptyList())
    val planetsDetails: StateFlow<List<Planet>> = _planetsDetails
    //VEHICLES
    private val _vehiclesDetails = MutableStateFlow<List<Vehicle>>(emptyList())
    val vehiclesDetails: StateFlow<List<Vehicle>> = _vehiclesDetails
    //STARSHIPS
    private val _starshipsDetails = MutableStateFlow<List<Starships>>(emptyList())
    val starshipsDetails: StateFlow<List<Starships>> = _starshipsDetails

    val films: StateFlow<List<Film>> = _films

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error


    init {
        remoteDataSource = RemoteDataSource()
        repository = Repository(remoteDataSource)
    }

    fun fetchFilms() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val films = repository.getFilms()
                _films.value = films ?: emptyList()
            } catch (e: Exception) {
                _error.value = e.message ?: "Error desconocido"
            } finally {
                _loading.value = false
            }
        }
    }
    fun getFilmById(episode_id: Int): Film? {
        return _films.value.find {it.episode_id == episode_id}
    }
    fun getFilmByUrl(url: String): Film?{
        return _films.value.find {it.url == url}
    }
    fun loadCharacters(urls: List<String>) {
        viewModelScope.launch {
            _characterDetails.value = emptyList()

            val loadedList = mutableListOf<Character>()
            urls.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    val character = repository.getCharacter(it)
                    character?.let { loadedList.add(it) }
                }
            }
            _characterDetails.value = loadedList
        }
    }
    fun loadPlanets(urls: List<String>) {
        viewModelScope.launch {
            _planetsDetails.value = emptyList()

            val loadedList = mutableListOf<Planet>()
            urls.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    val planet = repository.getPlanet(it)
                    planet?.let { loadedList.add(it) }
                }
            }
            _planetsDetails.value = loadedList
        }
    }

    /**Para sacar el nombre de las caracteristicas*/
    fun getCharacterByName(name: String): Character? {
        return _characterDetails.value.find { it.name.equals(name, ignoreCase = true) }
    }
    fun getPlanetByName(name: String): Planet? {
        return _planetsDetails.value.find { it.name.equals(name, ignoreCase = true) }
    }
    fun getSpeciesByName(name: String): Species? {
        return _speciesDetails.value.find { it.name.equals(name, ignoreCase = true) }
    }
    fun getVehicleByName(name: String): Vehicle? {
        return _vehiclesDetails.value.find { it.name.equals(name, ignoreCase = true) }
    }
    fun getStarshipByName(name: String): Starships? {
        return _starshipsDetails.value.find { it.name.equals(name, ignoreCase = true) }
    }

    fun loadPlanetDependencies(planet: Planet) {
        viewModelScope.launch {
            _characterDetails.value = emptyList()

            val residents = mutableListOf<Character>()
            planet.residents.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    try {
                        val character = repository.getCharacter(it)
                        character?.let { c ->
                            residents.add(c)
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar residente"
                    }
                }
            }
            _characterDetails.value = residents
        }
    }
    fun loadCharacterDependecies (character : Character ){

        viewModelScope.launch{

            _speciesDetails.value = emptyList()
            _vehiclesDetails.value = emptyList()
            _starshipsDetails.value = emptyList()

            /**Planetaa*/
            val planetId = character.homeworld.trimEnd('/').split('/').last().toIntOrNull()
            planetId?.let {id ->
                try {
                    val planet = repository.getPlanet(id)
                    planet?.let {
                        _planetsDetails.value = _planetsDetails.value + it
                    }
                } catch (e: Exception) {
                    _error.value = e.message ?: "Error al cargar planeta"
                }
            }
            /**Especies*/
            val especies = mutableListOf<Species>()
            character.species.forEach { url ->
                val speciesId = url.trimEnd('/').split('/').last().toIntOrNull()
                speciesId?.let { id ->
                    try {
                        val species = repository.getSpecies(id)
                        species?.let {
                            especies.add(it)
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar especie"
                    }
                }
            }
            _speciesDetails.value = especies

            /**Vehicles*/
            val vehicles = mutableListOf<Vehicle>()
            character.vehicles.forEach {url ->
                val vehicleId = url.trimEnd('/').split('/').last().toIntOrNull()
                vehicleId?.let { id ->
                    try {
                        val vehicle = repository.getVehicles(id)
                        vehicle?.let {
                            vehicles.add(it)
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar vehículo"
                    }
                }
            }
            _vehiclesDetails.value = vehicles

            /**Starships*/
            val starships = mutableListOf<Starships>()
            character.starships.forEach { url ->
                val starshipsId = url.trimEnd('/').split('/').last().toIntOrNull()
                starshipsId?.let { id ->
                    try {
                        val starship = repository.getStarship(id)
                        starship?.let {
                            starships.add(it)
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar nave espacial"
                    }
                }
            }
            _starshipsDetails.value = starships
        }
    }

    fun loadFilmDependencies(film: Film) {
        viewModelScope.launch {
            _planetsDetails.value = emptyList()
            _speciesDetails.value = emptyList()
            _vehiclesDetails.value = emptyList()
            _starshipsDetails.value = emptyList()

            film.planets.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    try {
                        val planet = repository.getPlanet(it)
                        planet?.let { p ->
                            _planetsDetails.value = _planetsDetails.value + p
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar planeta"
                    }
                }
            }

            film.species.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    try {
                        val species = repository.getSpecies(it)
                        species?.let { s ->
                            _speciesDetails.value = _speciesDetails.value + s
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar especie"
                    }
                }
            }

            film.vehicles.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    try {
                        val vehicle = repository.getVehicles(it)
                        vehicle?.let { v ->
                            _vehiclesDetails.value = _vehiclesDetails.value + v
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar vehículo"
                    }
                }
            }

            film.starships.forEach { url ->
                val id = url.trimEnd('/').split('/').last().toIntOrNull()
                id?.let {
                    try {
                        val starship = repository.getStarship(it)
                        starship?.let { s ->
                            _starshipsDetails.value = _starshipsDetails.value + s
                        }
                    } catch (e: Exception) {
                        _error.value = e.message ?: "Error al cargar nave espacial"
                    }
                }
            }
        }
    }
    fun getPlanetByUrl(url: String ):Planet?{
        return _planetsDetails.value.find {it.url == url}
    }
    /**Para un objeto solo*/
    fun <T: NameEntity> findEntityByName(string: String, list: List<T>): T? {
        return list.find {it.name.equals(string,ignoreCase = true)}
    }

    fun <T: NameEntity> findEntityByUrl(url: String, list: List<T>): T? {
        return list.find {it.url == url}
    }

    /**Para buscar peliculas y que las ordene*/
    private val  _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _sortAscending = MutableStateFlow(true)
    val sortAscending: StateFlow<Boolean> = _sortAscending

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
    fun toggleSort() {
        _sortAscending.value = !_sortAscending.value
        _films.value = if (_sortAscending.value) {
            _films.value.sortedBy { it.episode_id }
        } else {
            _films.value.sortedByDescending { it.episode_id }
        }
    }
    /**Para borrar una peli */
    fun removeFilm(film: Film) {
        _films.value = _films.value.filter { it.episode_id != film.episode_id }
    }

    /**Para favs */
    private val _favorites = MutableStateFlow<Set<Int>>(emptySet())
    val favorites: StateFlow<Set<Int>> = _favorites

    fun toggleFavorite(episodeId: Int) {
        _favorites.value = if (_favorites.value.contains(episodeId)) {
            _favorites.value - episodeId
        } else {
            _favorites.value + episodeId
        }
    }

    fun removeFilm(episodeId: Int) {
        _films.value = _films.value.filter { it.episode_id != episodeId }
    }

}*/