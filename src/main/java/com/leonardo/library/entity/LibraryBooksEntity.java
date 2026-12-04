package com.leonardo.library.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "library_books", uniqueConstraints = @UniqueConstraint(name = "uq_library_books_library_book", columnNames = {
        "library_id", "book_id" }))
public class LibraryBooksEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "library_id", nullable = false)
    private UUID libraryId;

    @Column(name = "book_id", nullable = false)
    private UUID bookId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected LibraryBooksEntity() {
    }

    public LibraryBooksEntity(UUID libraryId, UUID bookId, Integer quantity) {
        this.libraryId = libraryId;
        this.bookId = bookId;
        this.quantity = quantity;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public UUID getLibraryId() {
        return libraryId;
    }

    public UUID getBookId() {
        return bookId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void update(UUID libraryId, UUID bookId, Integer quantity) {
        this.libraryId = libraryId;
        this.bookId = bookId;
        this.quantity = quantity;
    }
}
