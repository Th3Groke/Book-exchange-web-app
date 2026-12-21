package com.se_ltd.bookExchange.dto;

import com.se_ltd.bookExchange.model.UserRole;

public record UserResponse(Long id, String email, UserRole role) {}
