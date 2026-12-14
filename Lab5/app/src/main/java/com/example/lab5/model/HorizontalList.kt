package com.example.lab5.model

data class HorizontalList(
    val title: String,
    val actorList: List<Actor>,
    override val id: Int
) : MyListable
