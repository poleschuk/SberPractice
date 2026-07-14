package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrdersRepo extends JpaRepository<Order, Long> {
    Optional<List<Order>> findByProfileId(Long profileId);
}
