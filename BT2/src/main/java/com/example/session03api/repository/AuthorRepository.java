package com.example.session03api.repository;

import com.example.session03api.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AuthorRepository {
    private final List<Author> authors = new ArrayList<>();

    public AuthorRepository() {
        authors.add(new Author(1, "Nguyen Nhat Anh", "nhatanh@gmail.com"));
        authors.add(new Author(2, "To Hoai", "tohoai@gmail.com"));
        authors.add(new Author(3, "Nam Cao", "namcao@gmail.com"));
    }

    public List<Author> findAll() {
        return authors;
    }

    // THÊM MỚI
    public void save(Author author) {
        authors.add(author);
    }
}
