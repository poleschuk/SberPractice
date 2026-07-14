package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.models.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartsRepo extends JpaRepository<Cart, Long> {
    Optional<Cart> findByProfileId(Long profileId);
}
