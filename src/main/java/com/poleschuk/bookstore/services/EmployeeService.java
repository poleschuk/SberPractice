package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.models.Book;
import com.poleschuk.bookstore.models.Order;
import com.poleschuk.bookstore.repositories.BooksRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final BooksRepo booksRepo;

//    public void addBook(Book book) {
//        booksRepo.save(book);
//    }
//
//    public void deletBook(Long id) {
//        booksRepo.deleteById(id);
//    }
//
//    public ResponseEntity<List<Order>> getOrders() {
//
//    }
//
//    public void changeStatusOfOrder(Long id) {
//
//    }

}
