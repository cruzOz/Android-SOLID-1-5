package com.omar.ejercicio1.library.model

data class Book(
    val title: String,
    val author: String,
    val isbn: String,
    var available: Boolean = true
)

