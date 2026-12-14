package com.example.lab5.repository

import com.example.lab5.model.Actor
import com.example.lab5.model.Director
import com.example.lab5.model.Movie
import com.example.lab5.model.MyListable

interface AppRepository {
    suspend fun getAllDataFromDb(): List<MyListable>
    suspend fun getAllDirectors(): List<Director>
    suspend fun getAllActors(): List<Actor>

    suspend fun addDirector(name: String, birthday: String, country: String)
    suspend fun updateDirector(director: Director)
    suspend fun deleteDirector(director: Director)

    suspend fun addActor(name: String, birthday: String, knownFor: String)
    suspend fun updateActor(actor: Actor)
    suspend fun deleteActor(actor: Actor)

    suspend fun addMovie(
        title: String,
        releaseYear: Int,
        durationMinutes: Int,
        rating: Double,
        directorId: Int?,
        actorIds: List<Int>
    )

    suspend fun updateMovie(
        movie: Movie,
        directorId: Int?,
        actorIds: List<Int>
    )

    suspend fun deleteMovie(movie: Movie)

    suspend fun clearAllData()
    suspend fun restoreDefaultData()
    suspend fun syncFromApi(): Boolean
}
