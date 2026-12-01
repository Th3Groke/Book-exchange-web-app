package com.se_ltd.bookExchange.repository;

import com.se_ltd.bookExchange.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
  boolean existsByEmail(String email);
}
