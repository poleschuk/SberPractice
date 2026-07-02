package com.poleschuk.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.poleschuk.bookstore.models.UserRole;

public record AuthRequest(
        @NotBlank String login,
        @NotBlank String password,
        @NotNull UserRole role
) {}