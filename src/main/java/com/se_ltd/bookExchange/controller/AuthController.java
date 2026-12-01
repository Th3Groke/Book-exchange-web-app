package com.se_ltd.bookExchange.controller;

import com.se_ltd.bookExchange.dto.LoginRequest;
import com.se_ltd.bookExchange.dto.RegisterRequest;
import com.se_ltd.bookExchange.dto.UserResponse;
import com.se_ltd.bookExchange.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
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

  @GetMapping("/me")
  public ResponseEntity<UserResponse> me(HttpServletRequest request) {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("USER_ID") == null) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    Long userId = (Long) session.getAttribute("USER_ID");
    return ResponseEntity.ok(authService.getUserById(userId));
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout(HttpServletRequest request) {
    HttpSession session = request.getSession(false);
    if (session != null) {
      session.invalidate();
    }
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/register")
  public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
    UserResponse created = authService.register(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @PostMapping("/login")
  public ResponseEntity<UserResponse> login(
      @Valid @RequestBody LoginRequest request, HttpSession session) {
    UserResponse user = authService.login(request);
    session.setAttribute("USER_ID", user.id());
    return ResponseEntity.ok(user);
  }
}
