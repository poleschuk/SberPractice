package com.poleschuk.bookstore.controllers;

import com.poleschuk.bookstore.dto.BookRequest;
import com.poleschuk.bookstore.models.Cart;
import com.poleschuk.bookstore.models.Order;
import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest-api/customer")
@RequiredArgsConstructor
//@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CustomerController {
    private final CustomerService service;

    @GetMapping("/profile")
    public ResponseEntity<Profile> getUser() {
        return this.service.getUser();
    }

    @GetMapping("/cart")
    public ResponseEntity<Cart> getCart() {
        return this.service.getCart();
    }

    @GetMapping("/shopping-history")
    public ResponseEntity<List<Order>> getShoppingHistory() {
        return this.service.getOrderHistory();
    }

    @PostMapping("/add-to-cart")
    public void addToCart(@RequestBody Long request) {
        this.service.addToCart(request);
    }

    @PostMapping("/pay-order")
    public void payOrder() {
        this.service.payOrder();
    }

}
