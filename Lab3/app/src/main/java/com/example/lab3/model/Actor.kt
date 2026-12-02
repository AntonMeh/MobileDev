package com.example.lab3.model

import kotlinx.serialization.Serializable

@Serializable
data class Actor(
    val name: String,
    val birthday: String,
    val knownFor: String,
    override val id: Int
) : MyListable
