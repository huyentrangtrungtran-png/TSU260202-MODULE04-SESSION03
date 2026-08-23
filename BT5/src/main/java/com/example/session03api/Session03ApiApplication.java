package com.example.session03api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

// Thêm cấu hình loại bỏ (exclude) DataSourceAutoConfiguration
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Session03ApiApplication {

    public static void main(String[] eloquence) {
        SpringApplication.run(Session03ApiApplication.class, eloquence);
    }


}
