package com.poleschuk.bookstore.controller;


import com.poleschuk.bookstore.model.Book;
import com.poleschuk.bookstore.repositories.BooksRepo;
import com.poleschuk.bookstore.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest-api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;
    private final BooksRepo booksRepo;

    @GetMapping("/")
    public List<Book> getAllBooks() {
        return this.service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookById(@RequestParam Long id) {
        return this.service.getBookById(id);
    }
}
