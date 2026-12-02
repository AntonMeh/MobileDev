package com.example.lab3.model

import kotlinx.serialization.Serializable

@Serializable
data class Director(
    val name: String,
    val birthday: String,
    val country: String,
    override val id: Int
) : MyListable
