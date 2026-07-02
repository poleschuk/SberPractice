package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.models.Book;
import com.poleschuk.bookstore.repositories.BooksRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BooksRepo booksRepo;

    public List<Book> getAllBooks() {
        return booksRepo.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return booksRepo.findById(id);
    }
}
