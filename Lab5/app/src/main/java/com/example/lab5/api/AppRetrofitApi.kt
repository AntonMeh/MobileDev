package com.example.lab5.api

import com.example.lab5.dto.FilmDto
import com.example.lab5.dto.PersonDto
import retrofit2.Response
import retrofit2.http.GET

interface AppRetrofitApi {
    @GET("films")
    suspend fun getFilms(): Response<List<FilmDto>>

    @GET("people")
    suspend fun getPeople(): Response<List<PersonDto>>
}
