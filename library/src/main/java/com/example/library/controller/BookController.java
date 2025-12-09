package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // Add a single book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Get a book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable String id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update a book by ID
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // Delete a book by ID
    @DeleteMapping("/{id}")
    public String deleteBookById(@PathVariable String id) {
        bookService.deleteBookById(id);
        return "Book deleted successfully!";
    }

    // Get books by publication year
    @GetMapping("/year/{year}")
    public List<Book> getBooksByPublicationYear(@PathVariable int year) {
        return bookService.findBooksByPublicationYear(year);
    }


   @GetMapping("/{id}/genre")
public String getGenreByBookId(@PathVariable String id) {
    return bookService.getGenreById(id);
}


    // Delete all books by publication year
    @DeleteMapping("/year/{year}")
    public String deleteBooksByYear(@PathVariable int year) {
        bookService.deleteBooksByPublicationYear(year);
        return "Books deleted successfully!";
    }
}
