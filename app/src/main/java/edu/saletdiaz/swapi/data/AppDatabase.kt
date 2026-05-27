package edu.saletdiaz.swapi.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import edu.saletdiaz.swapi.model.Film
import edu.saletdiaz.swapi.model.Planet
import edu.saletdiaz.swapi.model.Species
import edu.saletdiaz.swapi.model.Starships
import edu.saletdiaz.swapi.model.Vehicle


@Database(
    entities = [Character::class, Film::class, Planet::class, Species::class, Starships::class, Vehicle::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun swapiDao(): dao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "swapi.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}