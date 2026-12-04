package com.leonardo.library.dto.libraryBooks;

import java.util.UUID;

public record LibraryBooksRequest(UUID libraryId, UUID bookId, Integer quantity) {
}
