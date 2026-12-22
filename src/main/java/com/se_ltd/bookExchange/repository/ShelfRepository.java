package com.se_ltd.bookExchange.repository;

import com.se_ltd.bookExchange.model.Shelf;
import com.se_ltd.bookExchange.model.ShelfType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShelfRepository extends JpaRepository<Shelf, Long> {
    Optional<Shelf> findByUserIdAndType(Long userId, ShelfType type);
}
