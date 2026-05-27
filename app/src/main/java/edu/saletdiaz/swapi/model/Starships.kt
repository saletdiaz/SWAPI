package edu.saletdiaz.swapi.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "starships")
data class Starships (
    @PrimaryKey(autoGenerate = true)
    val idStarship: Int = 0,
    override val name: String,
    val model: String,
    val manufacturer: String,
    val cost_in_credits: String,
    val length: String,
    val max_atmosphering_speed: String,
    val crew: String,
    val passengers: String,
    val cargo_capacity: String,
    val consumables: String,
    val hyperdrive_rating: String,
    val MGLT: String,
    val starship_class: String,
    val pilots: List<String> = emptyList(),
    val films: List<String> = emptyList(),
    val created: String = "",
    val edited: String = "",
    override val url: String = ""
): NameEntity