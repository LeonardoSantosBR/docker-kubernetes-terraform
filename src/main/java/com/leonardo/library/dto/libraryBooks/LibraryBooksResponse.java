package com.leonardo.library.dto.libraryBooks;

import com.leonardo.library.entity.LibraryBooksEntity;
import java.time.OffsetDateTime;
import java.util.UUID;

public record LibraryBooksResponse(UUID id, UUID libraryId, UUID bookId, Integer quantity, OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
    public static LibraryBooksResponse from(LibraryBooksEntity e) {
        return new LibraryBooksResponse(e.getId(), e.getLibraryId(), e.getBookId(), e.getQuantity(), e.getCreatedAt(),
                e.getUpdatedAt());
    }
}
