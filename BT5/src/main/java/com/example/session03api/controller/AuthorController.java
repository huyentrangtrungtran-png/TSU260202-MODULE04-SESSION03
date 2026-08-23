package com.example.session03api.controller;

import com.example.session03api.model.Author;
import com.example.session03api.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<Author> getAuthors() {
        return authorService.getAllAuthors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable("id") int id) {
        Author author = authorService.getAuthorById(id);
        if (author == null) {
            return new ResponseEntity<>("Không tìm thấy tác giả với ID này", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(author, HttpStatus.OK);
    }

    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
        return authorService.createAuthor(author);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAuthor(@PathVariable("id") int id, @RequestBody Author authorDetails) {
        Author updatedAuthor = authorService.updateAuthor(id, authorDetails);
        if (updatedAuthor == null) {
            return new ResponseEntity<>("Không tìm thấy tác giả với ID này để cập nhật", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updatedAuthor, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable("id") int id) {
        boolean isDeleted = authorService.deleteAuthor(id);
        if (!isDeleted) {
            return new ResponseEntity<>("Xóa thất bại! Không tìm thấy tác giả với ID: " + id, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Đã xóa thành công tác giả có ID: " + id, HttpStatus.OK);
    }
}
