package com.omar.ejercicio1.library.model

import java.time.LocalDate

data class Loan(
    val book: Book,
    val user: User,
    val loanDate: LocalDate = LocalDate.now(),
    var returnDate: LocalDate? = null
) {
    fun isActive(): Boolean = returnDate == null
}

