package edu.saletdiaz.swapi.navigation

/**Se  podria hacer 2 pantallas, para la información una alerta*/
sealed class NavScreens(val ruta: String) {
    object NavMainScreen : NavScreens("main")

    /**Para saber a que peli ira*/
    object NavDetailScreen : NavScreens("detail/{filmId}") {
        fun createRoute(filmId: Int) :String { return "detail/$filmId"}
    }

    /* Ruta para los nombres de los personajes **/
    object NavCharacterScreen: NavScreens("character/{name}") {
        fun createRoute(name: String): String = "character/$name"
    }

    /**Ruta para los planetas*/
    object NavPlanetScreen: NavScreens("planets/{name}") {
        fun createRoute(name: String): String = "planets/$name"
    }

    /**Ruta para las especies*/
    object NavSpeciesScreen: NavScreens("species/{name}") {
        fun createRoute(name: String): String = "species/$name"
    }

    /**Ruta para los vehiculos*/
    object NavVehicleScreen: NavScreens("vehicles/{name}") {
        fun createRoute(name: String): String = "vehicles/$name"
    }

    /**Ruta para las naves espaciales*/
    object NavStarshipScreen: NavScreens("starships/{name}") {
        fun createRoute(name: String): String = "starships/$name"
    }

}