package com.example.lab3.model

import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val title: String,
    val releaseYear: Int,
    val durationMinutes: Int,
    val rating: Double,
    val director: Director?,
    val actors: List<Actor>,
    override val id: Int
) : MyListable
