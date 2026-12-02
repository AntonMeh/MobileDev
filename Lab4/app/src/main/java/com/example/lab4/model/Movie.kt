package com.example.lab4.model

import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val title: String,
    val releaseYear: Int,
    val durationMinutes: Int,
    val rating: Double,
    val director: Director?,
    val actors: List<Actor>,
    override val id: Int = 0
) : MyListable
