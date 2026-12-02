package com.example.lab3.model

data class Director(
    val name: String,
    val birthday: String,
    val country: String,
    override val id: Int
) : MyListable
