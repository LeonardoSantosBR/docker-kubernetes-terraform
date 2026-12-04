package com.leonardo.library.service;

import com.leonardo.library.dto.book.BookRequest;
import com.leonardo.library.dto.book.BookResponse;
import com.leonardo.library.entity.BookEntity;
import com.leonardo.library.exception.ResourceNotFoundException;
import com.leonardo.library.repository.BookRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public BookResponse create(BookRequest request) {
        validate(request);
        return BookResponse
                .from(bookRepository.save(new BookEntity(request.name(), request.author(), request.base_price())));
    }

    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return bookRepository.findAllByDeletedAtIsNull().stream().map(BookResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public BookResponse findById(UUID id) {
        return BookResponse.from(getBook(id));
    }

    @Transactional
    public BookResponse update(UUID id, BookRequest request) {
        validate(request);
        BookEntity book = getBook(id);
        book.update(request.name(), request.author(), request.base_price());
        return BookResponse.from(book);
    }

    @Transactional
    public void delete(UUID id) {
        getBook(id).delete();
    }

    private BookEntity getBook(UUID id) {
        return bookRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
    }

    private void validate(BookRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.author() == null
                || request.author().isBlank()) {
            throw new IllegalArgumentException("Name and author are required.");
        }
    }
}
