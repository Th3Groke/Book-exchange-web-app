package com.se_ltd.bookExchange.service;

import com.se_ltd.bookExchange.dto.UserResponse;
import com.se_ltd.bookExchange.dto.RegisterRequest;
import com.se_ltd.bookExchange.model.User;
import com.se_ltd.bookExchange.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request){
        String normalizedEmail = request.email().trim().toLowerCase();

        if (userRepository.existsByEmail(normalizedEmail)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }

        String hashedPassord = passwordEncoder.encode(request.password());
        User savedUser = userRepository.save(new User(normalizedEmail, hashedPassord));

        return new UserResponse(
            savedUser.getId(),
            savedUser.getEmail(),
            savedUser.getRole()
        );
    }
}
