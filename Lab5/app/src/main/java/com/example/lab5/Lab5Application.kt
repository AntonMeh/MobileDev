package com.example.lab5

import android.app.Application
import com.example.lab5.api.AppRetrofitApi
import com.example.lab5.api.AppRetrofitClient
import com.example.lab5.db.AppDataBase
import com.example.lab5.repository.AppRepository
import com.example.lab5.repository.AppRepositoryImpl

class Lab5Application : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }

    private val appRetrofitClient by lazy { AppRetrofitClient.instance }

    val appRepository: AppRepository by lazy {
        AppRepositoryImpl(
            directorDao = appDataBase.directorDao(),
            actorDao = appDataBase.actorDao(),
            movieDao = appDataBase.movieDao(),
            appRetrofitApi = appRetrofitClient.create(AppRetrofitApi::class.java)
        )
    }
}
