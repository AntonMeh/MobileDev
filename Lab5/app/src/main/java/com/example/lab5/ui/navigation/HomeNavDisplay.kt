package com.example.lab5.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.lab5.AppViewModel
import com.example.lab5.ui.screens.ActorDetailScreen
import com.example.lab5.ui.screens.DirectorDetailScreen
import com.example.lab5.ui.screens.MainScreen
import com.example.lab5.ui.screens.MainSubScreen2
import com.example.lab5.ui.screens.MainSubScreen3
import com.example.lab5.ui.screens.MovieDetailScreen

@Composable
fun HomeNavDisplay(
    appViewModel: AppViewModel,
    modifier: Modifier = Modifier
) {
    val backStack by appViewModel.homeBackStack.collectAsStateWithLifecycle()

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = { appViewModel.navigateBack() },
        entryProvider = entryProvider {
            entry<Screen.Home> {
                MainScreen(
                    appViewModel = appViewModel,
                    onNavigateToSecond = { appViewModel.navigateTo(Screen.SubScreen2) },
                    onDirectorClick = { director -> appViewModel.navigateTo(Screen.DirectorDetails(director)) },
                    onActorClick = { actor -> appViewModel.navigateTo(Screen.ActorDetails(actor)) },
                    onMovieClick = { movie -> appViewModel.navigateTo(Screen.MovieDetails(movie)) }
                )
            }

            entry<Screen.SubScreen2> {
                MainSubScreen2(
                    onNavigateToThird = { appViewModel.navigateTo(Screen.SubScreen3) },
                    onBack = { appViewModel.navigateBack() }
                )
            }

            entry<Screen.SubScreen3> {
                MainSubScreen3(
                    onBack = { appViewModel.navigateBack() }
                )
            }

            entry<Screen.DirectorDetails> { route ->
                DirectorDetailScreen(
                    director = route.director,
                    onBack = { appViewModel.navigateBack() }
                )
            }

            entry<Screen.ActorDetails> { route ->
                ActorDetailScreen(
                    actor = route.actor,
                    onBack = { appViewModel.navigateBack() },
                    onUpdateActor = { updated -> appViewModel.updateActor(updated) },
                    onDeleteActor = { actor -> appViewModel.deleteActor(actor) }
                )
            }

            entry<Screen.MovieDetails> { route ->
                MovieDetailScreen(
                    movie = route.movie,
                    onBack = { appViewModel.navigateBack() },
                    onDirectorClick = { director -> appViewModel.navigateTo(Screen.DirectorDetails(director)) },
                    onActorClick = { actor -> appViewModel.navigateTo(Screen.ActorDetails(actor)) }
                )
            }
        }
    )
}
