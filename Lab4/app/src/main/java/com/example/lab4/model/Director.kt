package com.example.lab4.model

import kotlinx.serialization.Serializable

@Serializable
data class Director(
    val name: String,
    val birthday: String,
    val country: String,
    override val id: Int = 0
) : MyListable
