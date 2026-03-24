package com.example.studymate.controller;

import com.example.studymate.dto.RegisterRequest;
import com.example.studymate.dto.LoginResponse;
import com.example.studymate.dto.LoginRequest;
import com.example.studymate.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest req) {
        service.register(req);
        return ResponseEntity.status(201).build();
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        return service.login(req);
    }

    @GetMapping("/me")
    public Object me() {
        String username = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return java.util.Map.of("username", username);
    }
}
