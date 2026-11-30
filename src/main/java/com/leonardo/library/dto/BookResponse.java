package com.leonardo.library.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.leonardo.library.entity.BookEntity;

public record BookResponse(UUID id, String name, String author, boolean rent,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
    public static BookResponse from(BookEntity book) {
        return new BookResponse(book.getId(), book.getName(), book.getAuthor(), book.isRent(),
                book.getCreatedAt(), book.getUpdatedAt());
    }
}
