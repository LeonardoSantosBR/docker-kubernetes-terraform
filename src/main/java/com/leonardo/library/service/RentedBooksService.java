package com.leonardo.library.service;

import com.leonardo.library.dto.rentedBooks.*;
import com.leonardo.library.entity.RentedBooksEntity;
import com.leonardo.library.exception.ResourceNotFoundException;
import com.leonardo.library.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.OffsetDateTime;

@Service
public class RentedBooksService {
    private final RentedBooksRepository rentedBooksRepository;
    private final BooksRepository booksRepository;
    private final LibrariesRepository librariesRepository;

    public RentedBooksService(
            RentedBooksRepository rentedBooksRepository,
            BooksRepository booksRepository,
            LibrariesRepository librariesRepository) {
        this.rentedBooksRepository = rentedBooksRepository;
        this.booksRepository = booksRepository;
        this.librariesRepository = librariesRepository;
    }

    @Transactional
    public RentedBooksResponse create(RentedBooksRequest request) {
        validate(request);
        if (booksRepository.findByIdAndDeletedAtIsNull(request.bookId()).isEmpty())
            throw new ResourceNotFoundException("Book not found: " + request.bookId());
        if (librariesRepository.findByIdAndDeletedAtIsNull(request.libraryId()).isEmpty())
            throw new ResourceNotFoundException("Library not found: " + request.libraryId());
        OffsetDateTime rentedAt = request.rentedAt() == null ? OffsetDateTime.now() : request.rentedAt();
        return RentedBooksResponse
                .from(rentedBooksRepository.save(new RentedBooksEntity(request.bookId(), request.libraryId(),
                        request.ownerCpf(), rentedAt, request.dueAt(), request.price())));
    }

    private void validate(RentedBooksRequest r) {
        if (r == null || r.bookId() == null || r.libraryId() == null || r.ownerCpf() == null
                || !r.ownerCpf().matches("\\d{11}") || r.dueAt() == null)
            throw new IllegalArgumentException(
                    "Book, library, ownerCpf and dueAt are required; ownerCpf must contain 11 digits.");
        OffsetDateTime rentedAt = r.rentedAt() == null ? OffsetDateTime.now() : r.rentedAt();
        if (r.dueAt().isBefore(rentedAt))
            throw new IllegalArgumentException("dueAt must be greater than or equal to rentedAt.");
        if (r.price() != null && r.price().signum() < 0)
            throw new IllegalArgumentException("price cannot be negative.");
    }
}
