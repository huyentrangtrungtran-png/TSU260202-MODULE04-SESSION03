package com.example.session03api.service;

import com.example.session03api.model.Author;
import com.example.session03api.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    // Dependency Injection thông qua Constructor
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    //Phuong thuc Tim kiem
    public Author getAuthorById(int id) {
        return authorRepository.findById(id);
    }
}

