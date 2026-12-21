package com.se_ltd.bookExchange.repository;

import com.se_ltd.bookExchange.model.Book;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);
    List<Book> findByTitle(String title);
    List<Book> findDistinctByAuthors_SurnameContainingIgnoreCase(String surname);
}
