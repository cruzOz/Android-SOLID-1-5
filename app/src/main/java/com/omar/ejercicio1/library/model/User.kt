package com.omar.ejercicio1.library.model

data class User(
    val id: Int,
    val name: String,
    val borrowedBooks: MutableList<Book> = mutableListOf()
)

