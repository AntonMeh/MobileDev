package com.example.lab3.repository

import com.example.lab3.model.Actor
import com.example.lab3.model.Director
import com.example.lab3.model.Movie
import com.example.lab3.model.MyListable

interface AppRepository {
    fun getAllLocalData(): List<MyListable>
    fun getLocalDirectors(): List<Director>
    fun getLocalActors(): List<Actor>
    fun getLocalMovies(): List<Movie>
}
