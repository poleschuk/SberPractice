package com.poleschuk.bookstore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Table(name = "profiles")
@Entity
public class Profile {
    @Id
    @GeneratedValue
    private Long id;

    private String login;
    private String password;
    private UserRole role;
}
