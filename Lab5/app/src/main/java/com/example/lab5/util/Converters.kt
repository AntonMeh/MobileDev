package com.example.lab5.util

import com.example.lab5.dto.FilmDto
import com.example.lab5.dto.PersonDto
import com.example.lab5.entity.ActorEntity
import com.example.lab5.entity.DirectorEntity
import com.example.lab5.entity.MovieEntity
import com.example.lab5.entity.MovieWithDetails
import com.example.lab5.model.Actor
import com.example.lab5.model.Director
import com.example.lab5.model.Movie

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

fun FilmDto.toEntity(directorId: Int?): MovieEntity {
    val parsedYear = releaseDate.toIntOrNull() ?: 2000
    val parsedDuration = runningTime.toIntOrNull() ?: 100
    val parsedScore = rtScore.toDoubleOrNull() ?: 80.0
    val normalizedRating = ((parsedScore / 10.0) * 10).toInt() / 10.0

    return MovieEntity(
        title = title.ifBlank { "Untitled" },
        releaseYear = parsedYear,
        durationMinutes = parsedDuration,
        rating = normalizedRating.coerceIn(0.0, 10.0),
        directorId = directorId
    )
}

fun PersonDto.toEntity(knownForFilmTitle: String): ActorEntity {
    val info = buildString {
        if (gender.isNotBlank() && gender != "NA") append(gender)
        if (age.isNotBlank() && age != "NA") {
            if (isNotEmpty()) append(", ")
            append("вік: $age")
        }
    }.ifBlank { "Studio Ghibli" }

    return ActorEntity(
        name = name.ifBlank { "Unknown" },
        birthday = info,
        knownFor = knownForFilmTitle
    )
}
