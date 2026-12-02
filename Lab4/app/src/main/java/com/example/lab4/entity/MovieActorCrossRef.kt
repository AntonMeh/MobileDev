package com.example.lab4.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index

@Entity(
    tableName = "movie_actors",
    primaryKeys = ["movie_id", "actor_id"],
    indices = [
        Index(value = ["movie_id"]),
        Index(value = ["actor_id"])
    ],
    foreignKeys = [
        ForeignKey(
            entity = MovieEntity::class,
            parentColumns = ["movie_id"],
            childColumns = ["movie_id"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ActorEntity::class,
            parentColumns = ["actor_id"],
            childColumns = ["actor_id"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class MovieActorCrossRef(
    @ColumnInfo(name = "movie_id")
    val movieId: Int,

    @ColumnInfo(name = "actor_id")
    val actorId: Int
)
