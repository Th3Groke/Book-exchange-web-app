package com.se_ltd.bookExchange.model;

import jakarta.persistence.*;

@Entity
@Table(
    name = "shelf_items",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_shelf_items_shelf_book",
        columnNames = {"shelf_id", "book_id"}
    )
)
public class ShelfItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shelf_id", nullable = false)
    private Shelf shelf;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Enumerated(EnumType.STRING)
    @Column(name = "book_condition", length = 50)
    private BookCondition condition;

    @Column(length = 1000)
    private String notes;

    public ShelfItem() {}

    public ShelfItem(Book book, BookCondition condition) {
        this.book = book;
        this.condition = condition;
    }

    public Long getId() {
        return id;
    }

    public Shelf getShelf() {
        return shelf;
    }

    public void setShelf(Shelf shelf) {
        this.shelf = shelf;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public BookCondition getCondition() {
        return condition;
    }

    public void setCondition(BookCondition condition) {
        this.condition = condition;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
