package com.poleschuk.bookstore.controllers;

import com.poleschuk.bookstore.dto.BookDto;
import com.poleschuk.bookstore.dto.OrderDto;
import com.poleschuk.bookstore.dto.UserDto;
import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest-api/customer")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CustomerController {
    private final CustomerService service;

    @GetMapping("/profile")
    public ResponseEntity<Profile> getUser() {
        return this.service.getUser();
    }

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
