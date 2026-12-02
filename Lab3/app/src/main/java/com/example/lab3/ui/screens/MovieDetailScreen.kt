package com.example.lab3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lab3.R
import com.example.lab3.model.Actor
import com.example.lab3.model.Director
import com.example.lab3.model.HorizontalList
import com.example.lab3.model.Movie
import com.example.lab3.ui.components.DirectorCard
import com.example.lab3.ui.components.HorizontalActorList

@Composable
fun MovieDetailScreen(
    movie: Movie,
    onBack: () -> Unit,
    onDirectorClick: (Director) -> Unit,
    onActorClick: (Actor) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "${movie.title} (${movie.releaseYear})",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "★ ${movie.rating} • ${movie.durationMinutes} хв",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (movie.director != null) {
            DirectorCard(
                director = movie.director,
                onClick = { onDirectorClick(movie.director) }
            )
        } else {
            Text(
                text = stringResource(R.string.unknown_director),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (movie.actors.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))

            HorizontalActorList(
                horizontalList = HorizontalList(
                    title = "Актори у фільмі",
                    actorList = movie.actors,
                    id = movie.id
                ),
                onActorClick = onActorClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(text = "<- Назад до списку")
        }
    }
}
