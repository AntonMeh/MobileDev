package com.example.lab3.model

data class Actor(
    val name: String,
    val birthday: String,
    val knownFor: String,
    override val id: Int
) : MyListable
