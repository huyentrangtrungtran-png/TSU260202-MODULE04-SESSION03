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

    // phuong thuc cap nhat
    public Author updateAuthor(int id, Author author) {
        return authorRepository.update(id, author);
    }

}

