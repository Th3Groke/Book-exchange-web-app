package com.se_ltd.bookExchange.repository;

import com.se_ltd.bookExchange.model.Shelf;
import com.se_ltd.bookExchange.model.ShelfType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShelfRepository extends JpaRepository<Shelf, Long> {
  Optional<Shelf> findByUserIdAndType(Long userId, ShelfType type);
}
