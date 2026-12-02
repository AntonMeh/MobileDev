package com.example.lab4.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import com.example.lab4.AppViewModel
import com.example.lab4.model.Actor
import com.example.lab4.model.Director
import com.example.lab4.model.HeaderItem
import com.example.lab4.model.HorizontalList
import com.example.lab4.model.Movie
import com.example.lab4.ui.components.ActorFormDialog
import com.example.lab4.ui.components.ActorHorizontalCard
import com.example.lab4.ui.components.ConfirmActionDialog
import com.example.lab4.ui.components.DirectorCard
import com.example.lab4.ui.components.DirectorFormDialog
import com.example.lab4.ui.components.HorizontalActorList
import com.example.lab4.ui.components.MovieCard
import com.example.lab4.ui.components.MovieFormDialog

@Serializable
sealed interface MainSubRoute : NavKey {
    @Serializable
    data object SubScreen1 : MainSubRoute

    @Serializable
    data object SubScreen2 : MainSubRoute

    @Serializable
    data object SubScreen3 : MainSubRoute

    @Serializable
    data class DirectorDetails(val director: Director) : MainSubRoute

    @Serializable
    data class ActorDetails(val actor: Actor) : MainSubRoute

    @Serializable
    data class MovieDetails(val movie: Movie) : MainSubRoute
}

@Composable
fun MainScreen(
    appViewModel: AppViewModel,
    modifier: Modifier = Modifier
) {
    val backStack by appViewModel.homeBackStack.collectAsStateWithLifecycle()

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = { appViewModel.navigateBack() },
        entryProvider = entryProvider {
            entry<MainSubRoute.SubScreen1> {
                MainSubScreen1(
                    appViewModel = appViewModel,
                    onNavigateToSecond = { appViewModel.navigateTo(MainSubRoute.SubScreen2) },
                    onDirectorClick = { director -> appViewModel.navigateTo(MainSubRoute.DirectorDetails(director)) },
                    onActorClick = { actor -> appViewModel.navigateTo(MainSubRoute.ActorDetails(actor)) },
                    onMovieClick = { movie -> appViewModel.navigateTo(MainSubRoute.MovieDetails(movie)) }
                )
            }

            entry<MainSubRoute.SubScreen2> {
                MainSubScreen2(
                    onNavigateToThird = { appViewModel.navigateTo(MainSubRoute.SubScreen3) },
                    onBack = { appViewModel.navigateBack() }
                )
            }

            entry<MainSubRoute.SubScreen3> {
                MainSubScreen3(
                    onBack = { appViewModel.navigateBack() }
                )
            }

            entry<MainSubRoute.DirectorDetails> { route ->
                DirectorDetailScreen(
                    director = route.director,
                    onBack = { appViewModel.navigateBack() }
                )
            }

            entry<MainSubRoute.ActorDetails> { route ->
                ActorDetailScreen(
                    actor = route.actor,
                    onBack = { appViewModel.navigateBack() },
                    onUpdateActor = { updated -> appViewModel.updateActor(updated) },
                    onDeleteActor = { actor -> appViewModel.deleteActor(actor) }
                )
            }

            entry<MainSubRoute.MovieDetails> { route ->
                MovieDetailScreen(
                    movie = route.movie,
                    onBack = { appViewModel.navigateBack() },
                    onDirectorClick = { director -> appViewModel.navigateTo(MainSubRoute.DirectorDetails(director)) },
                    onActorClick = { actor -> appViewModel.navigateTo(MainSubRoute.ActorDetails(actor)) }
                )
            }
        }
    )
}

@Composable
fun MainSubScreen1(
    appViewModel: AppViewModel,
    onNavigateToSecond: () -> Unit,
    onDirectorClick: (Director) -> Unit,
    onActorClick: (Actor) -> Unit,
    onMovieClick: (Movie) -> Unit
) {
    val appList by appViewModel.appList.collectAsStateWithLifecycle()
    val directors by appViewModel.directors.collectAsStateWithLifecycle()
    val actors by appViewModel.actors.collectAsStateWithLifecycle()

    var showDirectorDialog by remember { mutableStateOf(false) }
    var editingDirector by remember { mutableStateOf<Director?>(null) }

    var showActorDialog by remember { mutableStateOf(false) }

    var showMovieDialog by remember { mutableStateOf(false) }
    var editingMovie by remember { mutableStateOf<Movie?>(null) }

    var directorToDelete by remember { mutableStateOf<Director?>(null) }
    var movieToDelete by remember { mutableStateOf<Movie?>(null) }
    var showRestoreDialog by remember { mutableStateOf(false) }
    var showClearDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🎬 Кінокаталог",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            editingDirector = null
                            showDirectorDialog = true
                        },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+ Режисер", maxLines = 1)
                    }

                    Button(
                        onClick = {
                            editingMovie = null
                            showMovieDialog = true
                        },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+ Фільм", maxLines = 1)
                    }

                    FilledTonalButton(
                        onClick = { showActorDialog = true },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+ Актор", maxLines = 1)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TextButton(onClick = { showRestoreDialog = true }) {
                        Text("Відновити базові")
                    }
                    TextButton(onClick = { showClearDialog = true }) {
                        Text("Очистити БД", color = MaterialTheme.colorScheme.error)
                    }
                    TextButton(onClick = onNavigateToSecond) {
                        Text("Підекран 2 ->")
                    }
                }
            }
        }

        if (appList.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "База даних порожня",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Додайте режисера, актора чи фільм, або натисніть «Відновити базові».",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(color = MaterialTheme.colorScheme.background),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(
                    items = appList,
                    key = { item ->
                        when (item) {
                            is Director -> "director_${item.id}"
                            is Actor -> "actor_${item.id}"
                            is Movie -> "movie_${item.id}"
                            is HorizontalList -> "horizontal_${item.id}"
                            is HeaderItem -> "header_${item.id}"
                        }
                    }
                ) { item ->
                    when (item) {
                        is HeaderItem -> Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(
                                start = 16.dp,
                                end = 16.dp,
                                top = 12.dp,
                                bottom = 4.dp
                            )
                        )

                        is Director -> DirectorCard(
                            director = item,
                            onClick = { onDirectorClick(item) },
                            onEdit = {
                                editingDirector = item
                                showDirectorDialog = true
                            },
                            onDelete = { directorToDelete = item }
                        )

                        is Actor -> ActorHorizontalCard(
                            actor = item,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            onClick = { onActorClick(item) }
                        )

                        is Movie -> MovieCard(
                            movie = item,
                            onClick = { onMovieClick(item) },
                            onEdit = {
                                editingMovie = item
                                showMovieDialog = true
                            },
                            onDelete = { movieToDelete = item }
                        )

                        is HorizontalList -> HorizontalActorList(
                            horizontalList = item,
                            onActorClick = onActorClick
                        )
                    }
                }
            }
        }
    }

    if (showDirectorDialog) {
        DirectorFormDialog(
            initialDirector = editingDirector,
            onDismiss = { showDirectorDialog = false },
            onConfirm = { name, birthday, country ->
                val current = editingDirector
                if (current == null) {
                    appViewModel.addDirector(name, birthday, country)
                } else {
                    appViewModel.updateDirector(
                        current.copy(
                            name = name.trim(),
                            birthday = birthday.trim(),
                            country = country.trim()
                        )
                    )
                }
                showDirectorDialog = false
            }
        )
    }

    if (showActorDialog) {
        ActorFormDialog(
            initialActor = null,
            onDismiss = { showActorDialog = false },
            onConfirm = { name, birthday, knownFor ->
                appViewModel.addActor(name, birthday, knownFor)
                showActorDialog = false
            }
        )
    }

    if (showMovieDialog) {
        MovieFormDialog(
            initialMovie = editingMovie,
            directors = directors,
            actors = actors,
            onDismiss = { showMovieDialog = false },
            onConfirm = { title, year, duration, rating, directorId, actorIds ->
                val current = editingMovie
                if (current == null) {
                    appViewModel.addMovie(title, year, duration, rating, directorId, actorIds)
                } else {
                    appViewModel.updateMovie(
                        movie = current.copy(
                            title = title.trim(),
                            releaseYear = year,
                            durationMinutes = duration,
                            rating = rating
                        ),
                        directorId = directorId,
                        actorIds = actorIds
                    )
                }
                showMovieDialog = false
            }
        )
    }

    directorToDelete?.let { director ->
        ConfirmActionDialog(
            title = "Видалити режисера?",
            message = "Ви дійсно хочете видалити режисера ${director.name}? Усі пов'язані з ним фільми також будуть видалені (CASCADE).",
            confirmText = "Видалити",
            onDismiss = { directorToDelete = null },
            onConfirm = {
                appViewModel.deleteDirector(director)
                directorToDelete = null
            }
        )
    }

    movieToDelete?.let { movie ->
        ConfirmActionDialog(
            title = "Видалити фільм?",
            message = "Ви дійсно хочете видалити фільм «${movie.title}»?",
            confirmText = "Видалити",
            onDismiss = { movieToDelete = null },
            onConfirm = {
                appViewModel.deleteMovie(movie)
                movieToDelete = null
            }
        )
    }

    if (showRestoreDialog) {
        ConfirmActionDialog(
            title = "Відновити базові дані?",
            message = "Поточні записи в базі даних будуть замінені початковим набором фільмів, режисерів та акторів.",
            confirmText = "Відновити",
            isDestructive = false,
            onDismiss = { showRestoreDialog = false },
            onConfirm = {
                showRestoreDialog = false
                appViewModel.restoreDefaultData()
            }
        )
    }

    if (showClearDialog) {
        ConfirmActionDialog(
            title = "Очистити базу даних?",
            message = "Усі режисери, актори та фільми будуть видалені з локальної БД.",
            confirmText = "Очистити",
            onDismiss = { showClearDialog = false },
            onConfirm = {
                showClearDialog = false
                appViewModel.clearAllData()
            }
        )
    }
}

@Composable
fun MainSubScreen2(
    onNavigateToThird: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Другий підекран",
            fontSize = 28.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "Це довільна розмітка другого підекрана",
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Button(
            onClick = onNavigateToThird,
            modifier = Modifier
                .width(240.dp)
                .height(50.dp)
        ) {
            Text(text = "На третій підекран ->", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .width(240.dp)
                .height(50.dp)
        ) {
            Text(text = "<- Назад", fontSize = 16.sp)
        }
    }
}

@Composable
fun MainSubScreen3(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Третій підекран (Деталі)",
            fontSize = 26.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "Ви успішно здійснили два переходи! Натисніть кнопку нижче або системний жест «Назад».",
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Button(
            onClick = onBack,
            modifier = Modifier
                .width(240.dp)
                .height(50.dp)
        ) {
            Text(text = "<- Повернутися назад", fontSize = 16.sp)
        }
    }
}
