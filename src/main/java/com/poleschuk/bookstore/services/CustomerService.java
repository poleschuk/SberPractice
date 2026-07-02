package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.dto.UserDto;
import com.poleschuk.bookstore.models.Book;
import com.poleschuk.bookstore.models.Order;
import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.repositories.CartsRepo;
import com.poleschuk.bookstore.repositories.OrdersRepo;
import com.poleschuk.bookstore.repositories.ProfilesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.net.Authenticator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final ProfilesRepo profilesRepo;
    private final CartsRepo cartsRepo;
    private final OrdersRepo ordersRepo;

    public ResponseEntity<Profile> getUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = authentication.getName();
        Profile profile = profilesRepo.findByLogin(currentLogin)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден!"));
        return ResponseEntity.ok(profile);
    }

//    public ResponseEntity<List<Book>> getCart() {
//
//    }
//
//    public ResponseEntity<List<Order>> getOrderHistory() {
//
//    }
//
//    public void addToCart(Long id) {
//
//    }
//
//    public void payOrder(Long id) {
//
//    }
}
