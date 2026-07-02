package com.poleschuk.bookstore.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Table(name = "carts")
@Entity
public class Cart {
    @Id
    @GeneratedValue
    private Long id;

    private Long profileId;
    @OneToMany
    private List<Book> booksInCart;
}
