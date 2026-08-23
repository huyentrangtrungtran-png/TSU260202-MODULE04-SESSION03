package com.example.session03api.controller;

import com.example.session03api.model.Author;
import com.example.session03api.service.AuthorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AuthorController {

    private final AuthorService authorService;

    // Dependency Injection thông qua Constructor
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // Định nghĩa endpoint GET /authors
    @GetMapping("/authors")
    public List<Author> getAuthors() {
        return authorService.getAllAuthors();
    }
}

