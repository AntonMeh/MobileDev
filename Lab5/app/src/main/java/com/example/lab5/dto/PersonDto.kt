package com.example.lab5.dto

import com.google.gson.annotations.SerializedName

data class PersonDto(
    @SerializedName("id")
    val id: String = "",

    @SerializedName("name")
    val name: String = "",

    @SerializedName("gender")
    val gender: String = "",

    @SerializedName("age")
    val age: String = "",

    @SerializedName("films")
    val films: List<String> = emptyList(),

    @SerializedName("url")
    val url: String = ""
)
