package com.example.lab5.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.example.lab5.entity.DirectorEntity

@Dao
interface DirectorDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(director: DirectorEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(directors: List<DirectorEntity>): List<Long>

    @Update
    suspend fun update(director: DirectorEntity)

    @Delete
    suspend fun delete(director: DirectorEntity)

    @Query("DELETE FROM directors")
    suspend fun deleteAll()

    @Query("SELECT * FROM directors ORDER BY director_id ASC")
    suspend fun getAll(): List<DirectorEntity>
}
