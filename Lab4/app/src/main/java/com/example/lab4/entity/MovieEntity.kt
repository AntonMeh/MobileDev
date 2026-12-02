package com.example.lab4.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    tableName = "movies",
    foreignKeys = [
        ForeignKey(
            entity = DirectorEntity::class,
            parentColumns = ["director_id"],
            childColumns = ["director_id"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class MovieEntity(
    @ColumnInfo(name = "movie_title")
    val title: String,

    @ColumnInfo(name = "release_year")
    val releaseYear: Int,

    @ColumnInfo(name = "duration_minutes")
    val durationMinutes: Int,

    @ColumnInfo(name = "rating")
    val rating: Double,

    @ColumnInfo(name = "director_id", index = true)
    val directorId: Int?,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "movie_id")
    val id: Int = 0
)
