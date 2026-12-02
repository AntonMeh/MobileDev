package com.example.lab4.model

data class HorizontalList(
    val title: String,
    val actorList: List<Actor>,
    override val id: Int
) : MyListable
