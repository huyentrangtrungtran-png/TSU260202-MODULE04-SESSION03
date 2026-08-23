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

    // 1. Lấy toàn bộ danh sách tác giả
    public List<Author> findAll() {
        return authors;
    }

    // 2. Thêm mới tác giả (ĐẢM BẢO CÓ HÀM NÀY ĐỂ HẾT LỖI BIÊN DỊCH)
    public void save(Author author) {
        authors.add(author);
    }

    // 3. Tìm kiếm tác giả theo ID
    public Author findById(int id) {
        for (Author author : authors) {
            if (author.getId() == id) {
                return author;
            }
        }
        return null;
    }

    // 4. Cập nhật thông tin tác giả
    public Author update(int id, Author updatedAuthor) {
        for (int i = 0; i < authors.size(); i++) {
            if (authors.get(i).getId() == id) {
                updatedAuthor.setId(id);
                authors.set(i, updatedAuthor);
                return updatedAuthor;
            }
        }
        return null;
    }

    // 5. Xóa tác giả theo ID
    public boolean deleteById(int id) {
        for (int i = 0; i < authors.size(); i++) {
            if (authors.get(i).getId() == id) {
                authors.remove(i);
                return true;
            }
        }
        return false;
    }
}
