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

    // phuong thuc cap nhat
    public Author update(int id, Author updatedAuthor) {
        for (int i = 0; i < authors.size(); i++) {
            Author existingAuthor = authors.get(i);
            if (existingAuthor.getId() == id) {
                // Giữ nguyên ID gốc của hệ thống
                updatedAuthor.setId(id);
                // Cập nhật phần tử mới vào vị trí cũ trong danh sách ArrayList
                authors.set(i, updatedAuthor);
                return updatedAuthor; // Trả về đối tượng sau khi sửa thành công
            }
        }
        return null;
    }

}

