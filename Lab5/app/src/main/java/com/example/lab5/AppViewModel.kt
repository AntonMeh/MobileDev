package com.example.lab5

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.lab5.model.Actor
import com.example.lab5.model.Director
import com.example.lab5.model.Movie
import com.example.lab5.model.MyListable
import com.example.lab5.repository.AppRepository
import com.example.lab5.ui.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(
    private val appRepository: AppRepository
) : ViewModel() {

    private val _homeBackStack = MutableStateFlow<List<Screen>>(listOf(Screen.Home))
    val homeBackStack: StateFlow<List<Screen>> = _homeBackStack.asStateFlow()

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    private val _studentInfo = MutableStateFlow("Інформація про студента прихована")
    val studentInfo: StateFlow<String> = _studentInfo.asStateFlow()

    private val _appList = MutableStateFlow<List<MyListable>>(emptyList())
    val appList: StateFlow<List<MyListable>> = _appList.asStateFlow()

    private val _directors = MutableStateFlow<List<Director>>(emptyList())
    val directors: StateFlow<List<Director>> = _directors.asStateFlow()

    private val _actors = MutableStateFlow<List<Actor>>(emptyList())
    val actors: StateFlow<List<Actor>> = _actors.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _apiError = MutableStateFlow<String?>(null)
    val apiError: StateFlow<String?> = _apiError.asStateFlow()

    init {
        loadData()
    }

    fun navigateTo(screen: Screen) {
        _homeBackStack.update { it + screen }
    }

    fun navigateBack(): Boolean {
        if (_homeBackStack.value.size > 1) {
            _homeBackStack.update { it.dropLast(1) }
            return true
        }
        return false
    }

    fun incrementCount() {
        _count.value++
    }

    fun updateStudentInfo(newInfo: String) {
        _studentInfo.value = newInfo
    }

    fun loadData() {
        viewModelScope.launch {
            refreshStateFromDb()
        }
    }

    fun loadDataFromApi() {
        viewModelScope.launch {
            _isLoading.value = true
            _apiError.value = null
            try {
                val synced = appRepository.syncFromApi()
                if (synced) {
                    refreshStateFromDb()
                } else {
                    _apiError.value = "Зовнішній API повернув порожню відповідь"
                }
            } catch (e: Exception) {
                _apiError.value = "Помилка мережі: ${e.localizedMessage ?: "перевірте інтернет"}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addDirector(name: String, birthday: String, country: String) = executeAndReload {
        appRepository.addDirector(name.trim(), birthday.trim(), country.trim())
    }

    fun updateDirector(director: Director) = executeAndReload {
        appRepository.updateDirector(director)
    }

    fun deleteDirector(director: Director) = executeAndReload {
        appRepository.deleteDirector(director)
    }

    fun addActor(name: String, birthday: String, knownFor: String) = executeAndReload {
        appRepository.addActor(name.trim(), birthday.trim(), knownFor.trim())
    }

    fun updateActor(actor: Actor) = executeAndReload {
        appRepository.updateActor(actor)
    }

    fun deleteActor(actor: Actor) = executeAndReload {
        appRepository.deleteActor(actor)
    }

    fun addMovie(
        title: String,
        releaseYear: Int,
        durationMinutes: Int,
        rating: Double,
        directorId: Int?,
        actorIds: List<Int>
    ) = executeAndReload {
        appRepository.addMovie(
            title = title.trim(),
            releaseYear = releaseYear,
            durationMinutes = durationMinutes,
            rating = rating,
            directorId = directorId,
            actorIds = actorIds
        )
    }

    fun updateMovie(
        movie: Movie,
        directorId: Int?,
        actorIds: List<Int>
    ) = executeAndReload {
        appRepository.updateMovie(movie = movie, directorId = directorId, actorIds = actorIds)
    }

    fun deleteMovie(movie: Movie) = executeAndReload {
        appRepository.deleteMovie(movie)
    }

    fun clearAllData() = executeAndReload {
        appRepository.clearAllData()
    }

    fun restoreDefaultData() = executeAndReload {
        appRepository.restoreDefaultData()
    }

    private fun executeAndReload(action: suspend () -> Unit) {
        viewModelScope.launch {
            action()
            refreshStateFromDb()
        }
    }

    private suspend fun refreshStateFromDb() {
        _appList.value = appRepository.getAllDataFromDb()
        _directors.value = appRepository.getAllDirectors()
        _actors.value = appRepository.getAllActors()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val application = checkNotNull(
                    extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                ) as Lab5Application
                return AppViewModel(application.appRepository) as T
            }
        }
    }
}
