package com.example.lab4.repository

import com.example.lab4.dao.AppDao
import com.example.lab4.entity.ActorEntity
import com.example.lab4.entity.DirectorEntity
import com.example.lab4.entity.MovieActorCrossRef
import com.example.lab4.entity.MovieEntity
import com.example.lab4.model.Actor
import com.example.lab4.model.Director
import com.example.lab4.model.HeaderItem
import com.example.lab4.model.HorizontalList
import com.example.lab4.model.Movie
import com.example.lab4.model.MyListable
import com.example.lab4.util.toDomain
import com.example.lab4.util.toEntity

class AppRepositoryImpl(
    private val appDao: AppDao
) : AppRepository {

    private var isInitialCheckDone = false

    private suspend fun populateInitialDataIfEmpty() {
        if (isInitialCheckDone) return
        isInitialCheckDone = true

        if (appDao.getDirectors().isEmpty() &&
            appDao.getActors().isEmpty() &&
            appDao.getMoviesWithDetails().isEmpty()
        ) {
            insertDefaultRecords()
        }
    }

    private suspend fun insertDefaultRecords() {
        val directorIds = appDao.insertAllDirectors(
            listOf(
                DirectorEntity("Крістофер Нолан", "30.07.1970", "Велика Британія"),
                DirectorEntity("Дені Вільньов", "03.10.1967", "Канада"),
                DirectorEntity("Квентін Тарантіно", "27.03.1963", "США"),
                DirectorEntity("Пон Джун Хо", "14.09.1969", "Південна Корея"),
                DirectorEntity("Олесь Санін", "30.07.1972", "Україна"),
            )
        ).map { it.toInt() }

        val actorIds = appDao.insertAllActors(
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

        if (directorIds.size >= 5 && actorIds.size >= 9) {
            val movieIds = appDao.insertAllMovies(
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

            if (movieIds.size >= 8) {
                appDao.insertMovieActors(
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
        }
    }

    override suspend fun getAllDataFromDb(): List<MyListable> {
        populateInitialDataIfEmpty()

        val directors = appDao.getDirectors().map { it.toDomain() }
        val actors = appDao.getActors().map { it.toDomain() }
        val movies = appDao.getMoviesWithDetails().map { it.toDomain() }

        val result = mutableListOf<MyListable>()

        if (actors.isNotEmpty()) {
            result.add(
                HorizontalList(
                    title = "Актори (горизонтальний список)",
                    actorList = actors,
                    id = 1000
                )
            )
        }

        if (directors.isNotEmpty() || movies.isNotEmpty()) {
            result.add(
                HeaderItem(
                    title = "Режисери та їхні фільми",
                    id = 1001
                )
            )
        }

        for (director in directors) {
            result.add(director)
            val directorMovies = movies.filter { it.director?.id == director.id }
            result.addAll(directorMovies)
        }

        val moviesWithoutDirector = movies.filter { it.director == null }
        if (moviesWithoutDirector.isNotEmpty()) {
            result.add(HeaderItem(title = "Фільми без вказаного режисера", id = 1002))
            result.addAll(moviesWithoutDirector)
        }

        return result
    }

    override suspend fun getAllDirectors(): List<Director> =
        appDao.getDirectors().map { it.toDomain() }

    override suspend fun getAllActors(): List<Actor> =
        appDao.getActors().map { it.toDomain() }

    override suspend fun addDirector(name: String, birthday: String, country: String) {
        appDao.insertDirector(
            DirectorEntity(name = name, birthday = birthday, country = country)
        )
    }

    override suspend fun updateDirector(director: Director) {
        appDao.updateDirector(director.toEntity())
    }

    override suspend fun deleteDirector(director: Director) {
        appDao.deleteDirector(director.toEntity())
    }

    override suspend fun addActor(name: String, birthday: String, knownFor: String) {
        appDao.insertActor(
            ActorEntity(name = name, birthday = birthday, knownFor = knownFor)
        )
    }

    override suspend fun updateActor(actor: Actor) {
        appDao.updateActor(actor.toEntity())
    }

    override suspend fun deleteActor(actor: Actor) {
        appDao.deleteActor(actor.toEntity())
    }

    override suspend fun addMovie(
        title: String,
        releaseYear: Int,
        durationMinutes: Int,
        rating: Double,
        directorId: Int?,
        actorIds: List<Int>
    ) {
        val insertedMovieId = appDao.insertMovie(
            MovieEntity(
                title = title,
                releaseYear = releaseYear,
                durationMinutes = durationMinutes,
                rating = rating,
                directorId = directorId
            )
        ).toInt()

        if (actorIds.isNotEmpty()) {
            appDao.insertMovieActors(
                actorIds.map { actorId -> MovieActorCrossRef(insertedMovieId, actorId) }
            )
        }
    }

    override suspend fun updateMovie(
        movie: Movie,
        directorId: Int?,
        actorIds: List<Int>
    ) {
        appDao.updateMovie(
            MovieEntity(
                id = movie.id,
                title = movie.title,
                releaseYear = movie.releaseYear,
                durationMinutes = movie.durationMinutes,
                rating = movie.rating,
                directorId = directorId
            )
        )
        appDao.deleteActorsForMovie(movie.id)
        if (actorIds.isNotEmpty()) {
            appDao.insertMovieActors(
                actorIds.map { actorId -> MovieActorCrossRef(movie.id, actorId) }
            )
        }
    }

    override suspend fun deleteMovie(movie: Movie) {
        appDao.deleteMovie(movie.toEntity())
    }

    override suspend fun clearAllData() {
        appDao.deleteAllMovieActors()
        appDao.deleteAllMovies()
        appDao.deleteAllDirectors()
        appDao.deleteAllActors()
    }

    override suspend fun restoreDefaultData() {
        clearAllData()
        insertDefaultRecords()
    }
}
