package com.leonardo.library.dto.rentedBooks;

import com.leonardo.library.entity.RentedBooksEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record RentedBooksResponse(
        UUID id,
        UUID bookId,
        UUID libraryId,
        String ownerCpf,
        OffsetDateTime rentedAt,
        OffsetDateTime dueAt,
        OffsetDateTime returnedAt,
        String status,
        BigDecimal price,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
    public static RentedBooksResponse from(RentedBooksEntity e) {
        return new RentedBooksResponse(e.getId(), e.getBookId(), e.getLibraryId(), e.getOwnerCpf(), e.getRentedAt(),
                e.getDueAt(), e.getReturnedAt(), e.getStatus(), e.getPrice(), e.getCreatedAt(), e.getUpdatedAt());
    }
}
