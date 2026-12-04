package com.leonardo.library.dto.rentedBooks;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record RentedBooksRequest(
        UUID bookId,
        UUID libraryId,
        String ownerCpf,
        OffsetDateTime rentedAt,
        OffsetDateTime dueAt,
        BigDecimal price) {
}
