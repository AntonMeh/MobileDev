package com.example.lab5.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.example.lab5.entity.MovieActorCrossRef
import com.example.lab5.entity.MovieEntity
import com.example.lab5.entity.MovieWithDetails

@Dao
interface MovieDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: MovieEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(movies: List<MovieEntity>): List<Long>

    @Update
    suspend fun update(movie: MovieEntity)

    @Delete
    suspend fun delete(movie: MovieEntity)

    @Query("DELETE FROM movies")
    suspend fun deleteAll()

    @Transaction
    @Query("SELECT * FROM movies ORDER BY movie_id ASC")
    suspend fun getAllWithDetails(): List<MovieWithDetails>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMovieActors(refs: List<MovieActorCrossRef>)

    @Query("DELETE FROM movie_actors WHERE movie_id = :movieId")
    suspend fun deleteActorsForMovie(movieId: Int)

    @Query("DELETE FROM movie_actors")
    suspend fun deleteAllMovieActors()
}
