package com.leonardo.library.service;

import com.leonardo.library.dto.libraryBooks.*;
import com.leonardo.library.entity.LibraryBooksEntity;
import com.leonardo.library.exception.ResourceNotFoundException;
import com.leonardo.library.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class LibraryBooksService {
    private final LibraryBooksRepository libraryBooksRepository;
    private final LibrariesRepository librariesRepository;
    private final BooksRepository booksRepository;

    public LibraryBooksService(
            LibraryBooksRepository libraryBooksRepository,
            LibrariesRepository librariesRepository,
            BooksRepository bookRepository) {
        this.libraryBooksRepository = libraryBooksRepository;
        this.librariesRepository = librariesRepository;
        this.booksRepository = bookRepository;
    }

    @Transactional
    public LibraryBooksResponse create(LibraryBooksRequest request) {
        validate(request);
        refs(request);
        unique(request, null);
        return LibraryBooksResponse
                .from(libraryBooksRepository
                        .save(new LibraryBooksEntity(request.libraryId(), request.bookId(), request.quantity())));
    }

    @Transactional(readOnly = true)
    public List<LibraryBooksResponse> findAll() {
        return libraryBooksRepository.findAll().stream().map(LibraryBooksResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public LibraryBooksResponse findById(UUID id) {
        return LibraryBooksResponse.from(get(id));
    }

    @Transactional
    public LibraryBooksResponse update(UUID id, LibraryBooksRequest request) {
        validate(request);
        refs(request);
        LibraryBooksEntity e = get(id);
        unique(request, e);
        e.update(request.libraryId(), request.bookId(), request.quantity());
        return LibraryBooksResponse.from(e);
    }

    @Transactional
    public void delete(UUID id) {
        libraryBooksRepository.delete(get(id));
    }

    private LibraryBooksEntity get(UUID id) {
        return libraryBooksRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Library book not found: " + id));
    }

    private void refs(LibraryBooksRequest r) {
        if (librariesRepository.findByIdAndDeletedAtIsNull(r.libraryId()).isEmpty())
            throw new ResourceNotFoundException("Library not found: " + r.libraryId());
        if (booksRepository.findByIdAndDeletedAtIsNull(r.bookId()).isEmpty())
            throw new ResourceNotFoundException("Book not found: " + r.bookId());
    }

    private void unique(LibraryBooksRequest r, LibraryBooksEntity e) {
        if ((e == null || !e.getLibraryId().equals(r.libraryId()) || !e.getBookId().equals(r.bookId()))
                && libraryBooksRepository.existsByLibraryIdAndBookId(r.libraryId(), r.bookId()))
            throw new IllegalArgumentException("This book is already associated with the library.");
    }

    private void validate(LibraryBooksRequest r) {
        if (r == null || r.libraryId() == null || r.bookId() == null || r.quantity() == null || r.quantity() < 0)
            throw new IllegalArgumentException("Library, book and a non-negative quantity are required.");
    }
}
