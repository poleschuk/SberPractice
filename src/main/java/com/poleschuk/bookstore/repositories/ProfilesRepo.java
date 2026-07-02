package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfilesRepo extends JpaRepository<Profile, Long> {
    Optional<Profile> findByLogin(String login);
}
