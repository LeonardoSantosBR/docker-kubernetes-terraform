package com.leonardo.library.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "rented_books")
public class RentedBooksEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "book_id", nullable = false)
    private UUID bookId;

    @Column(name = "library_id", nullable = false)
    private UUID libraryId;

    @Column(name = "owner_cpf", nullable = false, length = 11)
    private String ownerCpf;

    @Column(name = "rented_at", nullable = false)
    private OffsetDateTime rentedAt;

    @Column(name = "due_at", nullable = false)
    private OffsetDateTime dueAt;

    @Column(name = "returned_at")
    private OffsetDateTime returnedAt;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected RentedBooksEntity() {
    }

    public RentedBooksEntity(UUID bookId, UUID libraryId, String ownerCpf, OffsetDateTime rentedAt,
            OffsetDateTime dueAt, BigDecimal price) {
        this.bookId = bookId;
        this.libraryId = libraryId;
        this.ownerCpf = ownerCpf;
        this.rentedAt = rentedAt;
        this.dueAt = dueAt;
        this.price = price;
        this.status = "RENTED";
    }

    @PrePersist
    protected void onCreate() {
        OffsetDateTime now = OffsetDateTime.now();
        createdAt = now;
        updatedAt = now;
        if (rentedAt == null)
            rentedAt = now;
        if (status == null)
            status = "RENTED";
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public UUID getBookId() {
        return bookId;
    }

    public UUID getLibraryId() {
        return libraryId;
    }

    public String getOwnerCpf() {
        return ownerCpf;
    }

    public OffsetDateTime getRentedAt() {
        return rentedAt;
    }

    public OffsetDateTime getDueAt() {
        return dueAt;
    }

    public OffsetDateTime getReturnedAt() {
        return returnedAt;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }
}