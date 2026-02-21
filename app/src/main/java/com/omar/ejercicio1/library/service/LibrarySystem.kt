package com.omar.ejercicio1.library.service

import com.omar.ejercicio1.library.exceptions.ActiveLoanNotFoundException
import com.omar.ejercicio1.library.exceptions.BookAlreadyLoanedException
import com.omar.ejercicio1.library.exceptions.LoanLimitReachedException
import com.omar.ejercicio1.library.model.Book
import com.omar.ejercicio1.library.model.Loan
import com.omar.ejercicio1.library.model.User
import com.omar.ejercicio1.library.repository.LibraryRepository
import java.time.LocalDate

class LibrarySystem(
    private val repo: LibraryRepository,
    private val maxLoans: Int = 3
) {

    fun borrowBook(user: User, book: Book) {
        val activeLoans = repo.getLoans().filter { it.isActive() }

        // No se puede prestar un libro ya prestado
        if (activeLoans.any { it.book.isbn == book.isbn }) {
            throw BookAlreadyLoanedException("Book ${book.title} already loaned")
        }

        // Máximo 3 libros por usuario
        val userActiveCount = activeLoans.count { it.user.id == user.id }
        if (userActiveCount >= maxLoans) {
            throw LoanLimitReachedException("User ${user.name} reached loan limit ($maxLoans)")
        }

        // Actualizar estado
        book.available = false
        user.borrowedBooks.add(book)

        // Registrar préstamo
        repo.addLoan(
            Loan(
                book = book,
                user = user,
                loanDate = LocalDate.now(),
                returnDate = null
            )
        )
    }

    fun returnBook(user: User, book: Book) {
        val loan = repo.getLoans()
            .firstOrNull { it.isActive() && it.user.id == user.id && it.book.isbn == book.isbn }
            ?: throw ActiveLoanNotFoundException("No active loan for ${user.name} and ${book.title}")

        loan.returnDate = LocalDate.now()
        book.available = true
        user.borrowedBooks.removeIf { it.isbn == book.isbn }
    }
}

