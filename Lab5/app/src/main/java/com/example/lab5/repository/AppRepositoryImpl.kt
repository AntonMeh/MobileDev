package com.example.lab5.repository

import com.example.lab5.api.AppRetrofitApi
import com.example.lab5.dao.ActorDao
import com.example.lab5.dao.DirectorDao
import com.example.lab5.dao.MovieDao
import com.example.lab5.entity.ActorEntity
import com.example.lab5.entity.DirectorEntity
import com.example.lab5.entity.MovieActorCrossRef
import com.example.lab5.entity.MovieEntity
import com.example.lab5.model.Actor
import com.example.lab5.model.Director
import com.example.lab5.model.HeaderItem
import com.example.lab5.model.HorizontalList
import com.example.lab5.model.Movie
import com.example.lab5.model.MyListable
import com.example.lab5.util.toDomain
import com.example.lab5.util.toEntity

class AppRepositoryImpl(
    private val directorDao: DirectorDao,
    private val actorDao: ActorDao,
    private val movieDao: MovieDao,
    private val appRetrofitApi: AppRetrofitApi
) : AppRepository {

    override suspend fun getAllDataFromDb(): List<MyListable> {
        val directors = directorDao.getAll().map { it.toDomain() }
        val actors = actorDao.getAll().map { it.toDomain() }
        val movies = movieDao.getAllWithDetails().map { it.toDomain() }

        return buildList {
            if (actors.isNotEmpty()) {
                add(
                    HorizontalList(
                        title = "Актори / Персонажі (горизонтальний список)",
                        actorList = actors,
                        id = 1000
                    )
                )
            }

            if (directors.isNotEmpty() || movies.isNotEmpty()) {
                add(HeaderItem(title = "Режисери та їхні фільми", id = 1001))
            }

            for (director in directors) {
                add(director)
                addAll(movies.filter { it.director?.id == director.id })
            }

            val moviesWithoutDirector = movies.filter { it.director == null }
            if (moviesWithoutDirector.isNotEmpty()) {
                add(HeaderItem(title = "Фільми без вказаного режисера", id = 1002))
                addAll(moviesWithoutDirector)
            }
        }
    }

    override suspend fun getAllDirectors(): List<Director> =
        directorDao.getAll().map { it.toDomain() }

    override suspend fun getAllActors(): List<Actor> =
        actorDao.getAll().map { it.toDomain() }

    override suspend fun addDirector(name: String, birthday: String, country: String) {
        directorDao.insert(DirectorEntity(name = name, birthday = birthday, country = country))
    }

    override suspend fun updateDirector(director: Director) {
        directorDao.update(director.toEntity())
    }

    override suspend fun deleteDirector(director: Director) {
        directorDao.delete(director.toEntity())
    }

    override suspend fun addActor(name: String, birthday: String, knownFor: String) {
        actorDao.insert(ActorEntity(name = name, birthday = birthday, knownFor = knownFor))
    }

    override suspend fun updateActor(actor: Actor) {
        actorDao.update(actor.toEntity())
    }

    override suspend fun deleteActor(actor: Actor) {
        actorDao.delete(actor.toEntity())
    }

    override suspend fun addMovie(
        title: String,
        releaseYear: Int,
        durationMinutes: Int,
        rating: Double,
        directorId: Int?,
        actorIds: List<Int>
    ) {
        val insertedMovieId = movieDao.insert(
            MovieEntity(
                title = title,
                releaseYear = releaseYear,
                durationMinutes = durationMinutes,
                rating = rating,
                directorId = directorId
            )
        ).toInt()

        if (actorIds.isNotEmpty()) {
            movieDao.insertMovieActors(
                actorIds.map { actorId -> MovieActorCrossRef(insertedMovieId, actorId) }
            )
        }
    }

    override suspend fun updateMovie(
        movie: Movie,
        directorId: Int?,
        actorIds: List<Int>
    ) {
        movieDao.update(
            MovieEntity(
                id = movie.id,
                title = movie.title,
                releaseYear = movie.releaseYear,
                durationMinutes = movie.durationMinutes,
                rating = movie.rating,
                directorId = directorId
            )
        )
        movieDao.deleteActorsForMovie(movie.id)
        if (actorIds.isNotEmpty()) {
            movieDao.insertMovieActors(
                actorIds.map { actorId -> MovieActorCrossRef(movie.id, actorId) }
            )
        }
    }

    override suspend fun deleteMovie(movie: Movie) {
        movieDao.delete(movie.toEntity())
    }

    override suspend fun clearAllData() {
        movieDao.deleteAllMovieActors()
        movieDao.deleteAll()
        directorDao.deleteAll()
        actorDao.deleteAll()
    }

    override suspend fun restoreDefaultData() {
        clearAllData()

        val directorIds = directorDao.insertAll(
            listOf(
                DirectorEntity("Крістофер Нолан", "30.07.1970", "Велика Британія"),
                DirectorEntity("Дені Вільньов", "03.10.1967", "Канада"),
                DirectorEntity("Квентін Тарантіно", "27.03.1963", "США"),
                DirectorEntity("Пон Джун Хо", "14.09.1969", "Південна Корея"),
                DirectorEntity("Олесь Санін", "30.07.1972", "Україна"),
            )
        ).map { it.toInt() }

        val actorIds = actorDao.insertAll(
            listOf(
                ActorEntity("Меттью МакКонахі", "04.11.1969", "Інтерстеллар"),
                ActorEntity("Енн Гетевей", "12.11.1982", "Інтерстеллар"),
                ActorEntity("Леонардо ДіКапріо", "11.11.1974", "Початок"),
                ActorEntity("Кілліан Мерфі", "25.05.1976", "Оппенгеймер"),
                ActorEntity("Тімоті Шаламе", "27.12.1995", "Дюна"),
                ActorEntity("Зендея", "01.09.1996", "Дюна"),
                ActorEntity("Семюел Л. Джексон", "21.12.1948", "Кримінальне чтиво"),
                ActorEntity("Сон Кан Хо", "17.01.1967", "Паразити"),
                ActorEntity("Сергій Стрельников", "13.11.1979", "Довбуш"),
            )
        ).map { it.toInt() }

        val movieIds = movieDao.insertAll(
            listOf(
                MovieEntity("Інтерстеллар", 2014, 169, 8.7, directorIds[0]),
                MovieEntity("Початок", 2010, 148, 8.8, directorIds[0]),
                MovieEntity("Оппенгеймер", 2023, 180, 8.4, directorIds[0]),
                MovieEntity("Дюна", 2021, 155, 8.0, directorIds[1]),
                MovieEntity("Дюна: Частина друга", 2024, 166, 8.6, directorIds[1]),
                MovieEntity("Кримінальне чтиво", 1994, 154, 8.9, directorIds[2]),
                MovieEntity("Паразити", 2019, 132, 8.5, directorIds[3]),
                MovieEntity("Довбуш", 2023, 124, 7.9, directorIds[4]),
            )
        ).map { it.toInt() }

        movieDao.insertMovieActors(
            listOf(
                MovieActorCrossRef(movieIds[0], actorIds[0]),
                MovieActorCrossRef(movieIds[0], actorIds[1]),
                MovieActorCrossRef(movieIds[1], actorIds[2]),
                MovieActorCrossRef(movieIds[1], actorIds[3]),
                MovieActorCrossRef(movieIds[2], actorIds[3]),
                MovieActorCrossRef(movieIds[3], actorIds[4]),
                MovieActorCrossRef(movieIds[3], actorIds[5]),
                MovieActorCrossRef(movieIds[4], actorIds[4]),
                MovieActorCrossRef(movieIds[4], actorIds[5]),
                MovieActorCrossRef(movieIds[5], actorIds[6]),
                MovieActorCrossRef(movieIds[6], actorIds[7]),
                MovieActorCrossRef(movieIds[7], actorIds[8]),
            )
        )
    }

    override suspend fun syncFromApi(): Boolean {
        val filmsResponse = appRetrofitApi.getFilms()
        val films = if (filmsResponse.isSuccessful) filmsResponse.body().orEmpty() else emptyList()
        if (films.isEmpty()) return false

        val peopleResponse = appRetrofitApi.getPeople()
        val people = if (peopleResponse.isSuccessful) peopleResponse.body().orEmpty() else emptyList()

        clearAllData()

        val uniqueDirectorNames = films
            .map { it.director.trim() }
            .filter { it.isNotEmpty() }
            .distinct()

        val directorIds = directorDao.insertAll(
            uniqueDirectorNames.map { directorName ->
                DirectorEntity(
                    name = directorName,
                    birthday = "Studio Ghibli",
                    country = "Японія"
                )
            }
        ).map { it.toInt() }

        val directorNameToId = uniqueDirectorNames.zip(directorIds).toMap()

        val movieIds = movieDao.insertAll(
            films.map { film -> film.toEntity(directorNameToId[film.director.trim()]) }
        ).map { it.toInt() }

        val filmUrlToMovieId = films.zip(movieIds).associate { (film, localId) -> film.url to localId }
        val filmUrlToTitle = films.associate { it.url to it.title }

        val selectedPeople = people.take(20)
        val actorIds = actorDao.insertAll(
            selectedPeople.map { person ->
                val knownFor = person.films.firstNotNullOfOrNull { filmUrlToTitle[it] } ?: "Studio Ghibli"
                person.toEntity(knownForFilmTitle = knownFor)
            }
        ).map { it.toInt() }

        val crossRefs = buildList {
            selectedPeople.zip(actorIds).forEach { (person, localActorId) ->
                person.films.forEach { filmUrl ->
                    filmUrlToMovieId[filmUrl]?.let { localMovieId ->
                        add(MovieActorCrossRef(localMovieId, localActorId))
                    }
                }
            }
        }
        if (crossRefs.isNotEmpty()) {
            movieDao.insertMovieActors(crossRefs)
        }

        return true
    }
}
