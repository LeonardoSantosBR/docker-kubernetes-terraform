package com.leonardo.library.controller;

import com.leonardo.library.dto.libraryBooks.*;
import com.leonardo.library.service.LibraryBooksService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/library-books")
public class LibraryBooksController {
    private final LibraryBooksService libraryBooksService;

    public LibraryBooksController(LibraryBooksService libraryBooksService) {
        this.libraryBooksService = libraryBooksService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LibraryBooksResponse create(@RequestBody LibraryBooksRequest request) {
        return libraryBooksService.create(request);
    }

    @GetMapping
    public List<LibraryBooksResponse> findAll() {
        return libraryBooksService.findAll();
    }

    @GetMapping("/{id}")
    public LibraryBooksResponse findById(@PathVariable UUID id) {
        return libraryBooksService.findById(id);
    }

    @PutMapping("/{id}")
    public LibraryBooksResponse update(@PathVariable UUID id, @RequestBody LibraryBooksRequest request) {
        return libraryBooksService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        libraryBooksService.delete(id);
    }
}