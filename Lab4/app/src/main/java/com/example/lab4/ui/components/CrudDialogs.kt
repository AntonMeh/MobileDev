package com.example.lab4.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab4.model.Actor
import com.example.lab4.model.Director
import com.example.lab4.model.Movie

@Composable
fun DirectorFormDialog(
    initialDirector: Director?,
    onDismiss: () -> Unit,
    onConfirm: (name: String, birthday: String, country: String) -> Unit
) {
    var name by remember { mutableStateOf(initialDirector?.name ?: "") }
    var birthday by remember { mutableStateOf(initialDirector?.birthday ?: "") }
    var country by remember { mutableStateOf(initialDirector?.country ?: "") }

    val isFormValid = name.isNotBlank() && birthday.isNotBlank() && country.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (initialDirector == null) "Новий режисер" else "Редагувати режисера")
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ім'я та прізвище") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = birthday,
                    onValueChange = { birthday = it },
                    label = { Text("Дата народження (дд.мм.рррр)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = country,
                    onValueChange = { country = it },
                    label = { Text("Країна") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                if (!isFormValid) {
                    Text(
                        text = "Заповніть усі поля для збереження",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = isFormValid,
                onClick = { onConfirm(name, birthday, country) }
            ) {
                Text("Зберегти")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Скасувати")
            }
        }
    )
}

@Composable
fun ActorFormDialog(
    initialActor: Actor?,
    onDismiss: () -> Unit,
    onConfirm: (name: String, birthday: String, knownFor: String) -> Unit
) {
    var name by remember { mutableStateOf(initialActor?.name ?: "") }
    var birthday by remember { mutableStateOf(initialActor?.birthday ?: "") }
    var knownFor by remember { mutableStateOf(initialActor?.knownFor ?: "") }

    val isFormValid = name.isNotBlank() && birthday.isNotBlank() && knownFor.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (initialActor == null) "Новий актор" else "Редагувати актора")
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ім'я та прізвище") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = birthday,
                    onValueChange = { birthday = it },
                    label = { Text("Дата народження (дд.мм.рррр)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = knownFor,
                    onValueChange = { knownFor = it },
                    label = { Text("Відомий(-а) за фільмом") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                if (!isFormValid) {
                    Text(
                        text = "Заповніть усі поля для збереження",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = isFormValid,
                onClick = { onConfirm(name, birthday, knownFor) }
            ) {
                Text("Зберегти")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Скасувати")
            }
        }
    )
}

@Composable
fun MovieFormDialog(
    initialMovie: Movie?,
    directors: List<Director>,
    actors: List<Actor>,
    onDismiss: () -> Unit,
    onConfirm: (
        title: String,
        releaseYear: Int,
        durationMinutes: Int,
        rating: Double,
        directorId: Int?,
        actorIds: List<Int>
    ) -> Unit
) {
    var title by remember { mutableStateOf(initialMovie?.title ?: "") }
    var yearText by remember { mutableStateOf(initialMovie?.releaseYear?.toString() ?: "2024") }
    var durationText by remember { mutableStateOf(initialMovie?.durationMinutes?.toString() ?: "120") }
    var ratingText by remember { mutableStateOf(initialMovie?.rating?.toString() ?: "8.0") }
    var selectedDirectorId by remember {
        mutableStateOf(initialMovie?.director?.id ?: directors.firstOrNull()?.id)
    }
    val selectedActorIds = remember {
        mutableStateListOf<Int>().apply {
            initialMovie?.actors?.forEach { add(it.id) }
        }
    }

    val releaseYear = yearText.toIntOrNull()
    val durationMinutes = durationText.toIntOrNull()
    val rating = ratingText.replace(',', '.').toDoubleOrNull()

    val isFormValid = title.isNotBlank() &&
        releaseYear != null && releaseYear in 1888..2100 &&
        durationMinutes != null && durationMinutes > 0 &&
        rating != null && rating in 0.0..10.0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (initialMovie == null) "Новий фільм" else "Редагувати фільм")
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Назва фільму") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = yearText,
                        onValueChange = { yearText = it.filter { ch -> ch.isDigit() }.take(4) },
                        label = { Text("Рік") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = durationText,
                        onValueChange = { durationText = it.filter { ch -> ch.isDigit() }.take(4) },
                        label = { Text("Хв") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = ratingText,
                        onValueChange = { ratingText = it.take(4) },
                        label = { Text("★ 0–10") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    text = "Режисер:",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedDirectorId = null },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedDirectorId == null,
                        onClick = { selectedDirectorId = null }
                    )
                    Text("Без режисера", style = MaterialTheme.typography.bodyMedium)
                }

                directors.forEach { director ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedDirectorId = director.id },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedDirectorId == director.id,
                            onClick = { selectedDirectorId = director.id }
                        )
                        Text(director.name, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                if (actors.isNotEmpty()) {
                    Text(
                        text = "Актори у фільмі:",
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    actors.forEach { actor ->
                        val isChecked = selectedActorIds.contains(actor.id)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (isChecked) selectedActorIds.remove(actor.id)
                                    else selectedActorIds.add(actor.id)
                                },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { checked ->
                                    if (checked) {
                                        if (!selectedActorIds.contains(actor.id)) selectedActorIds.add(actor.id)
                                    } else {
                                        selectedActorIds.remove(actor.id)
                                    }
                                }
                            )
                            Text(actor.name, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                if (!isFormValid) {
                    Text(
                        text = "Перевірте назву, рік (1888–2100), тривалість (>0) та рейтинг (0–10)",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = isFormValid,
                onClick = {
                    if (releaseYear != null && durationMinutes != null && rating != null) {
                        onConfirm(
                            title,
                            releaseYear,
                            durationMinutes,
                            rating,
                            selectedDirectorId,
                            selectedActorIds.toList()
                        )
                    }
                }
            ) {
                Text("Зберегти")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Скасувати")
            }
        }
    )
}

@Composable
fun ConfirmActionDialog(
    title: String,
    message: String,
    confirmText: String,
    isDestructive: Boolean = true,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(
                    text = confirmText,
                    color = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Скасувати")
            }
        }
    )
}
