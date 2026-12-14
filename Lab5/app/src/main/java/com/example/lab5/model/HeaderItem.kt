package com.example.lab5.model

data class HeaderItem(
    val title: String,
    override val id: Int
) : MyListable
