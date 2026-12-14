package com.example.lab5.db

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.lab5.dao.ActorDao
import com.example.lab5.dao.DirectorDao
import com.example.lab5.dao.MovieDao
import com.example.lab5.entity.ActorEntity
import com.example.lab5.entity.DirectorEntity
import com.example.lab5.entity.MovieActorCrossRef
import com.example.lab5.entity.MovieEntity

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
    abstract fun directorDao(): DirectorDao
    abstract fun actorDao(): ActorDao
    abstract fun movieDao(): MovieDao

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
