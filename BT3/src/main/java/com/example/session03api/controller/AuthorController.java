package com.example.session03api.controller;

import com.example.session03api.model.Author;
import com.example.session03api.service.AuthorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;// Tim kiem khai bao thu vien
import org.springframework.web.bind.annotation.PathVariable;// Tim kiem khai bao thu vien
import org.springframework.http.HttpStatus;// Tim kiem khai bao thu vien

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

    // Tim kiem tac gia
    @GetMapping("/authors/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable("id") int id) {
        Author author = authorService.getAuthorById(id);

        if (author == null) {
            // Trả về mã lỗi 404 và chuỗi thông báo thân thiện
            return new ResponseEntity<>("Không tìm thấy tác giả với ID này", HttpStatus.NOT_FOUND);
        }

        // Trả về mã thành công 200 và dữ liệu đối tượng tác giả
        return new ResponseEntity<>(author, HttpStatus.OK);
    }
}

