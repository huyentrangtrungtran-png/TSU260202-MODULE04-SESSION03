package com.example.session03api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Tự động sinh Getter, Setter, toString, equals, hashCode
@NoArgsConstructor // Tự động sinh Constructor không tham số
@AllArgsConstructor // Tự động sinh Constructor đầy đủ tham số
public class Author {
    private int id;
    private String name;
    private String email;
}


