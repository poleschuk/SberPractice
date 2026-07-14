package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.dto.AuthRequest;
import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.models.UserRole;
import com.poleschuk.bookstore.repositories.ProfilesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.config.annotation.web.AuthorizeHttpRequestsDsl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final ProfilesRepo profilesRepo;
    private final PasswordEncoder passwordEncoder;

    public Page<Profile> getClients() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("id").ascending());

        Page<Profile> clientsPage;

        clientsPage = profilesRepo.findByRole(UserRole.CUSTOMER, pageable);
        return clientsPage;
    }

    public Page<Profile> getEmplyees() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("id").ascending());

        Page<Profile> clientsPage;

        clientsPage = profilesRepo.findByRole(UserRole.EMPLOYEE, pageable);
        return clientsPage;
    }

    public void addEmployee(AuthRequest request) {
        Profile employee = new Profile();
        employee.setRole(UserRole.EMPLOYEE);
        employee.setLogin(request.login());
        employee.setPassword(passwordEncoder.encode(request.password()));

        profilesRepo.save(employee);
    }
}
