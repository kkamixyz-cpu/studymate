package com.example.studymate.service;

import com.example.studymate.dto.RegisterRequest;
import com.example.studymate.dto.LoginResponse;
import com.example.studymate.dto.LoginRequest;
import com.example.studymate.repository.UserRepository;
import com.example.studymate.security.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AuthService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(
            UserRepository repo) {
        this.repo = repo;
    }

    public void register(RegisterRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("BODY_REQUIRED");
        }

        if (req.username() == null || req.username().isBlank()) {
            throw new IllegalArgumentException("USERNAME_REQUIRED");
        }

        if (req.password() == null || req.password().isBlank()) {
            throw new IllegalArgumentException("PASSWORD_REQUIRED");
        }

        if (repo.existsByUsername(req.username())) {
            throw new IllegalArgumentException("USERNAME_ALREADY_EXISTS");
        }

        String hashed = encoder.encode(req.password());

        repo.insert(req.username(), hashed);

    }

    public LoginResponse login(LoginRequest req) {
        System.out.println("LOGIN CALLED");

        if (req == null) {
            throw new IllegalArgumentException("BODY_REQUIRED");
        }

        if (req.username() == null || req.username().isBlank()) {
            throw new IllegalArgumentException("USERNAME_REQUIRED");
        }

        if (req.password() == null || req.password().isBlank()) {
            throw new IllegalArgumentException("PASSWORD_REQUIRED");
        }

        if (!repo.existsByUsername(req.username())) {
            throw new IllegalArgumentException("INVALID_USERNAME_OR_PASSWORD");
        }

        String hashedPassword = repo.findPasswordByUsername(req.username());

        if (!encoder.matches(req.password(), hashedPassword)) {
            throw new IllegalArgumentException("INVALID_USERNAME_OR_PASSWORD");
        }

        String token = JwtUtil.generateToken(req.username());

        return new LoginResponse(token);
    }

}
