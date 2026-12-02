package com.example.lab3.ui.screens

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import com.example.lab3.AppViewModel
import com.example.lab3.model.Actor
import com.example.lab3.model.Director
import com.example.lab3.model.HorizontalList
import com.example.lab3.model.Movie
import com.example.lab3.ui.components.ActorHorizontalCard
import com.example.lab3.ui.components.DirectorCard
import com.example.lab3.ui.components.HorizontalActorList
import com.example.lab3.ui.components.MovieCard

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
    modifier: Modifier = Modifier,
    appViewModel: AppViewModel = viewModel()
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
                    onBack = { appViewModel.navigateBack() }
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
    val message by appViewModel.message.collectAsStateWithLifecycle()
    val appList by appViewModel.appList.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(color = MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(vertical = 8.dp),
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
                    }
                }
            ) { item ->
                when (item) {
                    is Director -> DirectorCard(
                        director = item,
                        onClick = { onDirectorClick(item) }
                    )

                    is Actor -> ActorHorizontalCard(
                        actor = item,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onClick = { onActorClick(item) }
                    )

                    is Movie -> MovieCard(
                        movie = item,
                        onClick = { onMovieClick(item) }
                    )

                    is HorizontalList -> HorizontalActorList(
                        horizontalList = item,
                        onActorClick = onActorClick
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    appViewModel.updateMessage("Список оновлено (${appList.size} елементів)")
                    appViewModel.reloadLocalData()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Оновити")
            }

            OutlinedButton(
                onClick = onNavigateToSecond,
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Підекран 2 ->")
            }
        }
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
