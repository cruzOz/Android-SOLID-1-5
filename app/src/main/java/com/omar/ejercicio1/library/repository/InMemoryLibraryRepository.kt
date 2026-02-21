package com.omar.ejercicio1.library.repository

import com.omar.ejercicio1.library.model.Book
import com.omar.ejercicio1.library.model.Loan
import com.omar.ejercicio1.library.model.User

class InMemoryLibraryRepository : LibraryRepository {

    private val books = mutableListOf<Book>()
    private val users = mutableListOf<User>()
    private val loans = mutableListOf<Loan>()

    override fun addBook(book: Book) { books.add(book) }
    override fun addUser(user: User) { users.add(user) }
    override fun addLoan(loan: Loan) { loans.add(loan) }

    override fun getBooks(): List<Book> = books.toList()
    override fun getUsers(): List<User> = users.toList()
    override fun getLoans(): List<Loan> = loans.toList()
}

