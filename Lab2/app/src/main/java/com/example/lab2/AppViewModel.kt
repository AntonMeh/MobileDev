package com.example.lab2

import androidx.lifecycle.ViewModel
import com.example.lab2.ui.screens.MainSubRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AppViewModel : ViewModel() {

    private val _homeBackStack = MutableStateFlow<List<MainSubRoute>>(listOf(MainSubRoute.SubScreen1))
    val homeBackStack: StateFlow<List<MainSubRoute>> = _homeBackStack.asStateFlow()

    private val _message = MutableStateFlow("Привіт! Це головна сторінка")
    val message: StateFlow<String> = _message.asStateFlow()

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    private val _studentInfo = MutableStateFlow("Інформація про студента прихована")
    val studentInfo: StateFlow<String> = _studentInfo.asStateFlow()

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
}

