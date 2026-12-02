package com.example.lab4.db

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.lab4.dao.AppDao
import com.example.lab4.entity.ActorEntity
import com.example.lab4.entity.DirectorEntity
import com.example.lab4.entity.MovieActorCrossRef
import com.example.lab4.entity.MovieEntity

@Database(
    entities = [
        DirectorEntity::class,
        ActorEntity::class,
        MovieEntity::class,
        MovieActorCrossRef::class
    ],
    version = 1
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDataBase? = null

        fun getDatabase(context: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder<AppDataBase>(
                    context.applicationContext,
                    "movies_database.db3"
                )
                    .setDriver(AndroidSQLiteDriver())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
