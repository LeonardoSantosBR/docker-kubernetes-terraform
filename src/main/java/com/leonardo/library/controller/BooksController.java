package com.leonardo.library.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.leonardo.library.dto.book.BooksRequest;
import com.leonardo.library.dto.book.BooksResponse;
import com.leonardo.library.service.BooksService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/books")
public class BooksController {
    private final BooksService booksService;

    public BooksController(BooksService bookService) {
        this.booksService = bookService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BooksResponse create(@RequestBody BooksRequest request) {
        return booksService.create(request);
    }

    @GetMapping
    public List<BooksResponse> findAll() {
        return booksService.findAll();
    }

    @GetMapping("/{id}")
    public BooksResponse findById(@PathVariable UUID id) {
        return booksService.findById(id);
    }

    @PutMapping("/{id}")
    public BooksResponse update(@PathVariable UUID id, @RequestBody BooksRequest request) {
        return booksService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        booksService.delete(id);
    }
}
