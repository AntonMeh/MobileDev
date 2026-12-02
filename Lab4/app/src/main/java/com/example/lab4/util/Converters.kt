package com.example.lab4.util

import com.example.lab4.entity.ActorEntity
import com.example.lab4.entity.DirectorEntity
import com.example.lab4.entity.MovieEntity
import com.example.lab4.entity.MovieWithDetails
import com.example.lab4.model.Actor
import com.example.lab4.model.Director
import com.example.lab4.model.Movie

fun DirectorEntity.toDomain(): Director = Director(
    id = id,
    name = name,
    birthday = birthday,
    country = country
)

fun Director.toEntity(): DirectorEntity = DirectorEntity(
    id = id,
    name = name,
    birthday = birthday,
    country = country
)

fun ActorEntity.toDomain(): Actor = Actor(
    id = id,
    name = name,
    birthday = birthday,
    knownFor = knownFor
)

fun Actor.toEntity(): ActorEntity = ActorEntity(
    id = id,
    name = name,
    birthday = birthday,
    knownFor = knownFor
)

fun MovieWithDetails.toDomain(): Movie = Movie(
    id = movieEntity.id,
    title = movieEntity.title,
    releaseYear = movieEntity.releaseYear,
    durationMinutes = movieEntity.durationMinutes,
    rating = movieEntity.rating,
    director = directorEntity?.toDomain(),
    actors = actorEntities.map { it.toDomain() }
)

fun Movie.toEntity(): MovieEntity = MovieEntity(
    id = id,
    title = title,
    releaseYear = releaseYear,
    durationMinutes = durationMinutes,
    rating = rating,
    directorId = director?.id
)
