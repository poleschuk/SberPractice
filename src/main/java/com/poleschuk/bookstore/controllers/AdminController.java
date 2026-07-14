package com.poleschuk.bookstore.controllers;

import com.poleschuk.bookstore.dto.AuthRequest;
import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest-api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/clients")
    public Page<Profile> getClients() {
        return adminService.getClients();
    }

    @GetMapping("/employees")
    public Page<Profile> getEmployees() {
        return adminService.getEmplyees();
    }

    @PostMapping("/new-employee")
    public void addEmployee(@RequestBody AuthRequest request) {
        adminService.addEmployee(request);
    }
}
