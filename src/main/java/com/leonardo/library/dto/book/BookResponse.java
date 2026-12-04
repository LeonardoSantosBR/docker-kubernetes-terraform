package com.leonardo.library.dto.book;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

import com.leonardo.library.entity.BookEntity;

public record BookResponse(
        UUID id,
        String name,
        String author,
        BigDecimal base_price,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
    public static BookResponse from(BookEntity book) {
        return new BookResponse(book.getId(), book.getName(), book.getAuthor(), book.getBasePrice(),
                book.getCreatedAt(), book.getUpdatedAt());
    }
}
