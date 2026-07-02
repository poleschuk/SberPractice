package com.poleschuk.bookstore.controllers;


import com.poleschuk.bookstore.models.Book;
import com.poleschuk.bookstore.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest-api/books")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class BookController {
    private final BookService service;

    @GetMapping("/")
    public List<Book> getAllBooks() {
        return this.service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookById(@PathVariable Long id) {
        return this.service.getBookById(id);
    }
}
