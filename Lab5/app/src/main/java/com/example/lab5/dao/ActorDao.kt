package com.example.lab5.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.example.lab5.entity.ActorEntity

@Dao
interface ActorDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(actor: ActorEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(actors: List<ActorEntity>): List<Long>

    @Update
    suspend fun update(actor: ActorEntity)

    @Delete
    suspend fun delete(actor: ActorEntity)

    @Query("DELETE FROM actors")
    suspend fun deleteAll()

    @Query("SELECT * FROM actors ORDER BY actor_id ASC")
    suspend fun getAll(): List<ActorEntity>
}
