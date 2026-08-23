package com.example.session03api.repository;

import com.example.session03api.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AuthorRepository {
    private final List<Author> authors = new ArrayList<>();

    // Khởi tạo dữ liệu giả lập trong bộ nhớ
    public AuthorRepository() {
        authors.add(new Author(1, "Nguyen Nhat Anh", "nhatanh@gmail.com"));
        authors.add(new Author(2, "To Hoai", "tohoai@gmail.com"));
        authors.add(new Author(3, "Nam Cao", "namcao@gmail.com"));
    }

    // Phương thức truy xuất danh sách
    public List<Author> findAll() {
        return authors;
    }

    // PHƯƠNG THỨC Tim kiem
    public Author findById(int id) {
        for (Author author : authors) {
            if (author.getId() == id) {
                return author; // Tìm thấy thì trả về đối tượng tác giả
            }
        }
        return null; // Không tìm thấy trả về null
    }
}

