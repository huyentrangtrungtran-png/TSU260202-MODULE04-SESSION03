package com.example.session03api.controller;

import com.example.session03api.model.Author;
import com.example.session03api.service.AuthorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping; // cap nhat them thu vien
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;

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

    // phương thức cap nhat
    @PutMapping("/authors/{id}")
    public ResponseEntity<?> updateAuthor(@PathVariable("id") int id, @RequestBody Author authorDetails) {
        Author updatedAuthor = authorService.updateAuthor(id, authorDetails);

        if (updatedAuthor == null) {
            // Nếu không tìm thấy ID cần sửa, trả về mã lỗi 404
            return new ResponseEntity<>("Không tìm thấy tác giả với ID này để cập nhật", HttpStatus.NOT_FOUND);
        }

        // Nếu sửa thành công, trả về dữ liệu mới sửa kèm mã 200 OK
        return new ResponseEntity<>(updatedAuthor, HttpStatus.OK);
    }

}

