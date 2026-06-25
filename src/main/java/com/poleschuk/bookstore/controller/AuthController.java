package com.poleschuk.bookstore.controller;

import com.poleschuk.bookstore.dto.AuthRequest;
import com.poleschuk.bookstore.services.AuthService;
import com.poleschuk.bookstore.services.CustomerService;
import com.poleschuk.bookstore.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest-api")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService service;

    @PostMapping("/login")
    public void login(@RequestBody AuthRequest request) {
        service.checkIsLoginValid(request);
    }

    @PostMapping("/register")
    public void register(@RequestBody AuthRequest request) {
        service.register(request);
    }
}
