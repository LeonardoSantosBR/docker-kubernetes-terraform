package com.leonardo.library.controller;

import com.leonardo.library.dto.rentedBooks.*;
import com.leonardo.library.service.RentedBooksService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rented-books")
public class RentedBooksController {
    private final RentedBooksService rentedBooksService;

    public RentedBooksController(RentedBooksService rentedBooksService) {
        this.rentedBooksService = rentedBooksService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentedBooksResponse create(@RequestBody RentedBooksRequest request) {
        return rentedBooksService.create(request);
    }
}
