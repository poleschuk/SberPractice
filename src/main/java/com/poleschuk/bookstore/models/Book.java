package com.poleschuk.bookstore.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "books")
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;
    private String author;
    private String language;
    private Long yearOfPublishing;
    private String genre;
    private String annotation;
    private Long numberOfPages;
    private byte rating;
    private boolean isNew;
    private String bookImageUrl;
    private double price;
    private Long quantityInStock;

    public Book() {}

//    public Long getId() {return this.id;}
//    public void setId(Long id) {this.id = id;}
//    public String getName() {return this.name;}
//    public void setName(String name) {this.name = name;}
//    public String getAuthor() {return this.author;}
//    public void setAuthor(String author) {this.author = author;}
}
