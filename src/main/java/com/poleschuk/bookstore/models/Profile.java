package com.poleschuk.bookstore.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "profiles")
@Entity
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", insertable = false, updatable = false)
    private Long id;

    private String login;
    private String password;
    private UserRole role;
}
