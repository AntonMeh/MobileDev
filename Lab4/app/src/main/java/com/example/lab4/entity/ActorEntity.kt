package com.example.lab4.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "actors")
data class ActorEntity(
    @ColumnInfo(name = "actor_name")
    val name: String,

    @ColumnInfo(name = "actor_birthday")
    val birthday: String,

    @ColumnInfo(name = "actor_known_for")
    val knownFor: String,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "actor_id")
    val id: Int = 0
)
