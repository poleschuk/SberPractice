package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.dto.BookRequest;
import com.poleschuk.bookstore.models.*;
import com.poleschuk.bookstore.repositories.BooksRepo;
import com.poleschuk.bookstore.repositories.CartsRepo;
import com.poleschuk.bookstore.repositories.OrdersRepo;
import com.poleschuk.bookstore.repositories.ProfilesRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final ProfilesRepo profilesRepo;
    private final CartsRepo cartsRepo;
    private final OrdersRepo ordersRepo;
    private final BooksRepo booksRepo;

    public ResponseEntity<Profile> getUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = authentication.getName();
        Profile profile = profilesRepo.findByLogin(currentLogin)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден!"));
        return ResponseEntity.ok(profile);
    }

    public ResponseEntity<Cart> getCart() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = authentication.getName();
        Profile profile = profilesRepo.findByLogin(currentLogin)
                .orElseThrow(()-> new UsernameNotFoundException("Пользователь не найден!"));
        return ResponseEntity.ok(cartsRepo.findByProfileId(profile.getId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setProfileId(profile.getId());
                    return cartsRepo.save(newCart);
                }));
    }

    public ResponseEntity<List<Order>> getOrderHistory() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = authentication.getName();
        Profile profile = profilesRepo.findByLogin(currentLogin)
                .orElseThrow(()-> new UsernameNotFoundException("Пользователь не найден!"));
        List<Order> orders = ordersRepo.findByProfileId(profile.getId())
                .orElseThrow(() -> new EntityNotFoundException("Заказы не найдены для этого пользователя!"));
        return ResponseEntity.ok(orders);
    }

    public void addToCart(@NonNull Long id) {
        Book book = booksRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found!"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = authentication.getName();
        Profile profile = profilesRepo.findByLogin(currentLogin)
                .orElseThrow(()-> new UsernameNotFoundException("Пользователь не найден!"));


        Cart cart = cartsRepo.findByProfileId(profile.getId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setProfileId(profile.getId());
                    return newCart;
                });
        cart.addBook(book);
        cartsRepo.save(cart);
    }

    @Transactional
    public void payOrder() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = authentication.getName();
        Profile profile = profilesRepo.findByLogin(currentLogin)
                .orElseThrow(()-> new UsernameNotFoundException("Пользователь не найден!"));

        Cart cart = cartsRepo.findByProfileId(profile.getId())
                .orElseThrow(() -> new RuntimeException("Корзина не найдена!"));

        Order order = new Order();
        order.setOrderedBooks(new ArrayList<>(cart.getBooksInCart()));
        order.setStatus(OrderStatus.PROCESSING);
        order.setProfileId(profile.getId());
        ordersRepo.save(order);

        cart.getBooksInCart().clear();
        cartsRepo.save(cart);
    }
}
