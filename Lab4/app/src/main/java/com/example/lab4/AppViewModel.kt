package com.example.lab4

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.lab4.model.Actor
import com.example.lab4.model.Director
import com.example.lab4.model.Movie
import com.example.lab4.model.MyListable
import com.example.lab4.repository.AppRepository
import com.example.lab4.ui.screens.MainSubRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(
    private val appRepository: AppRepository
) : ViewModel() {

    private val _homeBackStack = MutableStateFlow<List<MainSubRoute>>(listOf(MainSubRoute.SubScreen1))
    val homeBackStack: StateFlow<List<MainSubRoute>> = _homeBackStack.asStateFlow()

    private val _message = MutableStateFlow("Кінокаталог (Room 3 SQLite)")
    val message: StateFlow<String> = _message.asStateFlow()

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

    init {
        loadData()
    }

    fun navigateTo(route: MainSubRoute) {
        _homeBackStack.update { currentStack ->
            currentStack + route
        }
    }

    fun navigateBack(): Boolean {
        if (_homeBackStack.value.size > 1) {
            _homeBackStack.update { currentStack ->
                currentStack.dropLast(1)
            }
            return true
        }
        return false
    }

    fun updateMessage(newMessage: String) {
        _message.value = newMessage
    }

    fun incrementCount() {
        _count.value++
    }

    fun updateStudentInfo(newInfo: String) {
        _studentInfo.value = newInfo
    }

    fun loadData() {
        viewModelScope.launch {
            _appList.value = appRepository.getAllDataFromDb()
            _directors.value = appRepository.getAllDirectors()
            _actors.value = appRepository.getAllActors()
        }
    }

    fun addDirector(name: String, birthday: String, country: String) {
        viewModelScope.launch {
            appRepository.addDirector(name.trim(), birthday.trim(), country.trim())
            loadData()
        }
    }

    fun updateDirector(director: Director) {
        viewModelScope.launch {
            appRepository.updateDirector(director)
            loadData()
        }
    }

    fun deleteDirector(director: Director) {
        viewModelScope.launch {
            appRepository.deleteDirector(director)
            loadData()
        }
    }

    fun addActor(name: String, birthday: String, knownFor: String) {
        viewModelScope.launch {
            appRepository.addActor(name.trim(), birthday.trim(), knownFor.trim())
            loadData()
        }
    }

    fun updateActor(actor: Actor) {
        viewModelScope.launch {
            appRepository.updateActor(actor)
            loadData()
        }
    }

    fun deleteActor(actor: Actor) {
        viewModelScope.launch {
            appRepository.deleteActor(actor)
            loadData()
        }
    }

    fun addMovie(
        title: String,
        releaseYear: Int,
        durationMinutes: Int,
        rating: Double,
        directorId: Int?,
        actorIds: List<Int>
    ) {
        viewModelScope.launch {
            appRepository.addMovie(
                title = title.trim(),
                releaseYear = releaseYear,
                durationMinutes = durationMinutes,
                rating = rating,
                directorId = directorId,
                actorIds = actorIds
            )
            loadData()
        }
    }

    fun updateMovie(
        movie: Movie,
        directorId: Int?,
        actorIds: List<Int>
    ) {
        viewModelScope.launch {
            appRepository.updateMovie(
                movie = movie,
                directorId = directorId,
                actorIds = actorIds
            )
            loadData()
        }
    }

    fun deleteMovie(movie: Movie) {
        viewModelScope.launch {
            appRepository.deleteMovie(movie)
            loadData()
        }
    }

    fun clearAllData() {
        viewModelScope.launch {
            appRepository.clearAllData()
            loadData()
        }
    }

    fun restoreDefaultData() {
        viewModelScope.launch {
            appRepository.restoreDefaultData()
            loadData()
        }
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
                ) as Lab4Application
                return AppViewModel(application.appRepository) as T
            }
        }
    }
}
