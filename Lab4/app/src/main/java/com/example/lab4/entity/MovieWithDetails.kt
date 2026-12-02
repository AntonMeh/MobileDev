package com.example.lab4.entity

import androidx.room3.Embedded
import androidx.room3.Junction
import androidx.room3.Relation

data class MovieWithDetails(
    @Embedded
    val movieEntity: MovieEntity,

    @Relation(
        parentColumns = ["director_id"],
        entityColumns = ["director_id"]
    )
    val directorEntity: DirectorEntity?,

    @Relation(
        parentColumns = ["movie_id"],
        entityColumns = ["actor_id"],
        associateBy = Junction(MovieActorCrossRef::class)
    )
    val actorEntities: List<ActorEntity>
)
