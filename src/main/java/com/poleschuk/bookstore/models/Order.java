package com.poleschuk.bookstore.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Table(name = "orders")
@Entity
public class Order {
    @Id
    @GeneratedValue
    private Long id;

    private Long profileId;
    @ManyToMany
    private List<Book> orderedBooks;
}
