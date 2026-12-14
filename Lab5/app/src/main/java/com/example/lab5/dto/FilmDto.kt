package com.example.lab5.dto

import com.google.gson.annotations.SerializedName

data class FilmDto(
    @SerializedName("id")
    val id: String = "",

    @SerializedName("title")
    val title: String = "",

    @SerializedName("director")
    val director: String = "",

    @SerializedName("producer")
    val producer: String = "",

    @SerializedName("release_date")
    val releaseDate: String = "2000",

    @SerializedName("running_time")
    val runningTime: String = "100",

    @SerializedName("rt_score")
    val rtScore: String = "80",

    @SerializedName("url")
    val url: String = ""
)
