package com.example.lab4.model

import kotlinx.serialization.Serializable

@Serializable
data class Actor(
    val name: String,
    val birthday: String,
    val knownFor: String,
    override val id: Int = 0
) : MyListable
