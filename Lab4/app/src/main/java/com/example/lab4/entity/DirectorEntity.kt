package com.example.lab4.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "directors")
data class DirectorEntity(
    @ColumnInfo(name = "director_name")
    val name: String,

    @ColumnInfo(name = "director_birthday")
    val birthday: String,

    @ColumnInfo(name = "director_country")
    val country: String,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "director_id")
    val id: Int = 0
)
