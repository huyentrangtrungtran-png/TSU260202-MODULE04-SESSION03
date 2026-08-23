package com.example.session03api.service;

import com.example.session03api.model.Author;
import com.example.session03api.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // 1. Lấy toàn bộ danh sách tác giả
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // 2. Thêm mới tác giả (ĐẢM BẢO CÓ HÀM NÀY ĐỂ HẾT LỖI BIÊN DỊCH)
    public Author createAuthor(Author author) {
        authorRepository.save(author);
        return author;
    }

    // 3. Tìm kiếm tác giả theo ID
    public Author getAuthorById(int id) {
        return authorRepository.findById(id);
    }

    // 4. Cập nhật thông tin tác giả
    public Author updateAuthor(int id, Author author) {
        return authorRepository.update(id, author);
    }

    // 5. Xóa tác giả theo ID
    public boolean deleteAuthor(int id) {
        return authorRepository.deleteById(id);
    }
}
