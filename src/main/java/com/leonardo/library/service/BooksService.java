package com.leonardo.library.service;

import com.leonardo.library.dto.book.BooksRequest;
import com.leonardo.library.dto.book.BooksResponse;
import com.leonardo.library.entity.BooksEntity;
import com.leonardo.library.exception.ResourceNotFoundException;
import com.leonardo.library.repository.BooksRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class BooksService {
    private final BooksRepository booksRepository;

    public BooksService(BooksRepository bookRepository) {
        this.booksRepository = bookRepository;
    }

    @Transactional
    public BooksResponse create(BooksRequest request) {
        validate(request);
        return BooksResponse
                .from(booksRepository.save(new BooksEntity(request.name(), request.author(), request.base_price())));
    }

    @Transactional(readOnly = true)
    public List<BooksResponse> findAll() {
        return booksRepository.findAllByDeletedAtIsNull().stream().map(BooksResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public BooksResponse findById(UUID id) {
        return BooksResponse.from(getBook(id));
    }

    @Transactional
    public BooksResponse update(UUID id, BooksRequest request) {
        validate(request);
        BooksEntity book = getBook(id);
        book.update(request.name(), request.author(), request.base_price());
        return BooksResponse.from(book);
    }

    @Transactional
    public void delete(UUID id) {
        getBook(id).delete();
    }

    private BooksEntity getBook(UUID id) {
        return booksRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
    }

    private void validate(BooksRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.author() == null
                || request.author().isBlank()) {
            throw new IllegalArgumentException("Name and author are required.");
        }
    }
}
