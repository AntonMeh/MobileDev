package com.example.lab4

import android.app.Application
import com.example.lab4.db.AppDataBase
import com.example.lab4.repository.AppRepository
import com.example.lab4.repository.AppRepositoryImpl

class Lab4Application : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }

    val appRepository: AppRepository by lazy {
        AppRepositoryImpl(appDao = appDataBase.appDao())
    }
}
