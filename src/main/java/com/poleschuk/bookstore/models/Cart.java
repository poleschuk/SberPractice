package com.poleschuk.bookstore.models;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.List;

@Data
@Table(name = "carts")
@Entity
@DynamicUpdate
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long profileId;

    @OneToMany
    @JoinTable(
            name = "carts_books_in_cart",
            joinColumns = @JoinColumn(name = "cart_id"),
            inverseJoinColumns = @JoinColumn(name = "books_in_cart_id")
    )
    private List<Book> booksInCart = new ArrayList<>();

    public void addBook(Book book) {
        booksInCart.add(book);
    }
}
