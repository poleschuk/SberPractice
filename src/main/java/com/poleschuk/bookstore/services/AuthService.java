package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.dto.AuthRequest;
import com.poleschuk.bookstore.model.Profile;
import com.poleschuk.bookstore.repositories.ProfilesRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final ProfilesRepo profilesRepo;

    public void register(@NonNull AuthRequest request) {
        Profile profile = new Profile();
        profile.setLogin(request.login());
        profile.setPassword(request.password());
        profile.setRole(request.role());

        profilesRepo.save(profile);
    }

    public void checkIsLoginValid(@NonNull AuthRequest request) {
        Profile profile = new Profile();
        profile.setLogin(request.login());
        profile.setPassword(request.password());
        profile.setRole(request.role());

        Example<Profile> example = Example.of(profile);

        profilesRepo.exists(example);
    }
}
