package edu.saletdiaz.swapi.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "films")
data class Film (
    @PrimaryKey(autoGenerate = true)
    val idFilm: Int = 0,
    val title: String,
    val episode_id: Int,
    val opening_crawl: String,
    val director: String,
    val producer: String,
    val release_date: String,
    val characters:  List<String> = emptyList(),
    val planets: List<String> = emptyList(),
    val starships: List<String> = emptyList(),
    val vehicles: List<String> = emptyList(),
    val species: List<String> = emptyList(),
    val created: String,
    val edited: String,
    val url: String
)