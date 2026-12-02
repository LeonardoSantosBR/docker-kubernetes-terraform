package com.leonardo.library.controller;

import com.leonardo.library.dto.*;
import com.leonardo.library.service.LibrariesService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/libraries")
public class LibrariesController {
    private final LibrariesService librariesService;

    public LibrariesController(LibrariesService s) {
        librariesService = s;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LibrariesResponse create(@RequestBody LibrariesRequest r) {
        return librariesService.create(r);
    }

    @GetMapping
    public List<LibrariesResponse> findAll() {
        return librariesService.findAll();
    }

    @GetMapping("/{id}")
    public LibrariesResponse findById(@PathVariable UUID id) {
        return librariesService.findById(id);
    }

    @PutMapping("/{id}")
    public LibrariesResponse update(@PathVariable UUID id, @RequestBody LibrariesRequest r) {
        return librariesService.update(id, r);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        librariesService.delete(id);
    }
}