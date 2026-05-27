package edu.saletdiaz.swapi.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "species")
data class Species (
    @PrimaryKey(autoGenerate = true)
    val idSpecies: Int = 0,
    override val name: String,
    val classification: String,
    val average_height: String,
    val skin_colors: String,
    val hair_colors: String,
    val eye_color: String,
    val average_lifespan: String,
    val homeworld: String,
    val language: String,
    val people : List<String> = emptyList(),
    val films: List<String> = emptyList(),
    val created: String = "",
    val edited: String = "",
    override val url: String = ""
): NameEntity