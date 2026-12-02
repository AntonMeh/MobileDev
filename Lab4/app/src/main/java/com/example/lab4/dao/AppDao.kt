package com.example.lab4.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.example.lab4.entity.ActorEntity
import com.example.lab4.entity.DirectorEntity
import com.example.lab4.entity.MovieActorCrossRef
import com.example.lab4.entity.MovieEntity
import com.example.lab4.entity.MovieWithDetails

@Dao
interface AppDao {
    // --- Director DAO ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDirector(directorEntity: DirectorEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllDirectors(directors: List<DirectorEntity>): List<Long>

    @Update
    suspend fun updateDirector(directorEntity: DirectorEntity)

    @Delete
    suspend fun deleteDirector(directorEntity: DirectorEntity)

    @Query("DELETE FROM directors")
    suspend fun deleteAllDirectors()

    @Query("SELECT * FROM directors ORDER BY director_id ASC")
    suspend fun getDirectors(): List<DirectorEntity>

    // --- Actor DAO ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActor(actorEntity: ActorEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllActors(actors: List<ActorEntity>): List<Long>

    @Update
    suspend fun updateActor(actorEntity: ActorEntity)

    @Delete
    suspend fun deleteActor(actorEntity: ActorEntity)

    @Query("DELETE FROM actors")
    suspend fun deleteAllActors()

    @Query("SELECT * FROM actors ORDER BY actor_id ASC")
    suspend fun getActors(): List<ActorEntity>

    // --- Movie DAO ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movieEntity: MovieEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllMovies(movies: List<MovieEntity>): List<Long>

    @Update
    suspend fun updateMovie(movieEntity: MovieEntity)

    @Delete
    suspend fun deleteMovie(movieEntity: MovieEntity)

    @Query("DELETE FROM movies")
    suspend fun deleteAllMovies()

    @Transaction
    @Query("SELECT * FROM movies ORDER BY movie_id ASC")
    suspend fun getMoviesWithDetails(): List<MovieWithDetails>

    // --- Movie-Actor CrossRef DAO ---
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMovieActors(refs: List<MovieActorCrossRef>)

    @Query("DELETE FROM movie_actors WHERE movie_id = :movieId")
    suspend fun deleteActorsForMovie(movieId: Int)

    @Query("DELETE FROM movie_actors")
    suspend fun deleteAllMovieActors()
}
