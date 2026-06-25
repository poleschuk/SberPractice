package com.poleschuk.bookstore.repositories;

import com.poleschuk.bookstore.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfilesRepo extends JpaRepository<Profile, Long> {
}
