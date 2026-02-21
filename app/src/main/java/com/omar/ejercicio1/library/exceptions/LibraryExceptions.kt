package com.omar.ejercicio1.library.exceptions

class BookAlreadyLoanedException(message: String) : IllegalStateException(message)
class LoanLimitReachedException(message: String) : IllegalStateException(message)
class ActiveLoanNotFoundException(message: String) : IllegalStateException(message)
