package com.se_ltd.bookExchange.repository;

import com.se_ltd.bookExchange.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    List<Author> findBySurname(String surname);
    List<Author> findByName (String name);
}
