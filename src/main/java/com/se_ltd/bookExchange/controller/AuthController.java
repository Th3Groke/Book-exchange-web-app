package com.se_ltd.bookExchange.controller;

import com.se_ltd.bookExchange.dto.RegisterRequest;
import com.se_ltd.bookExchange.dto.UserResponse;
import com.se_ltd.bookExchange.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AuthService authService;

  AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
    UserResponse created = authService.register(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }
}
