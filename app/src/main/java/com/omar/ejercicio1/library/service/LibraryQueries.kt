package com.omar.ejercicio1.library.service

import com.omar.ejercicio1.library.model.Book
import com.omar.ejercicio1.library.model.Loan
import com.omar.ejercicio1.library.repository.LibraryRepository

class LibraryQueries(
    private val repo: LibraryRepository
) {
    fun getActiveLoans(): List<Loan> = repo.getLoans().filter { it.isActive() }

    fun getBooksOnLoan(): List<Book> = getActiveLoans().map { it.book }

    fun getAvailableBooks(): List<Book> = repo.getBooks().filter { it.available }
}

