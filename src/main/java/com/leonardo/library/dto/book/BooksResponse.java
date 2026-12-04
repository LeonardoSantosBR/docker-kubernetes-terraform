package com.leonardo.library.dto.book;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

import com.leonardo.library.entity.BooksEntity;

public record BooksResponse(
        UUID id,
        String name,
        String author,
        BigDecimal base_price,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
    public static BooksResponse from(BooksEntity book) {
        return new BooksResponse(book.getId(), book.getName(), book.getAuthor(), book.getBasePrice(),
                book.getCreatedAt(), book.getUpdatedAt());
    }
}
