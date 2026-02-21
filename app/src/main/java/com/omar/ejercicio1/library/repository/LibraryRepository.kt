package com.omar.ejercicio1.library.repository

import com.omar.ejercicio1.library.model.Book
import com.omar.ejercicio1.library.model.Loan
import com.omar.ejercicio1.library.model.User

interface LibraryRepository {
    fun addBook(book: Book)
    fun addUser(user: User)
    fun addLoan(loan: Loan)

    fun getBooks(): List<Book>
    fun getUsers(): List<User>
    fun getLoans(): List<Loan>
}

