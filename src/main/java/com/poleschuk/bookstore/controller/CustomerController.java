package com.poleschuk.bookstore.controller;

import com.poleschuk.bookstore.dto.BookDto;
import com.poleschuk.bookstore.dto.OrderDto;
import com.poleschuk.bookstore.dto.UserDto;
import com.poleschuk.bookstore.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest-api/customer")
@RequiredArgsConstructor
public class CustomerController {
//    private final CustomerService service;
//
//    @GetMapping("/profile")
//    public ResponseEntity<UserDto> getUser() {
//        return this.service.getUser();
//    }
//
//    @GetMapping("/cart")
//    public ResponseEntity<List<BookDto>> getCart() {
//        return this.service.getCart();
//    }
//
//    @GetMapping("/shopping-history")
//    public ResponseEntity<List<OrderDto>> getShoppingHistory() {
//        return this.service.getOrderHistory();
//    }
//
//    @PostMapping("/add-to-cart")
//    public void addToCart(Long id) {
//        this.service.addToCart(id);
//    }
//
//    @PostMapping("/pay-order")
//    public void payOrder(Long id) {
//        this.service.payOrder(id);
//    }

}
