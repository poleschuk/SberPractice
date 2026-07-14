package com.poleschuk.bookstore.services;

import com.poleschuk.bookstore.dto.AuthRequest;
import com.poleschuk.bookstore.models.Profile;
import com.poleschuk.bookstore.models.UserRole;
import com.poleschuk.bookstore.repositories.ProfilesRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Example;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService{
    private final ProfilesRepo profilesRepo;
    private final PasswordEncoder passwordEncoder;

    public void register(@NonNull AuthRequest request) {
        Profile profile = new Profile();
        profile.setLogin(request.login());
        profile.setPassword(passwordEncoder.encode(request.password()));
        profile.setRole(UserRole.CUSTOMER);

        profilesRepo.save(profile);
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Profile profile = profilesRepo.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + login));
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + profile.getRole().name());
        return new User(
                profile.getLogin(),
                profile.getPassword(),
                List.of(authority)
        );
    }
}
