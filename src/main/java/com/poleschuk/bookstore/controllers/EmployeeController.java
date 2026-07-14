package com.poleschuk.bookstore.controllers;

import com.poleschuk.bookstore.dto.BookRequest;
import com.poleschuk.bookstore.models.Book;
import com.poleschuk.bookstore.models.Order;
import com.poleschuk.bookstore.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest-api/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class EmployeeController {
    private final EmployeeService service;

    @PostMapping("/new-book")
    public void addBook(@RequestBody BookRequest request) {
        this.service.addBook(request);
    }

    @DeleteMapping("/book/{id}")
    public void deleteBook(@PathVariable Long id) {
        this.service.deletBook(id);
    }

    @GetMapping("/new-orders")
    public List<Order> getOrders() {
        return this.service.getOrders();
    }

    @PatchMapping("/orders/{id}")
    public void patchOrderToDelivering(@PathVariable Long id) {
        this.service.changeStatusOfOrder(id);
    }
}
