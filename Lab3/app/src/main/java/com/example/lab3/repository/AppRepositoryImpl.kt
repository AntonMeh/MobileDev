package com.example.lab3.repository

import com.example.lab3.model.Actor
import com.example.lab3.model.Director
import com.example.lab3.model.HorizontalList
import com.example.lab3.model.Movie
import com.example.lab3.model.MyListable

class AppRepositoryImpl : AppRepository {

    private val localDirectors: List<Director> = listOf(
        Director(name = "Крістофер Нолан", birthday = "30.07.1970", country = "Велика Британія", id = 1),
        Director(name = "Дені Вільньов", birthday = "03.10.1967", country = "Канада", id = 2),
        Director(name = "Квентін Тарантіно", birthday = "27.03.1963", country = "США", id = 3),
        Director(name = "Пон Джун Хо", birthday = "14.09.1969", country = "Південна Корея", id = 4),
        Director(name = "Олесь Санін", birthday = "30.07.1972", country = "Україна", id = 5),
    )

    private val localActors: List<Actor> = listOf(
        Actor(name = "Меттью МакКонахі", birthday = "04.11.1969", knownFor = "Інтерстеллар", id = 11),
        Actor(name = "Енн Гетевей", birthday = "12.11.1982", knownFor = "Інтерстеллар", id = 12),
        Actor(name = "Леонардо ДіКапріо", birthday = "11.11.1974", knownFor = "Початок", id = 13),
        Actor(name = "Кілліан Мерфі", birthday = "25.05.1976", knownFor = "Оппенгеймер", id = 14),
        Actor(name = "Тімоті Шаламе", birthday = "27.12.1995", knownFor = "Дюна", id = 15),
        Actor(name = "Зендея", birthday = "01.09.1996", knownFor = "Дюна", id = 16),
        Actor(name = "Семюел Л. Джексон", birthday = "21.12.1948", knownFor = "Кримінальне чтиво", id = 17),
        Actor(name = "Сон Кан Хо", birthday = "17.01.1967", knownFor = "Паразити", id = 18),
        Actor(name = "Сергій Стрельников", birthday = "13.11.1979", knownFor = "Довбуш", id = 19),
    )

    private val localAppList: List<MyListable> = listOf(
        Movie(
            title = "Інтерстеллар",
            releaseYear = 2014,
            durationMinutes = 169,
            rating = 8.7,
            director = localDirectors[0],
            actors = listOf(localActors[0], localActors[1]),
            id = 101
        ),
        Movie(
            title = "Початок",
            releaseYear = 2010,
            durationMinutes = 148,
            rating = 8.8,
            director = localDirectors[0],
            actors = listOf(localActors[2], localActors[3]),
            id = 102
        ),
        localDirectors[0],
        HorizontalList(
            title = "Актори (горизонтальний список)",
            actorList = localActors,
            id = 201
        ),
        Movie(
            title = "Дюна",
            releaseYear = 2021,
            durationMinutes = 155,
            rating = 8.0,
            director = localDirectors[1],
            actors = listOf(localActors[4], localActors[5]),
            id = 103
        ),
        Movie(
            title = "Оппенгеймер",
            releaseYear = 2023,
            durationMinutes = 180,
            rating = 8.4,
            director = localDirectors[0],
            actors = listOf(localActors[3]),
            id = 104
        ),
        localDirectors[1],
        Movie(
            title = "Кримінальне чтиво",
            releaseYear = 1994,
            durationMinutes = 154,
            rating = 8.9,
            director = localDirectors[2],
            actors = listOf(localActors[6]),
            id = 105
        ),
        Movie(
            title = "Паразити",
            releaseYear = 2019,
            durationMinutes = 132,
            rating = 8.5,
            director = localDirectors[3],
            actors = listOf(localActors[7]),
            id = 106
        ),
        localDirectors[2],
        Movie(
            title = "Довбуш",
            releaseYear = 2023,
            durationMinutes = 124,
            rating = 7.9,
            director = localDirectors[4],
            actors = listOf(localActors[8]),
            id = 107
        ),
        Movie(
            title = "Дюна: Частина друга",
            releaseYear = 2024,
            durationMinutes = 166,
            rating = 8.6,
            director = localDirectors[1],
            actors = listOf(localActors[4], localActors[5]),
            id = 108
        ),
        localDirectors[3],
        Movie(
            title = "Невідомий артхаусний фільм",
            releaseYear = 2025,
            durationMinutes = 98,
            rating = 7.2,
            director = null,
            actors = emptyList(),
            id = 109
        ),
        localDirectors[4],
    )

    override fun getAllLocalData(): List<MyListable> = localAppList

    override fun getLocalDirectors(): List<Director> = localDirectors

    override fun getLocalActors(): List<Actor> = localActors

    override fun getLocalMovies(): List<Movie> = localAppList.filterIsInstance<Movie>()
}
