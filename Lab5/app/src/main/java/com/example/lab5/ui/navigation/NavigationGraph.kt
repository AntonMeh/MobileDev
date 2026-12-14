package com.example.lab5.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.example.lab5.model.Actor
import com.example.lab5.model.Director
import com.example.lab5.model.Movie
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen : NavKey {
    @Serializable
    data object Home : Screen

    @Serializable
    data object SubScreen2 : Screen

    @Serializable
    data object SubScreen3 : Screen

    @Serializable
    data class DirectorDetails(val director: Director) : Screen

    @Serializable
    data class ActorDetails(val actor: Actor) : Screen

    @Serializable
    data class MovieDetails(val movie: Movie) : Screen
}
