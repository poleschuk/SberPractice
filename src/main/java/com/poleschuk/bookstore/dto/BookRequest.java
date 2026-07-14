package com.poleschuk.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest (
        @NotNull Long id,
    @NotBlank String name,
    @NotBlank String author,
    @NotBlank String language,
    @NotNull Long yearOfPublishing,
    @NotBlank String genre,
    @NotBlank String annotation,
    @NotNull Long numberOfPages,
    @NotNull byte rating,
    @NotNull boolean isNew,
    @NotBlank String bookImageUrl,
    @NotNull double price,
    @NotNull Long quantityInStock
) {}
