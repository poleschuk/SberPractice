package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.dto.BookRequest;
import com.poleschuk.bookstore.models.Book;
import com.poleschuk.bookstore.models.Order;
import com.poleschuk.bookstore.models.OrderStatus;
import com.poleschuk.bookstore.repositories.BooksRepo;
import com.poleschuk.bookstore.repositories.OrdersRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final BooksRepo booksRepo;
    private final OrdersRepo ordersRepo;

    public void addBook(BookRequest request) {
        Book book = new Book();
        book.setName(request.name());
        book.setAnnotation(request.annotation());
        book.setBookImageUrl(request.bookImageUrl());
        book.setGenre(request.genre());
        book.setAuthor(request.author());
        book.setLanguage(request.language());
        book.setPrice(request.price());
        book.setNumberOfPages(request.numberOfPages());
        book.setQuantityInStock(request.quantityInStock());
        book.setYearOfPublishing(request.yearOfPublishing());
        book.setRating(request.rating());

        booksRepo.save(book);
    }

    public void deletBook(Long id) {
        booksRepo.deleteById(id);
    }

    public List<Order> getOrders() {
        return ordersRepo.findAll();
    }

    @Transactional
    public void changeStatusOfOrder(Long id) {
        Order order = ordersRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.DELIVERING);
        ordersRepo.save(order);
    }
}
