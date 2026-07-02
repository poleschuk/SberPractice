package com.poleschuk.bookstore.controllers;

import com.poleschuk.bookstore.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest-api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;
}
