package com.example.lab4.model

data class HeaderItem(
    val title: String,
    override val id: Int
) : MyListable
