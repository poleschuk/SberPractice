package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.models.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfilesRepo extends JpaRepository<Profile, Long> {
    Optional<Profile> findByLogin(String login);

    Page<Profile> findByRole(UserRole userRole, Pageable pageable);
}
