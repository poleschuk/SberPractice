package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.models.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartsRepo extends JpaRepository<Cart, Long> {
}
