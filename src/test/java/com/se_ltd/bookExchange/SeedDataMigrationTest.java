package com.se_ltd.bookExchange;

import static org.assertj.core.api.Assertions.assertThat;

import com.se_ltd.bookExchange.model.Author;
import com.se_ltd.bookExchange.model.Book;
import com.se_ltd.bookExchange.repository.AuthorRepository;
import com.se_ltd.bookExchange.repository.BookRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class SeedDataMigrationTest {
  @Autowired private BookRepository bookRepository;
  @Autowired private AuthorRepository authorRepository;

  @Test
  void seededBooksAndAuthorsMeetMinimumCounts() {
    List<Book> books = bookRepository.findAll();
    List<Author> authors = authorRepository.findAll();

    assertThat(books).hasSizeGreaterThanOrEqualTo(10);
    assertThat(authors).isNotEmpty();

    assertThat(books).allSatisfy(book -> assertThat(book.getTitle()).isNotBlank());
    assertThat(authors)
        .allSatisfy(author -> {
          assertThat(author.getName()).isNotBlank();
          assertThat(author.getSurname()).isNotBlank();
        });
  }

  @Test
  void seededBooksHaveAuthorLinksIncludingMultiAuthorBooks() {
    List<Book> books = bookRepository.findAll();

    assertThat(books).allSatisfy(book -> assertThat(book.getAuthors()).isNotEmpty());

    long multiAuthorBookCount = books.stream().filter(book -> book.getAuthors().size() > 1).count();
    assertThat(multiAuthorBookCount).isGreaterThanOrEqualTo(2);
  }

  @Test
  void identitySequencesAdvancePastSeededIDs() {

    Author author = authorRepository.saveAndFlush(new Author("Test", "Author"));
    Book book = new Book("000-0-00-000000-0", "Sequence Check Book");
    book.addAuthor(author);
    Book savedBook = bookRepository.saveAndFlush(book);

    assertThat(author.getId()).isNotNull();
    assertThat(savedBook.getId()).isNotNull();
  }
}
