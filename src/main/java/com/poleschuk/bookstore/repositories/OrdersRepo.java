package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepo extends JpaRepository<Order, Long> {
}
