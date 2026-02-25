package com.rentvideo.controller;

import com.rentvideo.controller.dto.UserRegistrationDTO;
import com.rentvideo.model.entity.User;
import com.rentvideo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody UserRegistrationDTO dto) {
        User user = User.builder()
                .email(dto.getEmail())
                .password(dto.getPassword())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .role(dto.getRole())
                .build();
        User saved = userService.register(user);
        // hide password before returning
        saved.setPassword(null);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/login")
    public ResponseEntity<String> login(Authentication authentication) {
        // this endpoint just verifies credentials via Basic Auth
        return ResponseEntity.ok("Logged in as " + authentication.getName());
    }
}