package com.poleschuk.bookstore.controller;

import com.poleschuk.bookstore.dto.BookDto;
import com.poleschuk.bookstore.dto.OrderDto;
import com.poleschuk.bookstore.model.Book;
import com.poleschuk.bookstore.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest-api/employee")
@RequiredArgsConstructor
public class EmployeeController {
//    private final EmployeeService service;
//
//    @PostMapping("/new-book")
//    public void addBook(Book book) {
//        this.service.addBook(book);
//    }
//
//    @DeleteMapping("/book/{id}")
//    public void deleteBook(Long id) {
//        this.service.deletBook(id);
//    }

//    @GetMapping("/new-orders")
//    public ResponseEntity<List<OrderDto>> getOrders() {
//        return this.service.getOrders();
//    }
//
//    @PatchMapping("/orders/{id}")
//    public void patchOrderToDelivering(Long id) {
//        this.service.changeStatusOfOrder(id);
//    }
}
