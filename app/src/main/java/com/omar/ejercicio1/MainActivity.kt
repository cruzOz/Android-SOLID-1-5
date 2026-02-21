package com.omar.ejercicio1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.omar.ejercicio1.library.model.Book
import com.omar.ejercicio1.library.model.User
import com.omar.ejercicio1.library.repository.InMemoryLibraryRepository
import com.omar.ejercicio1.library.service.LibraryQueries
import com.omar.ejercicio1.library.service.LibrarySystem

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = InMemoryLibraryRepository()
        val system = LibrarySystem(repo)
        val queries = LibraryQueries(repo)

        val user = User(1, "Ambrosio")

        val b1 = Book("Clean Code", "Robert C. Martin", "ISBN-1")
        val b2 = Book("Effective Kotlin", "Marcin Moskala", "ISBN-2")
        val b3 = Book("Kotlin in Action", "Dmitry Jemerov", "ISBN-3")
        val b4 = Book("Refactoring", "Martin Fowler", "ISBN-4")

        repo.addUser(user)
        repo.addBook(b1); repo.addBook(b2); repo.addBook(b3); repo.addBook(b4)

        system.borrowBook(user, b1)
        system.borrowBook(user, b2)

        Log.d("BIBLIOTECA", "EN PRESTAMO: ${queries.getBooksOnLoan()}")
        Log.d("BIBLIOTECA", "DISPONIBLES: ${queries.getAvailableBooks()}")
        Log.d("BIBLIOTECA", "LIBROS USUARIO: ${user.borrowedBooks}")

        system.returnBook(user, b1)

        Log.d("BIBLIOTECA", "DESPUES DEVOLVER:")
        Log.d("BIBLIOTECA", "EN PRESTAMO: ${queries.getBooksOnLoan()}")
        Log.d("BIBLIOTECA", "DISPONIBLES: ${queries.getAvailableBooks()}")

        setContent {
            MaterialTheme {
                Text("Ejercicio 1 Biblioteca  (Logcat: BIBLIOTECA)")
            }
        }
    }
}
